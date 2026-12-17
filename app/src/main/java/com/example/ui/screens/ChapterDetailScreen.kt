package com.example.ui.screens

import androidx.activity.compose.BackHandler
import androidx.compose.animation.AnimatedVisibility
import androidx.compose.foundation.BorderStroke
import androidx.compose.foundation.clickable
import androidx.compose.foundation.layout.Arrangement
import androidx.compose.foundation.layout.Box
import androidx.compose.foundation.layout.Column
import androidx.compose.foundation.layout.PaddingValues
import androidx.compose.foundation.layout.Row
import androidx.compose.foundation.layout.Spacer
import androidx.compose.foundation.layout.fillMaxSize
import androidx.compose.foundation.layout.fillMaxWidth
import androidx.compose.foundation.layout.height
import androidx.compose.foundation.layout.heightIn
import androidx.compose.foundation.layout.padding
import androidx.compose.foundation.layout.size
import androidx.compose.foundation.layout.width
import androidx.compose.foundation.layout.widthIn
import androidx.compose.foundation.lazy.LazyColumn
import androidx.compose.foundation.lazy.items
import androidx.compose.foundation.shape.RoundedCornerShape
import androidx.compose.material.icons.Icons
import androidx.compose.material.icons.automirrored.filled.ArrowBack
import androidx.compose.material.icons.automirrored.outlined.VolumeUp
import androidx.compose.material.icons.filled.Bookmark
import androidx.compose.material.icons.filled.CheckCircle
import androidx.compose.material.icons.outlined.BookmarkBorder
import androidx.compose.material.icons.outlined.BugReport
import androidx.compose.material.icons.outlined.CheckCircleOutline
import androidx.compose.material.icons.outlined.Lightbulb
import androidx.compose.material.icons.outlined.Translate
import androidx.compose.material.icons.outlined.Visibility
import androidx.compose.material.icons.outlined.VisibilityOff
import androidx.compose.material3.AlertDialog
import androidx.compose.material3.Button
import androidx.compose.material3.Card
import androidx.compose.material3.CardDefaults
import androidx.compose.material3.ExperimentalMaterial3Api
import androidx.compose.material3.FilledTonalIconButton
import androidx.compose.material3.Icon
import androidx.compose.material3.IconButton
import androidx.compose.material3.IconButtonDefaults
import androidx.compose.material3.MaterialTheme
import androidx.compose.material3.OutlinedButton
import androidx.compose.material3.OutlinedTextField
import androidx.compose.material3.Scaffold
import androidx.compose.material3.Surface
import androidx.compose.material3.Text
import androidx.compose.material3.TextButton
import androidx.compose.material3.TopAppBar
import androidx.compose.runtime.Composable
import androidx.compose.runtime.getValue
import androidx.compose.runtime.mutableIntStateOf
import androidx.compose.runtime.mutableStateOf
import androidx.compose.runtime.remember
import androidx.compose.runtime.setValue
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.draw.clip
import androidx.compose.ui.platform.testTag
import androidx.compose.ui.text.font.FontWeight
import androidx.compose.ui.text.style.TextOverflow
import androidx.compose.ui.unit.dp
import androidx.compose.ui.unit.sp
import com.example.data.local.BookmarkEntity
import com.example.data.local.ChapterProgressEntity
import com.example.data.local.StudyPreferences
import com.example.media.AudioUiState
import com.example.model.ChapterData
import com.example.model.ExerciseBItem
import com.example.model.VocabItem
import com.example.ui.components.AudioPlayerCard
import com.example.ui.components.FuriganaText
import com.example.ui.components.IllustrationSlotCard
import com.example.ui.components.StudySentenceBlock
import com.example.ui.theme.JapaneseFontFamily
import com.example.ui.theme.MyanmarFontFamily
import com.example.util.FuriganaParser

@OptIn(ExperimentalMaterial3Api::class)
@Composable
fun ChapterDetailScreen(
    chapter: ChapterData,
    progress: ChapterProgressEntity?,
    preferences: StudyPreferences,
    bookmarks: List<BookmarkEntity>,
    audioState: AudioUiState,
    onBack: () -> Unit,
    onToggleGlobalFurigana: () -> Unit,
    onToggleGlobalMyanmar: () -> Unit,
    onToggleSectionDone: (String) -> Unit,
    onToggleBookmark: (id: String, type: String, titleJp: String, sub: String, mm: String) -> Unit,
    onPlayAudio: (slotId: String, rawName: String?, fallbackJp: String) -> Unit,
    onPlayDialogue: (slotId: String, rawName: String?, lines: List<Pair<String, String>>) -> Unit,
    onReplayAudio: () -> Unit,
    onSpeedChange: (Float) -> Unit,
    onReportBug: (title: String, details: String) -> Unit
) {
    BackHandler { onBack() }

    var selectedTab by remember { mutableIntStateOf(0) }
    var showBugDialog by remember { mutableStateOf(false) }
    val bookmarkedIds = remember(bookmarks) { bookmarks.map { it.id }.toSet() }
    val sectionTabs = listOf(
        Triple("言葉", "ဝေါဟာရ", progress?.vocabDone == true),
        Triple("文法", "သဒ္ဒါ", progress?.grammarDone == true),
        Triple("練習", "လေ့ကျင့်", progress?.practiceDone == true),
        Triple("会話", "စကားပြော", progress?.conversationDone == true)
    )

    Scaffold(
        topBar = {
            TopAppBar(
                title = {
                    Column {
                        Text(
                            text = "第${chapter.chapterNumber}課 • ${chapter.jlptLevel.label}",
                            style = MaterialTheme.typography.titleMedium,
                            fontWeight = FontWeight.Bold
                        )
                        Text(
                            text = chapter.titleMm,
                            fontFamily = MyanmarFontFamily,
                            style = MaterialTheme.typography.bodySmall,
                            color = MaterialTheme.colorScheme.onSurfaceVariant,
                            maxLines = 1,
                            overflow = TextOverflow.Ellipsis
                        )
                    }
                },
                navigationIcon = {
                    IconButton(
                        onClick = onBack,
                        modifier = Modifier.testTag("chapter_back_button")
                    ) {
                        Icon(
                            imageVector = Icons.AutoMirrored.Filled.ArrowBack,
                            contentDescription = "Back to chapters"
                        )
                    }
                },
                actions = {
                    FilledTonalIconButton(
                        onClick = onToggleGlobalFurigana,
                        colors = IconButtonDefaults.filledTonalIconButtonColors(
                            containerColor = if (preferences.showFurigana) {
                                MaterialTheme.colorScheme.primaryContainer
                            } else {
                                MaterialTheme.colorScheme.surfaceVariant.copy(alpha = 0.5f)
                            },
                            contentColor = if (preferences.showFurigana) {
                                MaterialTheme.colorScheme.onPrimaryContainer
                            } else {
                                MaterialTheme.colorScheme.onSurfaceVariant
                            }
                        ),
                        modifier = Modifier.testTag("detail_toggle_furigana")
                    ) {
                        Icon(
                            imageVector = if (preferences.showFurigana) Icons.Outlined.Visibility else Icons.Outlined.VisibilityOff,
                            contentDescription = if (preferences.showFurigana) "Hide Furigana" else "Show Furigana",
                            modifier = Modifier.size(20.dp)
                        )
                    }
                    FilledTonalIconButton(
                        onClick = onToggleGlobalMyanmar,
                        colors = IconButtonDefaults.filledTonalIconButtonColors(
                            containerColor = if (preferences.showMyanmar) {
                                MaterialTheme.colorScheme.secondaryContainer
                            } else {
                                MaterialTheme.colorScheme.surfaceVariant.copy(alpha = 0.5f)
                            },
                            contentColor = if (preferences.showMyanmar) {
                                MaterialTheme.colorScheme.onSecondaryContainer
                            } else {
                                MaterialTheme.colorScheme.onSurfaceVariant
                            }
                        ),
                        modifier = Modifier.testTag("detail_toggle_myanmar")
                    ) {
                        Icon(
                            imageVector = Icons.Outlined.Translate,
                            contentDescription = if (preferences.showMyanmar) "Hide Burmese" else "Show Burmese",
                            modifier = Modifier.size(20.dp)
                        )
                    }
                    IconButton(
                        onClick = { showBugDialog = true },
                        modifier = Modifier.testTag("chapter_bug_button")
                    ) {
                        Icon(
                            imageVector = Icons.Outlined.BugReport,
                            contentDescription = "Report issue in this chapter"
                        )
                    }
                }
            )
        }
    ) { innerPadding ->
        Column(
            modifier = Modifier
                .fillMaxSize()
                .padding(innerPadding),
            horizontalAlignment = Alignment.CenterHorizontally
        ) {
            // Clean, Spacious 4-Pill Section Switcher
            Surface(
                color = MaterialTheme.colorScheme.surfaceVariant.copy(alpha = 0.35f),
                modifier = Modifier.fillMaxWidth()
            ) {
                Box(
                    modifier = Modifier.fillMaxWidth(),
                    contentAlignment = Alignment.Center
                ) {
                    Row(
                        modifier = Modifier
                            .fillMaxWidth()
                            .widthIn(max = 760.dp)
                            .padding(horizontal = 16.dp, vertical = 10.dp),
                        horizontalArrangement = Arrangement.spacedBy(8.dp)
                    ) {
                        sectionTabs.forEachIndexed { index, (jpLabel, mmLabel, isDone) ->
                            val selected = selectedTab == index
                            Surface(
                                shape = RoundedCornerShape(14.dp),
                                color = if (selected) {
                                    MaterialTheme.colorScheme.primary
                                } else {
                                    MaterialTheme.colorScheme.surface
                                },
                                border = if (selected) {
                                    null
                                } else {
                                    BorderStroke(1.dp, MaterialTheme.colorScheme.outlineVariant)
                                },
                                modifier = Modifier
                                    .weight(1f)
                                    .heightIn(min = 52.dp)
                                    .clip(RoundedCornerShape(14.dp))
                                    .clickable { selectedTab = index }
                                    .testTag("chapter_tab_$index")
                            ) {
                                Column(
                                    modifier = Modifier.padding(horizontal = 6.dp, vertical = 8.dp),
                                    horizontalAlignment = Alignment.CenterHorizontally,
                                    verticalArrangement = Arrangement.Center
                                ) {
                                    Row(
                                        verticalAlignment = Alignment.CenterVertically,
                                        horizontalArrangement = Arrangement.spacedBy(3.dp)
                                    ) {
                                        Text(
                                            text = jpLabel,
                                            fontFamily = JapaneseFontFamily,
                                            style = MaterialTheme.typography.labelLarge,
                                            fontWeight = FontWeight.Bold,
                                            color = if (selected) {
                                                MaterialTheme.colorScheme.onPrimary
                                            } else {
                                                MaterialTheme.colorScheme.onSurface
                                            },
                                            maxLines = 1
                                        )
                                        if (isDone) {
                                            Icon(
                                                imageVector = Icons.Filled.CheckCircle,
                                                contentDescription = "Done",
                                                modifier = Modifier.size(12.dp),
                                                tint = if (selected) {
                                                    MaterialTheme.colorScheme.onPrimary
                                                } else {
                                                    MaterialTheme.colorScheme.tertiary
                                                }
                                            )
                                        }
                                    }
                                    Text(
                                        text = mmLabel,
                                        fontFamily = MyanmarFontFamily,
                                        style = MaterialTheme.typography.labelSmall,
                                        color = if (selected) {
                                            MaterialTheme.colorScheme.onPrimary.copy(alpha = 0.9f)
                                        } else {
                                            MaterialTheme.colorScheme.onSurfaceVariant
                                        },
                                        maxLines = 1,
                                        overflow = TextOverflow.Ellipsis
                                    )
                                }
                            }
                        }
                    }
                }
            }

            Box(
                modifier = Modifier
                    .fillMaxSize()
                    .widthIn(max = 760.dp)
            ) {
                when (selectedTab) {
                    0 -> VocabTabContent(
                        chapter = chapter,
                        isSectionDone = progress?.vocabDone == true,
                        preferences = preferences,
                        bookmarkedIds = bookmarkedIds,
                        onToggleDone = { onToggleSectionDone("VOCAB") },
                        onToggleBookmark = { v ->
                            onToggleBookmark(
                                "vocab_${chapter.chapterNumber}_${v.id}",
                                "VOCAB",
                                if (v.kanji.isNotBlank()) v.kanji else v.kana,
                                v.kana,
                                v.meaningMm
                            )
                        },
                        onSpeakVocab = { v ->
                            onPlayAudio(
                                "vocab_${chapter.chapterNumber}_${v.id}",
                                null,
                                v.kana
                            )
                        }
                    )

                    1 -> GrammarTabContent(
                        chapter = chapter,
                        isSectionDone = progress?.grammarDone == true,
                        preferences = preferences,
                        bookmarkedIds = bookmarkedIds,
                        onToggleDone = { onToggleSectionDone("GRAMMAR") },
                        onToggleBookmark = onToggleBookmark,
                        onSpeakSentence = { id, jp -> onPlayAudio(id, null, jp) }
                    )

                    2 -> PracticeTabContent(
                        chapter = chapter,
                        isSectionDone = progress?.practiceDone == true,
                        preferences = preferences,
                        onToggleDone = { onToggleSectionDone("PRACTICE") },
                        onSpeakSentence = { id, jp -> onPlayAudio(id, null, jp) }
                    )

                    3 -> ConversationMediaTabContent(
                        chapter = chapter,
                        isSectionDone = progress?.conversationDone == true,
                        preferences = preferences,
                        audioState = audioState,
                        onToggleDone = { onToggleSectionDone("KAIWA") },
                        onPlayAudio = onPlayAudio,
                        onPlayDialogue = onPlayDialogue,
                        onReplayAudio = onReplayAudio,
                        onSpeedChange = onSpeedChange
                    )
                }
            }
        }
    }

    if (showBugDialog) {
        ChapterBugReportDialog(
            chapterNumber = chapter.chapterNumber,
            onDismiss = { showBugDialog = false },
            onSubmit = { title, details ->
                onReportBug(title, details)
                showBugDialog = false
            }
        )
    }
}

@Composable
private fun SectionHeaderCard(
    titleMm: String,
    subtitleMm: String,
    isDone: Boolean,
    onToggleDone: () -> Unit,
    testTag: String
) {
    Card(
        colors = CardDefaults.cardColors(
            containerColor = if (isDone) {
                MaterialTheme.colorScheme.tertiaryContainer.copy(alpha = 0.55f)
            } else {
                MaterialTheme.colorScheme.primaryContainer.copy(alpha = 0.35f)
            }
        ),
        modifier = Modifier.fillMaxWidth()
    ) {
        Row(
            modifier = Modifier
                .fillMaxWidth()
                .padding(14.dp),
            verticalAlignment = Alignment.CenterVertically,
            horizontalArrangement = Arrangement.SpaceBetween
        ) {
            Column(modifier = Modifier.weight(1f)) {
                Text(
                    text = titleMm,
                    fontFamily = MyanmarFontFamily,
                    style = MaterialTheme.typography.titleMedium,
                    fontWeight = FontWeight.Bold
                )
                Text(
                    text = subtitleMm,
                    fontFamily = MyanmarFontFamily,
                    style = MaterialTheme.typography.bodyMedium,
                    color = MaterialTheme.colorScheme.onSurfaceVariant
                )
            }
            OutlinedButton(
                onClick = onToggleDone,
                modifier = Modifier.testTag(testTag)
            ) {
                Icon(
                    imageVector = if (isDone) Icons.Filled.CheckCircle else Icons.Outlined.CheckCircleOutline,
                    contentDescription = null,
                    modifier = Modifier.size(18.dp)
                )
                Spacer(modifier = Modifier.width(6.dp))
                Text(
                    text = if (isDone) "ပြီးဆုံးပြီ" else "ပြီးပြီမှတ်မည်",
                    fontFamily = MyanmarFontFamily
                )
            }
        }
    }
}

@Composable
private fun VocabTabContent(
    chapter: ChapterData,
    isSectionDone: Boolean,
    preferences: StudyPreferences,
    bookmarkedIds: Set<String>,
    onToggleDone: () -> Unit,
    onToggleBookmark: (VocabItem) -> Unit,
    onSpeakVocab: (VocabItem) -> Unit
) {
    LazyColumn(
        contentPadding = PaddingValues(16.dp),
        verticalArrangement = Arrangement.spacedBy(10.dp),
        modifier = Modifier.fillMaxSize()
    ) {
        item {
            SectionHeaderCard(
                titleMm = "言葉 • အခန်း ${chapter.chapterNumber} ဝေါဟာရ (${chapter.vocabulary.size} လုံး)",
                subtitleMm = chapter.teacherIntroMm,
                isDone = isSectionDone,
                onToggleDone = onToggleDone,
                testTag = "done_vocab_btn"
            )
        }

        items(chapter.vocabulary, key = { it.id }) { vocab ->
            VocabCard(
                vocab = vocab,
                globalFurigana = preferences.showFurigana,
                globalMyanmar = preferences.showMyanmar,
                isBookmarked = "vocab_${chapter.chapterNumber}_${vocab.id}" in bookmarkedIds,
                onBookmark = { onToggleBookmark(vocab) },
                onSpeak = { onSpeakVocab(vocab) }
            )
        }
    }
}

@Composable
private fun VocabCard(
    vocab: VocabItem,
    globalFurigana: Boolean,
    globalMyanmar: Boolean,
    isBookmarked: Boolean,
    onBookmark: () -> Unit,
    onSpeak: () -> Unit
) {
    var localFurigana by remember(globalFurigana, vocab.id) { mutableStateOf<Boolean?>(null) }
    var localMyanmar by remember(globalMyanmar, vocab.id) { mutableStateOf<Boolean?>(null) }

    val showKana = localFurigana ?: globalFurigana
    val showMm = localMyanmar ?: globalMyanmar
    val hasDistinctKanji = vocab.kanji.isNotBlank() && vocab.kanji != vocab.kana

    Card(
        colors = CardDefaults.cardColors(containerColor = MaterialTheme.colorScheme.surface),
        border = BorderStroke(1.dp, MaterialTheme.colorScheme.outlineVariant),
        modifier = Modifier.fillMaxWidth()
    ) {
        Column(modifier = Modifier.padding(14.dp)) {
            Row(
                modifier = Modifier.fillMaxWidth(),
                horizontalArrangement = Arrangement.SpaceBetween,
                verticalAlignment = Alignment.CenterVertically
            ) {
                Column(modifier = Modifier.weight(1f)) {
                    Surface(
                        color = MaterialTheme.colorScheme.surfaceVariant,
                        shape = RoundedCornerShape(6.dp)
                    ) {
                        Text(
                            text = vocab.partOfSpeech,
                            style = MaterialTheme.typography.labelSmall,
                            color = MaterialTheme.colorScheme.onSurfaceVariant,
                            modifier = Modifier.padding(horizontal = 7.dp, vertical = 2.dp)
                        )
                    }
                    Spacer(modifier = Modifier.height(6.dp))
                    if (hasDistinctKanji) {
                        if (showKana) {
                            Text(
                                text = vocab.kana,
                                fontFamily = JapaneseFontFamily,
                                fontSize = 12.sp,
                                color = MaterialTheme.colorScheme.primary
                            )
                        }
                        Text(
                            text = vocab.kanji,
                            fontFamily = JapaneseFontFamily,
                            fontSize = 20.sp,
                            fontWeight = FontWeight.Bold,
                            color = MaterialTheme.colorScheme.onSurface,
                            modifier = Modifier.clickable { localFurigana = !showKana }
                        )
                    } else {
                        Text(
                            text = vocab.kana,
                            fontFamily = JapaneseFontFamily,
                            fontSize = 19.sp,
                            fontWeight = FontWeight.Bold,
                            color = MaterialTheme.colorScheme.onSurface
                        )
                    }
                }

                Row(verticalAlignment = Alignment.CenterVertically) {
                    if (hasDistinctKanji) {
                        IconButton(onClick = { localFurigana = !showKana }) {
                            Icon(
                                imageVector = if (showKana) Icons.Outlined.Visibility else Icons.Outlined.VisibilityOff,
                                contentDescription = "Toggle reading",
                                modifier = Modifier.size(18.dp)
                            )
                        }
                    }
                    IconButton(onClick = onSpeak) {
                        Icon(
                            imageVector = Icons.AutoMirrored.Outlined.VolumeUp,
                            contentDescription = "Listen vocabulary pronunciation",
                            modifier = Modifier.size(20.dp),
                            tint = MaterialTheme.colorScheme.primary
                        )
                    }
                    IconButton(onClick = onBookmark) {
                        Icon(
                            imageVector = if (isBookmarked) Icons.Filled.Bookmark else Icons.Outlined.BookmarkBorder,
                            contentDescription = "Bookmark vocabulary",
                            tint = if (isBookmarked) MaterialTheme.colorScheme.secondary else MaterialTheme.colorScheme.onSurfaceVariant
                        )
                    }
                }
            }

            Spacer(modifier = Modifier.height(8.dp))

            if (showMm) {
                Surface(
                    color = MaterialTheme.colorScheme.surfaceVariant.copy(alpha = 0.55f),
                    shape = RoundedCornerShape(10.dp),
                    modifier = Modifier
                        .fillMaxWidth()
                        .clickable { localMyanmar = false }
                ) {
                    Column(modifier = Modifier.padding(horizontal = 12.dp, vertical = 8.dp)) {
                        Text(
                            text = vocab.meaningMm,
                            fontFamily = MyanmarFontFamily,
                            style = MaterialTheme.typography.bodyLarge,
                            color = MaterialTheme.colorScheme.onSurface
                        )
                        if (vocab.noteMm.isNotBlank()) {
                            Spacer(modifier = Modifier.height(3.dp))
                            Text(
                                text = vocab.noteMm,
                                fontFamily = MyanmarFontFamily,
                                style = MaterialTheme.typography.bodyMedium,
                                fontSize = 12.sp,
                                color = MaterialTheme.colorScheme.primary
                            )
                        }
                    }
                }
            } else {
                Surface(
                    color = MaterialTheme.colorScheme.surfaceVariant.copy(alpha = 0.3f),
                    shape = RoundedCornerShape(10.dp),
                    modifier = Modifier
                        .fillMaxWidth()
                        .clickable { localMyanmar = true }
                ) {
                    Text(
                        text = "အနက်ကြည့်ရန် နှိပ်ပါ",
                        fontFamily = MyanmarFontFamily,
                        style = MaterialTheme.typography.labelLarge,
                        color = MaterialTheme.colorScheme.onSurfaceVariant,
                        modifier = Modifier.padding(horizontal = 12.dp, vertical = 10.dp)
                    )
                }
            }
        }
    }
}

@Composable
private fun GrammarTabContent(
    chapter: ChapterData,
    isSectionDone: Boolean,
    preferences: StudyPreferences,
    bookmarkedIds: Set<String>,
    onToggleDone: () -> Unit,
    onToggleBookmark: (id: String, type: String, titleJp: String, sub: String, mm: String) -> Unit,
    onSpeakSentence: (id: String, jpPlain: String) -> Unit
) {
    LazyColumn(
        contentPadding = PaddingValues(16.dp),
        verticalArrangement = Arrangement.spacedBy(12.dp),
        modifier = Modifier.fillMaxSize()
    ) {
        item {
            SectionHeaderCard(
                titleMm = "文型・例文・文法 • ဝါကျပုံစံနှင့် သဒ္ဒါ",
                subtitleMm = "ဝါကျတစ်ကြောင်းချင်းစီရှိ မျက်လုံးပုံ/ဘာသာပြန်/အသံခလုတ်ကို နှိပ်ပြီး ကိုယ်တိုင်စစ်ဆေးနိုင်ပါသည်။",
                isDone = isSectionDone,
                onToggleDone = onToggleDone,
                testTag = "done_grammar_btn"
            )
        }

        if (chapter.bunkei.isNotEmpty()) {
            item {
                Text(
                    text = "文型 (အဓိက ဝါကျပုံစံများ)",
                    fontFamily = MyanmarFontFamily,
                    style = MaterialTheme.typography.titleMedium,
                    color = MaterialTheme.colorScheme.primary
                )
            }
            items(chapter.bunkei, key = { "bunkei_${it.id}" }) { s ->
                Card(
                    colors = CardDefaults.cardColors(containerColor = MaterialTheme.colorScheme.surface),
                    border = BorderStroke(1.dp, MaterialTheme.colorScheme.outlineVariant)
                ) {
                    Box(modifier = Modifier.padding(14.dp)) {
                        StudySentenceBlock(
                            jpRuby = s.jpRuby,
                            meaningMm = s.mm,
                            noteMm = s.noteMm,
                            globalShowFurigana = preferences.showFurigana,
                            globalShowMyanmar = preferences.showMyanmar,
                            badgeText = "文型",
                            onSpeak = { onSpeakSentence("bunkei_${s.id}", FuriganaParser.stripFurigana(s.jpRuby)) },
                            testTagPrefix = "bunkei_${s.id}"
                        )
                    }
                }
            }
        }

        if (chapter.reibun.isNotEmpty()) {
            item {
                Text(
                    text = "例文 (စံပြဥပမာဝါကျများ)",
                    fontFamily = MyanmarFontFamily,
                    style = MaterialTheme.typography.titleMedium,
                    color = MaterialTheme.colorScheme.primary
                )
            }
            items(chapter.reibun, key = { "reibun_${it.id}" }) { s ->
                Card(
                    colors = CardDefaults.cardColors(containerColor = MaterialTheme.colorScheme.surface),
                    border = BorderStroke(1.dp, MaterialTheme.colorScheme.outlineVariant)
                ) {
                    Box(modifier = Modifier.padding(14.dp)) {
                        StudySentenceBlock(
                            jpRuby = s.jpRuby,
                            meaningMm = s.mm,
                            noteMm = s.noteMm,
                            globalShowFurigana = preferences.showFurigana,
                            globalShowMyanmar = preferences.showMyanmar,
                            badgeText = "例文",
                            onSpeak = { onSpeakSentence("reibun_${s.id}", FuriganaParser.stripFurigana(s.jpRuby)) },
                            testTagPrefix = "reibun_${s.id}"
                        )
                    }
                }
            }
        }

        item {
            Text(
                text = "文法解説 (သဒ္ဒါရှင်းလင်းချက်များ)",
                fontFamily = MyanmarFontFamily,
                style = MaterialTheme.typography.titleMedium,
                color = MaterialTheme.colorScheme.primary
            )
        }

        items(chapter.grammarPoints, key = { "gp_${it.id}" }) { gp ->
            val bmId = "gram_${chapter.chapterNumber}_${gp.id}"
            Card(
                colors = CardDefaults.cardColors(containerColor = MaterialTheme.colorScheme.surface),
                border = BorderStroke(1.dp, MaterialTheme.colorScheme.outlineVariant)
            ) {
                Column(modifier = Modifier.padding(14.dp)) {
                    Row(
                        modifier = Modifier.fillMaxWidth(),
                        horizontalArrangement = Arrangement.SpaceBetween,
                        verticalAlignment = Alignment.CenterVertically
                    ) {
                        Column(modifier = Modifier.weight(1f)) {
                            FuriganaText(
                                jpRuby = gp.patternJp,
                                showFurigana = preferences.showFurigana,
                                fontSize = 18.sp,
                                fontWeight = FontWeight.Bold,
                                textColor = MaterialTheme.colorScheme.primary
                            )
                            Spacer(modifier = Modifier.height(4.dp))
                            Text(
                                text = gp.titleMm,
                                fontFamily = MyanmarFontFamily,
                                style = MaterialTheme.typography.titleMedium
                            )
                        }
                        IconButton(
                            onClick = {
                                onToggleBookmark(
                                    bmId,
                                    "GRAMMAR",
                                    FuriganaParser.stripFurigana(gp.patternJp),
                                    gp.titleMm,
                                    gp.explanationMm
                                )
                            }
                        ) {
                            Icon(
                                imageVector = if (bmId in bookmarkedIds) Icons.Filled.Bookmark else Icons.Outlined.BookmarkBorder,
                                contentDescription = "Bookmark grammar",
                                tint = if (bmId in bookmarkedIds) MaterialTheme.colorScheme.secondary else MaterialTheme.colorScheme.onSurfaceVariant
                            )
                        }
                    }

                    Spacer(modifier = Modifier.height(8.dp))
                    Text(
                        text = gp.explanationMm,
                        fontFamily = MyanmarFontFamily,
                        style = MaterialTheme.typography.bodyLarge
                    )

                    if (gp.tipMm.isNotBlank()) {
                        Spacer(modifier = Modifier.height(8.dp))
                        Surface(
                            color = MaterialTheme.colorScheme.secondaryContainer.copy(alpha = 0.55f),
                            shape = RoundedCornerShape(10.dp),
                            modifier = Modifier.fillMaxWidth()
                        ) {
                            Row(
                                modifier = Modifier.padding(10.dp),
                                verticalAlignment = Alignment.Top
                            ) {
                                Icon(
                                    imageVector = Icons.Outlined.Lightbulb,
                                    contentDescription = null,
                                    tint = MaterialTheme.colorScheme.secondary,
                                    modifier = Modifier.size(18.dp)
                                )
                                Spacer(modifier = Modifier.width(8.dp))
                                Text(
                                    text = gp.tipMm,
                                    fontFamily = MyanmarFontFamily,
                                    style = MaterialTheme.typography.bodyMedium
                                )
                            }
                        }
                    }

                    if (gp.examples.isNotEmpty()) {
                        Spacer(modifier = Modifier.height(10.dp))
                        gp.examples.forEach { ex ->
                            Spacer(modifier = Modifier.height(6.dp))
                            StudySentenceBlock(
                                jpRuby = ex.jpRuby,
                                meaningMm = ex.mm,
                                noteMm = ex.noteMm,
                                globalShowFurigana = preferences.showFurigana,
                                globalShowMyanmar = preferences.showMyanmar,
                                testTagPrefix = "gp_${gp.id}_${ex.id}"
                            )
                        }
                    }
                }
            }
        }
    }
}

@Composable
private fun PracticeTabContent(
    chapter: ChapterData,
    isSectionDone: Boolean,
    preferences: StudyPreferences,
    onToggleDone: () -> Unit,
    onSpeakSentence: (id: String, jpPlain: String) -> Unit
) {
    LazyColumn(
        contentPadding = PaddingValues(16.dp),
        verticalArrangement = Arrangement.spacedBy(12.dp),
        modifier = Modifier.fillMaxSize()
    ) {
        item {
            SectionHeaderCard(
                titleMm = "練習 A / B / C • လေ့ကျင့်ခန်းများ",
                subtitleMm = "練習 B တွင် အရင်ဖြေကြည့်ပြီးမှ 'အဖြေကြည့်မည်' ခလုတ်ကို နှိပ်၍ စစ်ဆေးပါ။",
                isDone = isSectionDone,
                onToggleDone = onToggleDone,
                testTag = "done_practice_btn"
            )
        }

        if (chapter.renshuuA.isNotEmpty()) {
            item {
                Text(
                    text = "練習 A (ဝါကျတည်ဆောက်ပုံ ဇယား)",
                    fontFamily = MyanmarFontFamily,
                    style = MaterialTheme.typography.titleMedium,
                    color = MaterialTheme.colorScheme.primary
                )
            }
            items(chapter.renshuuA, key = { "ra_${it.id}" }) { itemA ->
                Card(
                    colors = CardDefaults.cardColors(containerColor = MaterialTheme.colorScheme.surface),
                    border = BorderStroke(1.dp, MaterialTheme.colorScheme.outlineVariant)
                ) {
                    Column(modifier = Modifier.padding(14.dp).fillMaxWidth()) {
                        FuriganaText(
                            jpRuby = itemA.patternJp,
                            showFurigana = preferences.showFurigana,
                            fontSize = 16.sp,
                            fontWeight = FontWeight.Medium
                        )
                        if (preferences.showMyanmar) {
                            Spacer(modifier = Modifier.height(6.dp))
                            Text(
                                text = itemA.breakdownMm,
                                fontFamily = MyanmarFontFamily,
                                style = MaterialTheme.typography.bodyMedium,
                                color = MaterialTheme.colorScheme.onSurfaceVariant
                            )
                        }
                    }
                }
            }
        }

        if (chapter.renshuuB.isNotEmpty()) {
            item {
                Text(
                    text = "練習 B (ကိုယ်တိုင်ဖြေကြည့်ရန် လေ့ကျင့်ခန်း)",
                    fontFamily = MyanmarFontFamily,
                    style = MaterialTheme.typography.titleMedium,
                    color = MaterialTheme.colorScheme.primary
                )
            }
            items(chapter.renshuuB, key = { "rb_${it.id}" }) { itemB ->
                ExerciseBCard(itemB = itemB, preferences = preferences)
            }
        }

        if (chapter.renshuuC.isNotEmpty()) {
            item {
                Text(
                    text = "練習 C (စကားပြော လေ့ကျင့်ခန်း)",
                    fontFamily = MyanmarFontFamily,
                    style = MaterialTheme.typography.titleMedium,
                    color = MaterialTheme.colorScheme.primary
                )
            }
            items(chapter.renshuuC, key = { "rc_${it.id}" }) { itemC ->
                Card(
                    colors = CardDefaults.cardColors(containerColor = MaterialTheme.colorScheme.surface),
                    border = BorderStroke(1.dp, MaterialTheme.colorScheme.outlineVariant)
                ) {
                    Column(modifier = Modifier.padding(14.dp).fillMaxWidth()) {
                        Text(
                            text = itemC.titleMm,
                            fontFamily = MyanmarFontFamily,
                            style = MaterialTheme.typography.titleMedium,
                            color = MaterialTheme.colorScheme.secondary
                        )
                        Spacer(modifier = Modifier.height(8.dp))
                        itemC.dialogue.forEachIndexed { idx, line ->
                            Spacer(modifier = Modifier.height(6.dp))
                            StudySentenceBlock(
                                jpRuby = "${line.speakerJp}: ${line.jpRuby}",
                                meaningMm = "${line.speakerMm}: ${line.mm}",
                                globalShowFurigana = preferences.showFurigana,
                                globalShowMyanmar = preferences.showMyanmar,
                                onSpeak = { onSpeakSentence("rc_${itemC.id}_$idx", FuriganaParser.stripFurigana(line.jpRuby)) },
                                testTagPrefix = "rc_${itemC.id}_$idx"
                            )
                        }
                    }
                }
            }
        }

        if (chapter.studyTipMm.isNotBlank()) {
            item {
                Card(
                    colors = CardDefaults.cardColors(
                        containerColor = MaterialTheme.colorScheme.secondaryContainer.copy(alpha = 0.4f)
                    )
                ) {
                    Row(modifier = Modifier.padding(14.dp)) {
                        Icon(
                            imageVector = Icons.Outlined.Lightbulb,
                            contentDescription = null,
                            tint = MaterialTheme.colorScheme.secondary
                        )
                        Spacer(modifier = Modifier.width(10.dp))
                        Column {
                            Text(
                                text = "အခန်း ${chapter.chapterNumber} ဆရာ့အကြံပြုချက်",
                                fontFamily = MyanmarFontFamily,
                                style = MaterialTheme.typography.titleMedium
                            )
                            Spacer(modifier = Modifier.height(4.dp))
                            Text(
                                text = chapter.studyTipMm,
                                fontFamily = MyanmarFontFamily,
                                style = MaterialTheme.typography.bodyMedium
                            )
                        }
                    }
                }
            }
        }
    }
}

@Composable
private fun ExerciseBCard(
    itemB: ExerciseBItem,
    preferences: StudyPreferences
) {
    var revealed by remember(itemB.id) { mutableStateOf(false) }

    Card(
        colors = CardDefaults.cardColors(containerColor = MaterialTheme.colorScheme.surface),
        border = BorderStroke(1.dp, MaterialTheme.colorScheme.outlineVariant)
    ) {
        Column(modifier = Modifier.padding(14.dp).fillMaxWidth()) {
            FuriganaText(
                jpRuby = itemB.promptJp,
                showFurigana = preferences.showFurigana,
                fontSize = 16.sp
            )
            Spacer(modifier = Modifier.height(8.dp))
            OutlinedButton(
                onClick = { revealed = !revealed },
                modifier = Modifier.testTag("reveal_rb_${itemB.id}")
            ) {
                Text(
                    text = if (revealed) "အဖြေဝှက်မည်" else "အဖြေကြည့်မည်",
                    fontFamily = MyanmarFontFamily
                )
            }
            AnimatedVisibility(visible = revealed) {
                Column(modifier = Modifier.padding(top = 8.dp)) {
                    StudySentenceBlock(
                        jpRuby = itemB.answerJp,
                        meaningMm = itemB.mm,
                        globalShowFurigana = preferences.showFurigana,
                        globalShowMyanmar = preferences.showMyanmar,
                        badgeText = "解答",
                        testTagPrefix = "rb_ans_${itemB.id}"
                    )
                }
            }
        }
    }
}

@Composable
private fun ConversationMediaTabContent(
    chapter: ChapterData,
    isSectionDone: Boolean,
    preferences: StudyPreferences,
    audioState: AudioUiState,
    onToggleDone: () -> Unit,
    onPlayAudio: (slotId: String, rawName: String?, fallbackJp: String) -> Unit,
    onPlayDialogue: (slotId: String, rawName: String?, lines: List<Pair<String, String>>) -> Unit,
    onReplayAudio: () -> Unit,
    onSpeedChange: (Float) -> Unit
) {
    val dialoguePairs = remember(chapter) {
        chapter.kaiwa.lines.map { it.speakerMm to FuriganaParser.stripFurigana(it.jpRuby) }
    }
    val fullKaiwaText = remember(dialoguePairs) {
        dialoguePairs.joinToString("。") { it.second }
    }
    val audioSlot = chapter.mediaSlots.firstOrNull { it.id == chapter.kaiwa.audioSlotId }

    LazyColumn(
        contentPadding = PaddingValues(16.dp),
        verticalArrangement = Arrangement.spacedBy(12.dp),
        modifier = Modifier.fillMaxSize()
    ) {
        item {
            SectionHeaderCard(
                titleMm = "会話・読解・聴解 • စကားပြော၊ အဖတ်နှင့် နားထောင်မှု",
                subtitleMm = "${chapter.kaiwa.titleJp} — ${chapter.kaiwa.contextMm}",
                isDone = isSectionDone,
                onToggleDone = onToggleDone,
                testTag = "done_kaiwa_btn"
            )
        }

        item {
            AudioPlayerCard(
                slotId = chapter.kaiwa.audioSlotId,
                titleMm = "会話 အသံဖိုင် (${chapter.kaiwa.titleMm})",
                rawAssetName = audioSlot?.bundledRawName,
                fallbackJapaneseText = fullKaiwaText,
                audioState = audioState,
                currentSpeed = preferences.playbackSpeed,
                onPlayPause = {
                    onPlayDialogue(chapter.kaiwa.audioSlotId, audioSlot?.bundledRawName, dialoguePairs)
                },
                onReplay = onReplayAudio,
                onSpeedChange = onSpeedChange
            )
        }

        val illustrationSlots = chapter.mediaSlots.filter { it.type == com.example.model.MediaType.ILLUSTRATION }
        items(illustrationSlots, key = { it.id }) { slot ->
            IllustrationSlotCard(slot = slot, chapterNumber = chapter.chapterNumber)
        }

        item {
            Text(
                text = "会話 (${chapter.kaiwa.titleJp})",
                fontFamily = JapaneseFontFamily,
                style = MaterialTheme.typography.titleMedium,
                color = MaterialTheme.colorScheme.primary
            )
        }

        items(chapter.kaiwa.lines.indices.toList(), key = { "kaiwa_line_$it" }) { index ->
            val line = chapter.kaiwa.lines[index]
            val isSpeakingLine = audioState.activeSlotId == chapter.kaiwa.audioSlotId &&
                audioState.activeDialogueLineIndex == index
            Card(
                colors = CardDefaults.cardColors(
                    containerColor = if (isSpeakingLine) {
                        MaterialTheme.colorScheme.primaryContainer.copy(alpha = 0.45f)
                    } else {
                        MaterialTheme.colorScheme.surface
                    }
                ),
                border = BorderStroke(
                    width = if (isSpeakingLine) 1.5.dp else 1.dp,
                    color = if (isSpeakingLine) MaterialTheme.colorScheme.primary else MaterialTheme.colorScheme.outlineVariant
                )
            ) {
                Column(modifier = Modifier.padding(14.dp)) {
                    StudySentenceBlock(
                        jpRuby = line.jpRuby,
                        meaningMm = line.mm,
                        globalShowFurigana = preferences.showFurigana,
                        globalShowMyanmar = preferences.showMyanmar,
                        badgeText = "${line.speakerJp} (${line.speakerMm})",
                        onSpeak = {
                            onPlayAudio(
                                "kaiwa_line_${chapter.chapterNumber}_$index",
                                null,
                                FuriganaParser.stripFurigana(line.jpRuby)
                            )
                        },
                        testTagPrefix = "kaiwa_${chapter.chapterNumber}_$index"
                    )
                }
            }
        }

        chapter.dokkai?.let { dokkai ->
            item {
                Spacer(modifier = Modifier.height(6.dp))
                Text(
                    text = "読解 • စာဖတ်စွမ်းရည် (${dokkai.titleJp})",
                    fontFamily = MyanmarFontFamily,
                    style = MaterialTheme.typography.titleMedium,
                    color = MaterialTheme.colorScheme.primary
                )
            }
            item {
                Card(
                    colors = CardDefaults.cardColors(containerColor = MaterialTheme.colorScheme.surface),
                    border = BorderStroke(1.dp, MaterialTheme.colorScheme.outlineVariant)
                ) {
                    Column(modifier = Modifier.padding(14.dp)) {
                        Text(
                            text = dokkai.titleMm,
                            fontFamily = MyanmarFontFamily,
                            style = MaterialTheme.typography.titleMedium
                        )
                        Spacer(modifier = Modifier.height(8.dp))
                        StudySentenceBlock(
                            jpRuby = dokkai.passageRuby,
                            meaningMm = dokkai.passageMm,
                            globalShowFurigana = preferences.showFurigana,
                            globalShowMyanmar = preferences.showMyanmar,
                            badgeText = "読解",
                            testTagPrefix = "dokkai_${chapter.chapterNumber}"
                        )
                        if (dokkai.questions.isNotEmpty()) {
                            Spacer(modifier = Modifier.height(10.dp))
                            dokkai.questions.forEachIndexed { qIdx, q ->
                                var showAns by remember { mutableStateOf(false) }
                                Spacer(modifier = Modifier.height(8.dp))
                                FuriganaText(
                                    jpRuby = "Q${qIdx + 1}: ${q.questionRuby}",
                                    showFurigana = preferences.showFurigana,
                                    fontSize = 15.sp
                                )
                                if (preferences.showMyanmar) {
                                    Text(
                                        text = q.questionMm,
                                        fontFamily = MyanmarFontFamily,
                                        style = MaterialTheme.typography.bodyMedium,
                                        color = MaterialTheme.colorScheme.onSurfaceVariant
                                    )
                                }
                                TextButton(onClick = { showAns = !showAns }) {
                                    Text(
                                        text = if (showAns) "အဖြေပိတ်မည်" else "မေးခွန်းအဖြေ ကြည့်မည်",
                                        fontFamily = MyanmarFontFamily
                                    )
                                }
                                AnimatedVisibility(visible = showAns) {
                                    StudySentenceBlock(
                                        jpRuby = q.answerJp,
                                        meaningMm = q.answerMm,
                                        globalShowFurigana = preferences.showFurigana,
                                        globalShowMyanmar = preferences.showMyanmar,
                                        badgeText = "解答",
                                        testTagPrefix = "dokkai_ans_${chapter.chapterNumber}_$qIdx"
                                    )
                                }
                            }
                        }
                    }
                }
            }
        }

        chapter.choukai?.let { choukai ->
            val choukaiText = choukai.prompts.joinToString("。") {
                FuriganaParser.stripFurigana(it.transcriptRuby)
            }
            val choukaiSlot = chapter.mediaSlots.firstOrNull { it.id == choukai.audioSlotId }
            item {
                Spacer(modifier = Modifier.height(6.dp))
                Text(
                    text = "聴解 • နားထောင်စွမ်းရည် (${choukai.titleMm})",
                    fontFamily = MyanmarFontFamily,
                    style = MaterialTheme.typography.titleMedium,
                    color = MaterialTheme.colorScheme.primary
                )
            }
            item {
                AudioPlayerCard(
                    slotId = choukai.audioSlotId,
                    titleMm = choukai.titleMm,
                    rawAssetName = choukaiSlot?.bundledRawName,
                    fallbackJapaneseText = choukaiText,
                    audioState = audioState,
                    currentSpeed = preferences.playbackSpeed,
                    onPlayPause = {
                        onPlayAudio(choukai.audioSlotId, choukaiSlot?.bundledRawName, choukaiText)
                    },
                    onReplay = onReplayAudio,
                    onSpeedChange = onSpeedChange
                )
            }
            item {
                Card(
                    colors = CardDefaults.cardColors(containerColor = MaterialTheme.colorScheme.surface),
                    border = BorderStroke(1.dp, MaterialTheme.colorScheme.outlineVariant)
                ) {
                    Column(modifier = Modifier.padding(14.dp)) {
                        Text(
                            text = choukai.instructionMm,
                            fontFamily = MyanmarFontFamily,
                            style = MaterialTheme.typography.bodyMedium,
                            color = MaterialTheme.colorScheme.onSurfaceVariant
                        )
                        choukai.prompts.forEachIndexed { idx, prompt ->
                            Spacer(modifier = Modifier.height(10.dp))
                            StudySentenceBlock(
                                jpRuby = prompt.transcriptRuby,
                                meaningMm = prompt.answerMm,
                                globalShowFurigana = preferences.showFurigana,
                                globalShowMyanmar = preferences.showMyanmar,
                                badgeText = prompt.label,
                                testTagPrefix = "choukai_${chapter.chapterNumber}_$idx"
                            )
                        }
                    }
                }
            }
        }
    }
}

@Composable
private fun ChapterBugReportDialog(
    chapterNumber: Int,
    onDismiss: () -> Unit,
    onSubmit: (String, String) -> Unit
) {
    var title by remember { mutableStateOf("အခန်း $chapterNumber စာလုံး/ဘာသာပြန် ပြင်ဆင်ချက်") }
    var details by remember { mutableStateOf("") }

    AlertDialog(
        onDismissRequest = onDismiss,
        title = {
            Text(
                text = "အခန်း $chapterNumber အမှားသတင်းပို့ရန်",
                fontFamily = MyanmarFontFamily
            )
        },
        text = {
            Column(verticalArrangement = Arrangement.spacedBy(10.dp)) {
                Text(
                    text = "App version, Data version, Chapter ID ($chapterNumber) နှင့် စက်အချက်အလက်များကို အလိုအလျောက် ပူးတွဲသိမ်းဆည်းပေးပါမည်။",
                    fontFamily = MyanmarFontFamily,
                    style = MaterialTheme.typography.bodyMedium
                )
                OutlinedTextField(
                    value = title,
                    onValueChange = { title = it },
                    label = { Text("ခေါင်းစဉ်") },
                    singleLine = true,
                    modifier = Modifier.fillMaxWidth()
                )
                OutlinedTextField(
                    value = details,
                    onValueChange = { details = it },
                    label = { Text("တွေ့ရှိသည့် အမှား/အကြံပြုချက်") },
                    minLines = 3,
                    modifier = Modifier.fillMaxWidth()
                )
            }
        },
        confirmButton = {
            Button(
                onClick = { onSubmit(title, details) },
                enabled = details.isNotBlank()
            ) {
                Text("သိမ်းဆည်းမည်", fontFamily = MyanmarFontFamily)
            }
        },
        dismissButton = {
            TextButton(onClick = onDismiss) {
                Text("မလုပ်တော့ပါ", fontFamily = MyanmarFontFamily)
            }
        }
    )
}
