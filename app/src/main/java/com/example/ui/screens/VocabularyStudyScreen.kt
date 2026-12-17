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
import androidx.compose.foundation.layout.padding
import androidx.compose.foundation.layout.size
import androidx.compose.foundation.layout.width
import androidx.compose.foundation.layout.widthIn
import androidx.compose.foundation.lazy.LazyColumn
import androidx.compose.foundation.lazy.LazyRow
import androidx.compose.foundation.lazy.items
import androidx.compose.foundation.shape.RoundedCornerShape
import androidx.compose.material.icons.Icons
import androidx.compose.material.icons.automirrored.filled.ArrowBack
import androidx.compose.material.icons.automirrored.filled.KeyboardArrowLeft
import androidx.compose.material.icons.automirrored.filled.KeyboardArrowRight
import androidx.compose.material.icons.automirrored.outlined.VolumeUp
import androidx.compose.material.icons.filled.Bookmark
import androidx.compose.material.icons.outlined.BookmarkBorder
import androidx.compose.material.icons.outlined.School
import androidx.compose.material.icons.outlined.Translate
import androidx.compose.material.icons.outlined.Visibility
import androidx.compose.material.icons.outlined.VisibilityOff
import androidx.compose.material3.Card
import androidx.compose.material3.CardDefaults
import androidx.compose.material3.ExperimentalMaterial3Api
import androidx.compose.material3.FilterChip
import androidx.compose.material3.Icon
import androidx.compose.material3.IconButton
import androidx.compose.material3.MaterialTheme
import androidx.compose.material3.Scaffold
import androidx.compose.material3.Surface
import androidx.compose.material3.Text
import androidx.compose.material3.TopAppBar
import androidx.compose.runtime.Composable
import androidx.compose.runtime.getValue
import androidx.compose.runtime.mutableIntStateOf
import androidx.compose.runtime.mutableStateOf
import androidx.compose.runtime.remember
import androidx.compose.runtime.setValue
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.platform.testTag
import androidx.compose.ui.text.font.FontWeight
import androidx.compose.ui.unit.dp
import androidx.compose.ui.unit.sp
import com.example.data.local.BookmarkEntity
import com.example.data.local.StudyPreferences
import com.example.model.ChapterData
import com.example.model.VocabItem
import com.example.ui.theme.JapaneseFontFamily
import com.example.ui.theme.MyanmarFontFamily

@OptIn(ExperimentalMaterial3Api::class)
@Composable
fun VocabularyStudyScreen(
    chapters: List<ChapterData>,
    preferences: StudyPreferences,
    bookmarks: List<BookmarkEntity>,
    onBack: () -> Unit,
    onToggleGlobalFurigana: () -> Unit,
    onToggleGlobalMyanmar: () -> Unit,
    onSpeakVocab: (Int, VocabItem) -> Unit,
    onToggleBookmark: (Int, VocabItem) -> Unit,
    onOpenFullChapter: (Int) -> Unit,
    modifier: Modifier = Modifier
) {
    BackHandler { onBack() }

    val sortedChapters = remember(chapters) { chapters.sortedBy { it.chapterNumber } }
    var selectedChapterNumber by remember { mutableIntStateOf(sortedChapters.firstOrNull()?.chapterNumber ?: 1) }
    var selfTestQuizMode by remember { mutableStateOf(false) }

    val currentChapter = remember(sortedChapters, selectedChapterNumber) {
        sortedChapters.firstOrNull { it.chapterNumber == selectedChapterNumber } ?: sortedChapters.firstOrNull()
    }
    val bookmarkedIds = remember(bookmarks) { bookmarks.map { it.id }.toSet() }

    Scaffold(
        topBar = {
            TopAppBar(
                title = {
                    Column {
                        Text(
                            text = "語彙 • ဝေါဟာရ လေ့ကျင့်ခန်း",
                            style = MaterialTheme.typography.titleMedium,
                            fontWeight = FontWeight.Bold
                        )
                        Text(
                            text = "အခန်း ၁ – ၅၀ အလိုက် ကျက်မှတ်ရန်",
                            fontFamily = MyanmarFontFamily,
                            style = MaterialTheme.typography.bodySmall,
                            color = MaterialTheme.colorScheme.onSurfaceVariant
                        )
                    }
                },
                navigationIcon = {
                    IconButton(
                        onClick = onBack,
                        modifier = Modifier.testTag("vocab_study_back_button")
                    ) {
                        Icon(
                            imageVector = Icons.AutoMirrored.Filled.ArrowBack,
                            contentDescription = "Back to Home"
                        )
                    }
                }
            )
        }
    ) { innerPadding ->
        Box(
            modifier = modifier
                .fillMaxSize()
                .padding(innerPadding),
            contentAlignment = Alignment.TopCenter
        ) {
            Column(
                modifier = Modifier
                    .fillMaxSize()
                    .widthIn(max = 760.dp)
            ) {
                Surface(
                    color = MaterialTheme.colorScheme.surfaceVariant.copy(alpha = 0.45f),
                    modifier = Modifier.fillMaxWidth()
                ) {
                    Column(modifier = Modifier.padding(horizontal = 14.dp, vertical = 10.dp)) {
                        Row(
                            modifier = Modifier.fillMaxWidth(),
                            horizontalArrangement = Arrangement.spacedBy(8.dp),
                            verticalAlignment = Alignment.CenterVertically
                        ) {
                            FilterChip(
                                selected = !selfTestQuizMode && preferences.showFurigana,
                                onClick = {
                                    selfTestQuizMode = false
                                    onToggleGlobalFurigana()
                                },
                                leadingIcon = {
                                    Icon(
                                        imageVector = if (preferences.showFurigana && !selfTestQuizMode) Icons.Outlined.Visibility else Icons.Outlined.VisibilityOff,
                                        contentDescription = null,
                                        modifier = Modifier.size(18.dp)
                                    )
                                },
                                label = { Text("Kana", fontFamily = MyanmarFontFamily) },
                                modifier = Modifier.testTag("vocab_study_toggle_kana")
                            )
                            FilterChip(
                                selected = !selfTestQuizMode && preferences.showMyanmar,
                                onClick = {
                                    selfTestQuizMode = false
                                    onToggleGlobalMyanmar()
                                },
                                leadingIcon = {
                                    Icon(
                                        imageVector = Icons.Outlined.Translate,
                                        contentDescription = null,
                                        modifier = Modifier.size(18.dp)
                                    )
                                },
                                label = { Text("မြန်မာ", fontFamily = MyanmarFontFamily) },
                                modifier = Modifier.testTag("vocab_study_toggle_mm")
                            )
                            FilterChip(
                                selected = selfTestQuizMode,
                                onClick = { selfTestQuizMode = !selfTestQuizMode },
                                leadingIcon = {
                                    Icon(
                                        imageVector = Icons.Outlined.School,
                                        contentDescription = null,
                                        modifier = Modifier.size(18.dp)
                                    )
                                },
                                label = { Text("အလွတ်ကျက်", fontFamily = MyanmarFontFamily) },
                                modifier = Modifier.testTag("vocab_study_quiz_mode")
                            )
                        }

                        Spacer(modifier = Modifier.height(6.dp))

                        LazyRow(
                            horizontalArrangement = Arrangement.spacedBy(6.dp)
                        ) {
                            items(sortedChapters, key = { it.chapterNumber }) { ch ->
                                val selected = ch.chapterNumber == selectedChapterNumber
                                FilterChip(
                                    selected = selected,
                                    onClick = { selectedChapterNumber = ch.chapterNumber },
                                    label = { Text("Ch ${ch.chapterNumber}") },
                                    modifier = Modifier.testTag("vocab_ch_chip_${ch.chapterNumber}")
                                )
                            }
                        }
                    }
                }

                if (currentChapter != null) {
                    LazyColumn(
                        contentPadding = PaddingValues(16.dp),
                        verticalArrangement = Arrangement.spacedBy(10.dp),
                        modifier = Modifier.fillMaxSize()
                    ) {
                        item {
                            Card(
                                colors = CardDefaults.cardColors(
                                    containerColor = MaterialTheme.colorScheme.primaryContainer.copy(alpha = 0.4f)
                                ),
                                border = BorderStroke(1.dp, MaterialTheme.colorScheme.outlineVariant)
                            ) {
                                Row(
                                    modifier = Modifier
                                        .fillMaxWidth()
                                        .padding(12.dp),
                                    verticalAlignment = Alignment.CenterVertically,
                                    horizontalArrangement = Arrangement.SpaceBetween
                                ) {
                                    IconButton(
                                        onClick = {
                                            if (selectedChapterNumber > 1) selectedChapterNumber -= 1
                                        },
                                        enabled = selectedChapterNumber > 1
                                    ) {
                                        Icon(Icons.AutoMirrored.Filled.KeyboardArrowLeft, contentDescription = "Previous chapter")
                                    }

                                    Column(
                                        modifier = Modifier
                                            .weight(1f)
                                            .clickable { onOpenFullChapter(currentChapter.chapterNumber) },
                                        horizontalAlignment = Alignment.CenterHorizontally
                                    ) {
                                        Text(
                                            text = "第${currentChapter.chapterNumber}課 • ${currentChapter.jlptLevel.label} (${currentChapter.vocabulary.size} လုံး)",
                                            style = MaterialTheme.typography.titleMedium,
                                            fontWeight = FontWeight.Bold
                                        )
                                        Text(
                                            text = currentChapter.titleMm,
                                            fontFamily = MyanmarFontFamily,
                                            style = MaterialTheme.typography.bodyMedium,
                                            color = MaterialTheme.colorScheme.onSurfaceVariant
                                        )
                                    }

                                    IconButton(
                                        onClick = {
                                            if (selectedChapterNumber < sortedChapters.size) selectedChapterNumber += 1
                                        },
                                        enabled = selectedChapterNumber < sortedChapters.size
                                    ) {
                                        Icon(Icons.AutoMirrored.Filled.KeyboardArrowRight, contentDescription = "Next chapter")
                                    }
                                }
                            }
                        }

                        items(currentChapter.vocabulary, key = { "${currentChapter.chapterNumber}_${it.id}" }) { vocab ->
                            VocabStudyCard(
                                vocab = vocab,
                                effectiveGlobalKana = if (selfTestQuizMode) false else preferences.showFurigana,
                                effectiveGlobalMm = if (selfTestQuizMode) false else preferences.showMyanmar,
                                isBookmarked = "vocab_${currentChapter.chapterNumber}_${vocab.id}" in bookmarkedIds,
                                onSpeak = { onSpeakVocab(currentChapter.chapterNumber, vocab) },
                                onBookmark = { onToggleBookmark(currentChapter.chapterNumber, vocab) }
                            )
                        }
                    }
                }
            }
        }
    }
}

@Composable
private fun VocabStudyCard(
    vocab: VocabItem,
    effectiveGlobalKana: Boolean,
    effectiveGlobalMm: Boolean,
    isBookmarked: Boolean,
    onSpeak: () -> Unit,
    onBookmark: () -> Unit
) {
    var localKana by remember(effectiveGlobalKana, vocab.id) { mutableStateOf<Boolean?>(null) }
    var localMm by remember(effectiveGlobalMm, vocab.id) { mutableStateOf<Boolean?>(null) }

    val showKana = localKana ?: effectiveGlobalKana
    val showMm = localMm ?: effectiveGlobalMm
    val hasDistinctKanji = vocab.kanji.isNotBlank() && vocab.kanji != vocab.kana

    Card(
        colors = CardDefaults.cardColors(containerColor = MaterialTheme.colorScheme.surface),
        border = BorderStroke(1.dp, MaterialTheme.colorScheme.outlineVariant)
    ) {
        Column(modifier = Modifier.padding(14.dp)) {
            Row(
                modifier = Modifier.fillMaxWidth(),
                horizontalArrangement = Arrangement.SpaceBetween,
                verticalAlignment = Alignment.Top
            ) {
                Column(modifier = Modifier.weight(1f)) {
                    Surface(
                        color = MaterialTheme.colorScheme.secondaryContainer,
                        shape = RoundedCornerShape(6.dp)
                    ) {
                        Text(
                            text = vocab.partOfSpeech,
                            style = MaterialTheme.typography.labelSmall,
                            color = MaterialTheme.colorScheme.onSecondaryContainer,
                            modifier = Modifier.padding(horizontal = 8.dp, vertical = 2.dp)
                        )
                    }
                    Spacer(modifier = Modifier.height(8.dp))
                    if (hasDistinctKanji) {
                        if (showKana) {
                            Text(
                                text = vocab.kana,
                                fontFamily = JapaneseFontFamily,
                                fontSize = 13.sp,
                                color = MaterialTheme.colorScheme.primary
                            )
                        }
                        Text(
                            text = vocab.kanji,
                            fontFamily = JapaneseFontFamily,
                            fontSize = 21.sp,
                            fontWeight = FontWeight.Bold
                        )
                    } else {
                        Text(
                            text = vocab.kana,
                            fontFamily = JapaneseFontFamily,
                            fontSize = 21.sp,
                            fontWeight = FontWeight.Bold
                        )
                    }
                }

                Row(verticalAlignment = Alignment.CenterVertically) {
                    IconButton(onClick = onSpeak) {
                        Icon(
                            imageVector = Icons.AutoMirrored.Outlined.VolumeUp,
                            contentDescription = "Listen to word",
                            tint = MaterialTheme.colorScheme.primary
                        )
                    }
                    if (hasDistinctKanji) {
                        IconButton(onClick = { localKana = !showKana }) {
                            Icon(
                                imageVector = if (showKana) Icons.Outlined.Visibility else Icons.Outlined.VisibilityOff,
                                contentDescription = "Toggle reading"
                            )
                        }
                    }
                    IconButton(onClick = { localMm = !showMm }) {
                        Icon(
                            imageVector = Icons.Outlined.Translate,
                            contentDescription = "Toggle Burmese meaning",
                            tint = if (showMm) MaterialTheme.colorScheme.secondary else MaterialTheme.colorScheme.onSurfaceVariant
                        )
                    }
                    IconButton(onClick = onBookmark) {
                        Icon(
                            imageVector = if (isBookmarked) Icons.Filled.Bookmark else Icons.Outlined.BookmarkBorder,
                            contentDescription = "Bookmark word",
                            tint = if (isBookmarked) MaterialTheme.colorScheme.secondary else MaterialTheme.colorScheme.onSurfaceVariant
                        )
                    }
                }
            }

            AnimatedVisibility(visible = showMm) {
                Column(modifier = Modifier.padding(top = 6.dp)) {
                    Text(
                        text = vocab.meaningMm,
                        fontFamily = MyanmarFontFamily,
                        style = MaterialTheme.typography.bodyLarge,
                        color = MaterialTheme.colorScheme.onSurface
                    )
                    if (vocab.noteMm.isNotBlank()) {
                        Spacer(modifier = Modifier.height(4.dp))
                        Text(
                            text = vocab.noteMm,
                            fontFamily = MyanmarFontFamily,
                            style = MaterialTheme.typography.bodyMedium,
                            color = MaterialTheme.colorScheme.primary
                        )
                    }
                }
            }

            if (!showMm) {
                Spacer(modifier = Modifier.height(6.dp))
                Surface(
                    color = MaterialTheme.colorScheme.surfaceVariant.copy(alpha = 0.5f),
                    shape = RoundedCornerShape(8.dp),
                    modifier = Modifier
                        .fillMaxWidth()
                        .clickable { localMm = true }
                ) {
                    Text(
                        text = "အဓိပ္ပာယ် ဖွင့်ကြည့်ရန် နှိပ်ပါ",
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
