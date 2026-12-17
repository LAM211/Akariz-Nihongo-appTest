package com.example.ui

import android.app.Application
import androidx.lifecycle.AndroidViewModel
import androidx.lifecycle.viewModelScope
import com.example.data.CurriculumRepository
import com.example.data.curriculum.ErrorReportManager
import com.example.data.curriculum.PatchApplyResult
import com.example.data.curriculum.PatchManager
import com.example.data.local.AppDatabase
import com.example.data.local.BookmarkEntity
import com.example.data.local.BugReportEntity
import com.example.data.local.ChapterPatchEntity
import com.example.data.local.ChapterProgressEntity
import com.example.data.local.StudyPreferences
import com.example.data.local.StudyPreferencesRepository
import com.example.media.AudioPlayerController
import com.example.media.AudioUiState
import com.example.model.BookPart
import com.example.model.ChapterData
import com.example.model.SearchHit
import kotlinx.coroutines.flow.MutableStateFlow
import kotlinx.coroutines.flow.SharingStarted
import kotlinx.coroutines.flow.StateFlow
import kotlinx.coroutines.flow.asStateFlow
import kotlinx.coroutines.flow.combine
import kotlinx.coroutines.flow.stateIn
import kotlinx.coroutines.launch

data class HomeUiState(
    val chapters: List<ChapterData> = emptyList(),
    val progressMap: Map<Int, ChapterProgressEntity> = emptyMap(),
    val selectedBookFilter: BookPart? = null,
    val completedCount: Int = 0,
    val totalCount: Int = 0
)

class StudyViewModel(application: Application) : AndroidViewModel(application) {
    private val db = AppDatabase.getInstance(application)
    private val prefsRepo = StudyPreferencesRepository(application)
    private val patchManager = PatchManager(db.chapterPatchDao())
    val errorReportManager = ErrorReportManager(db.bugReportDao())
    val repository = CurriculumRepository(db, patchManager, errorReportManager)
    val audioController = AudioPlayerController(application)

    private val _selectedBookFilter = MutableStateFlow<BookPart?>(null)
    private val _searchQuery = MutableStateFlow("")
    val searchQuery: StateFlow<String> = _searchQuery.asStateFlow()

    private val _patchStatusMessage = MutableStateFlow<String?>(null)
    val patchStatusMessage: StateFlow<String?> = _patchStatusMessage.asStateFlow()

    init {
        errorReportManager.installUncaughtHandler()
    }

    val preferences: StateFlow<StudyPreferences> = prefsRepo.preferencesFlow
        .stateIn(viewModelScope, SharingStarted.WhileSubscribed(5000), StudyPreferences())

    val allChapters: StateFlow<List<ChapterData>> = repository.observeAllChapters()
        .stateIn(viewModelScope, SharingStarted.WhileSubscribed(5000), emptyList())

    val homeState: StateFlow<HomeUiState> = combine(
        allChapters,
        repository.allProgressFlow,
        _selectedBookFilter
    ) { chapters, progressList, bookFilter ->
        val map = progressList.associateBy { it.chapterNumber }
        val filtered = if (bookFilter == null) chapters else chapters.filter { it.book == bookFilter }
        val completed = progressList.count { it.isFullyCompleted }
        HomeUiState(
            chapters = filtered,
            progressMap = map,
            selectedBookFilter = bookFilter,
            completedCount = completed,
            totalCount = chapters.size
        )
    }.stateIn(viewModelScope, SharingStarted.WhileSubscribed(5000), HomeUiState())

    val searchResults: StateFlow<List<SearchHit>> = combine(
        allChapters,
        _searchQuery
    ) { chapters, query ->
        repository.searchOffline(chapters, query)
    }.stateIn(viewModelScope, SharingStarted.WhileSubscribed(5000), emptyList())

    val bookmarks: StateFlow<List<BookmarkEntity>> = repository.allBookmarksFlow
        .stateIn(viewModelScope, SharingStarted.WhileSubscribed(5000), emptyList())

    val patches: StateFlow<List<ChapterPatchEntity>> = repository.allPatchesFlow
        .stateIn(viewModelScope, SharingStarted.WhileSubscribed(5000), emptyList())

    val bugReports: StateFlow<List<BugReportEntity>> = repository.allBugReportsFlow
        .stateIn(viewModelScope, SharingStarted.WhileSubscribed(5000), emptyList())

    val audioState: StateFlow<AudioUiState> = audioController.state

    fun setBookFilter(bookPart: BookPart?) {
        _selectedBookFilter.value = bookPart
    }

    fun updateSearchQuery(query: String) {
        _searchQuery.value = query
    }

    fun setGlobalFurigana(show: Boolean) {
        viewModelScope.launch { prefsRepo.setShowFurigana(show) }
    }

    fun setGlobalMyanmar(show: Boolean) {
        viewModelScope.launch { prefsRepo.setShowMyanmar(show) }
    }

    fun setPlaybackSpeed(speed: Float) {
        viewModelScope.launch {
            prefsRepo.setPlaybackSpeed(speed)
            audioController.setSpeed(speed)
        }
    }

    fun setThemeMode(mode: com.example.data.local.AppThemeMode) {
        viewModelScope.launch { prefsRepo.setThemeMode(mode) }
    }

    fun toggleSectionCompletion(chapterNumber: Int, section: String) {
        viewModelScope.launch { repository.toggleSectionCompletion(chapterNumber, section) }
    }

    fun markChapterComplete(chapterNumber: Int, completed: Boolean) {
        viewModelScope.launch { repository.markChapterComplete(chapterNumber, completed) }
    }

    fun toggleBookmark(
        id: String,
        itemType: String,
        chapterNumber: Int,
        titleJp: String,
        subText: String,
        meaningMm: String
    ) {
        viewModelScope.launch {
            repository.toggleBookmark(id, itemType, chapterNumber, titleJp, subText, meaningMm)
        }
    }

    fun removeBookmark(id: String) {
        viewModelScope.launch { repository.removeBookmark(id) }
    }

    fun playAudio(slotId: String, rawAssetName: String?, fallbackJapaneseText: String) {
        audioController.playOrPause(
            slotId = slotId,
            rawAssetName = rawAssetName,
            fallbackJapaneseText = fallbackJapaneseText,
            speed = preferences.value.playbackSpeed
        )
    }

    fun playDialogue(slotId: String, rawAssetName: String?, lines: List<Pair<String, String>>) {
        audioController.playDialogueSequence(
            slotId = slotId,
            rawAssetName = rawAssetName,
            lines = lines,
            speed = preferences.value.playbackSpeed
        )
    }

    fun replayAudio() {
        audioController.replay(preferences.value.playbackSpeed)
    }

    fun applyPatch(rawJson: String) {
        viewModelScope.launch {
            when (val result = repository.applyPatchJson(rawJson)) {
                is PatchApplyResult.Success -> {
                    _patchStatusMessage.value =
                        "အခန်း ${result.chapterNumber} အတွက် Patch v${result.newVersion} ကို အောင်မြင်စွာ ထည့်သွင်းပြီးပါပြီ။"
                }
                is PatchApplyResult.Failure -> {
                    _patchStatusMessage.value = result.reasonMm
                }
            }
        }
    }

    fun rollbackPatch(chapterNumber: Int) {
        viewModelScope.launch {
            val ok = repository.rollbackPatch(chapterNumber)
            _patchStatusMessage.value = if (ok) {
                "အခန်း $chapterNumber ကို မူလဗားရှင်းသို့ ပြန်လည်ပြောင်းလဲ (Rollback) ပြီးပါပြီ။"
            } else {
                "Rollback လုပ်ရန် Patch မှတ်တမ်း မရှိပါ။"
            }
        }
    }

    fun clearPatchStatus() {
        _patchStatusMessage.value = null
    }

    fun submitBugReport(title: String, details: String, chapterId: Int? = null) {
        viewModelScope.launch {
            repository.submitBugReport(title, details, chapterId)
        }
    }

    fun deleteBugReport(id: Long) {
        viewModelScope.launch { repository.deleteBugReport(id) }
    }

    fun updateScreenContext(screenName: String, chapterId: Int? = null, dataVersion: String = "1.0.0") {
        errorReportManager.currentScreenName = screenName
        errorReportManager.currentChapterId = chapterId
        errorReportManager.currentDataVersion = dataVersion
    }

    override fun onCleared() {
        super.onCleared()
        audioController.release()
    }
}
