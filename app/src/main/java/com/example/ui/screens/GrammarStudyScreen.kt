package com.example.ui.screens

import androidx.activity.compose.BackHandler
import androidx.compose.animation.AnimatedVisibility
import androidx.compose.foundation.BorderStroke
import androidx.compose.foundation.background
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
import androidx.compose.material.icons.filled.Bookmark
import androidx.compose.material.icons.outlined.BookmarkBorder
import androidx.compose.material.icons.outlined.Lightbulb
import androidx.compose.material.icons.outlined.Translate
import androidx.compose.material.icons.outlined.Visibility
import androidx.compose.material.icons.outlined.VisibilityOff
import androidx.compose.material3.Card
import androidx.compose.material3.CardDefaults
import androidx.compose.material3.ExperimentalMaterial3Api
import androidx.compose.material3.FilterChip
import androidx.compose.material3.HorizontalDivider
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
import androidx.compose.runtime.remember
import androidx.compose.runtime.setValue
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.draw.clip
import androidx.compose.ui.platform.testTag
import androidx.compose.ui.text.font.FontWeight
import androidx.compose.ui.unit.dp
import com.example.data.local.BookmarkEntity
import com.example.data.local.StudyPreferences
import com.example.model.ChapterData
import com.example.ui.components.FuriganaText
import com.example.ui.components.StudySentenceBlock
import com.example.ui.theme.MyanmarFontFamily
import com.example.util.FuriganaParser

@OptIn(ExperimentalMaterial3Api::class)
@Composable
fun GrammarStudyScreen(
    chapters: List<ChapterData>,
    preferences: StudyPreferences,
    bookmarks: List<BookmarkEntity>,
    onBack: () -> Unit,
    onToggleGlobalFurigana: () -> Unit,
    onToggleGlobalMyanmar: () -> Unit,
    onSpeakSentence: (String, String) -> Unit,
    onToggleBookmark: (chapterNumber: Int, id: String, titleJp: String, sub: String, mm: String) -> Unit,
    modifier: Modifier = Modifier
) {
    BackHandler { onBack() }

    val sortedChapters = remember(chapters) { chapters.sortedBy { it.chapterNumber } }
    var selectedChapterNumber by remember { mutableIntStateOf(sortedChapters.firstOrNull()?.chapterNumber ?: 1) }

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
                            text = "文法 • သဒ္ဒါ လေ့လာရန်",
                            style = MaterialTheme.typography.titleMedium,
                            fontWeight = FontWeight.Bold
                        )
                        Text(
                            text = "အခန်း ၁ – ၅၀ သဒ္ဒါပုံစံ၊ ရှင်းလင်းချက်နှင့် ဥပမာများ",
                            fontFamily = MyanmarFontFamily,
                            style = MaterialTheme.typography.bodySmall,
                            color = MaterialTheme.colorScheme.onSurfaceVariant
                        )
                    }
                },
                navigationIcon = {
                    IconButton(
                        onClick = onBack,
                        modifier = Modifier.testTag("grammar_study_back_button")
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
                        Row(horizontalArrangement = Arrangement.spacedBy(8.dp)) {
                            FilterChip(
                                selected = preferences.showFurigana,
                                onClick = onToggleGlobalFurigana,
                                leadingIcon = {
                                    Icon(
                                        imageVector = if (preferences.showFurigana) Icons.Outlined.Visibility else Icons.Outlined.VisibilityOff,
                                        contentDescription = null,
                                        modifier = Modifier.size(18.dp)
                                    )
                                },
                                label = { Text("Furigana", fontFamily = MyanmarFontFamily) },
                                modifier = Modifier.testTag("grammar_study_toggle_furigana")
                            )
                            FilterChip(
                                selected = preferences.showMyanmar,
                                onClick = onToggleGlobalMyanmar,
                                leadingIcon = {
                                    Icon(
                                        imageVector = Icons.Outlined.Translate,
                                        contentDescription = null,
                                        modifier = Modifier.size(18.dp)
                                    )
                                },
                                label = { Text("မြန်မာ ရှင်းလင်းချက်", fontFamily = MyanmarFontFamily) },
                                modifier = Modifier.testTag("grammar_study_toggle_myanmar")
                            )
                        }

                        Spacer(modifier = Modifier.height(6.dp))

                        LazyRow(horizontalArrangement = Arrangement.spacedBy(6.dp)) {
                            items(sortedChapters, key = { it.chapterNumber }) { ch ->
                                FilterChip(
                                    selected = ch.chapterNumber == selectedChapterNumber,
                                    onClick = { selectedChapterNumber = ch.chapterNumber },
                                    label = { Text("Ch ${ch.chapterNumber}") },
                                    modifier = Modifier.testTag("grammar_ch_chip_${ch.chapterNumber}")
                                )
                            }
                        }
                    }
                }

                if (currentChapter != null) {
                    LazyColumn(
                        contentPadding = PaddingValues(16.dp),
                        verticalArrangement = Arrangement.spacedBy(12.dp),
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
                                    verticalAlignment = Alignment.CenterVertically
                                ) {
                                    IconButton(
                                        onClick = { if (selectedChapterNumber > 1) selectedChapterNumber -= 1 },
                                        enabled = selectedChapterNumber > 1
                                    ) {
                                        Icon(Icons.AutoMirrored.Filled.KeyboardArrowLeft, contentDescription = "Previous chapter")
                                    }
                                    Column(
                                        modifier = Modifier.weight(1f),
                                        horizontalAlignment = Alignment.CenterHorizontally
                                    ) {
                                        Text(
                                            text = "第${currentChapter.chapterNumber}課 • ${currentChapter.jlptLevel.label}",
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

                        if (currentChapter.studyTipMm.isNotBlank()) {
                            item {
                                Surface(
                                    color = MaterialTheme.colorScheme.tertiaryContainer.copy(alpha = 0.45f),
                                    shape = RoundedCornerShape(14.dp),
                                    border = BorderStroke(1.dp, MaterialTheme.colorScheme.outlineVariant),
                                    modifier = Modifier.fillMaxWidth()
                                ) {
                                    Row(modifier = Modifier.padding(14.dp)) {
                                        Icon(
                                            imageVector = Icons.Outlined.Lightbulb,
                                            contentDescription = null,
                                            tint = MaterialTheme.colorScheme.tertiary
                                        )
                                        Spacer(modifier = Modifier.width(10.dp))
                                        Column {
                                            Text(
                                                text = "လေ့လာနည်း အကြံပြုချက် (Study Tip)",
                                                fontFamily = MyanmarFontFamily,
                                                style = MaterialTheme.typography.labelLarge,
                                                color = MaterialTheme.colorScheme.tertiary
                                            )
                                            Spacer(modifier = Modifier.height(4.dp))
                                            Text(
                                                text = currentChapter.studyTipMm,
                                                fontFamily = MyanmarFontFamily,
                                                style = MaterialTheme.typography.bodyMedium
                                            )
                                        }
                                    }
                                }
                            }
                        }

                        items(currentChapter.grammarPoints, key = { "${currentChapter.chapterNumber}_${it.id}" }) { gp ->
                            val bmId = "grammar_${currentChapter.chapterNumber}_${gp.id}"
                            val isBookmarked = bmId in bookmarkedIds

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
                                                color = MaterialTheme.colorScheme.primaryContainer,
                                                shape = RoundedCornerShape(8.dp)
                                            ) {
                                                Box(modifier = Modifier.padding(horizontal = 10.dp, vertical = 4.dp)) {
                                                    FuriganaText(
                                                        jpRuby = gp.patternJp,
                                                        showFurigana = preferences.showFurigana,
                                                        textColor = MaterialTheme.colorScheme.onPrimaryContainer,
                                                        fontWeight = FontWeight.Bold
                                                    )
                                                }
                                            }
                                            Spacer(modifier = Modifier.height(6.dp))
                                            Text(
                                                text = gp.titleMm,
                                                fontFamily = MyanmarFontFamily,
                                                style = MaterialTheme.typography.titleMedium,
                                                fontWeight = FontWeight.SemiBold
                                            )
                                        }

                                        IconButton(
                                            onClick = {
                                                onToggleBookmark(
                                                    currentChapter.chapterNumber,
                                                    bmId,
                                                    FuriganaParser.stripFurigana(gp.patternJp),
                                                    gp.titleMm,
                                                    gp.explanationMm
                                                )
                                            }
                                        ) {
                                            Icon(
                                                imageVector = if (isBookmarked) Icons.Filled.Bookmark else Icons.Outlined.BookmarkBorder,
                                                contentDescription = "Bookmark grammar point",
                                                tint = if (isBookmarked) MaterialTheme.colorScheme.secondary else MaterialTheme.colorScheme.onSurfaceVariant
                                            )
                                        }
                                    }

                                    AnimatedVisibility(visible = preferences.showMyanmar) {
                                        Column {
                                            Spacer(modifier = Modifier.height(6.dp))
                                            Text(
                                                text = gp.explanationMm,
                                                fontFamily = MyanmarFontFamily,
                                                style = MaterialTheme.typography.bodyMedium
                                            )
                                            if (gp.tipMm.isNotBlank()) {
                                                Spacer(modifier = Modifier.height(8.dp))
                                                Row(
                                                    modifier = Modifier
                                                        .fillMaxWidth()
                                                        .clip(RoundedCornerShape(10.dp))
                                                        .background(MaterialTheme.colorScheme.tertiaryContainer.copy(alpha = 0.45f))
                                                        .padding(10.dp),
                                                    verticalAlignment = Alignment.Top
                                                ) {
                                                    Icon(
                                                        imageVector = Icons.Outlined.Lightbulb,
                                                        contentDescription = null,
                                                        tint = MaterialTheme.colorScheme.tertiary,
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
                                    }

                                    if (gp.examples.isNotEmpty()) {
                                        Spacer(modifier = Modifier.height(10.dp))
                                        HorizontalDivider()
                                        gp.examples.forEachIndexed { idx, ex ->
                                            Spacer(modifier = Modifier.height(10.dp))
                                            StudySentenceBlock(
                                                jpRuby = ex.jpRuby,
                                                meaningMm = ex.mm,
                                                noteMm = ex.noteMm,
                                                globalShowFurigana = preferences.showFurigana,
                                                globalShowMyanmar = preferences.showMyanmar,
                                                badgeText = "ဥပမာ ${idx + 1}",
                                                onSpeak = {
                                                    onSpeakSentence(
                                                        "gs_${currentChapter.chapterNumber}_${gp.id}_$idx",
                                                        FuriganaParser.stripFurigana(ex.jpRuby)
                                                    )
                                                },
                                                testTagPrefix = "grammar_study_ex_${gp.id}_$idx"
                                            )
                                        }
                                    }
                                }
                            }
                        }

                        if (currentChapter.bunkei.isNotEmpty()) {
                            item {
                                Text(
                                    text = "文型 • အဓိက ဝါကျပုံစံများ",
                                    fontFamily = MyanmarFontFamily,
                                    style = MaterialTheme.typography.titleMedium,
                                    fontWeight = FontWeight.Bold
                                )
                            }
                            items(currentChapter.bunkei, key = { "b_${currentChapter.chapterNumber}_${it.id}" }) { b ->
                                Card(
                                    colors = CardDefaults.cardColors(containerColor = MaterialTheme.colorScheme.surface),
                                    border = BorderStroke(1.dp, MaterialTheme.colorScheme.outlineVariant)
                                ) {
                                    StudySentenceBlock(
                                        jpRuby = b.jpRuby,
                                        meaningMm = b.mm,
                                        noteMm = b.noteMm,
                                        globalShowFurigana = preferences.showFurigana,
                                        globalShowMyanmar = preferences.showMyanmar,
                                        onSpeak = {
                                            onSpeakSentence(
                                                "gs_bunkei_${currentChapter.chapterNumber}_${b.id}",
                                                FuriganaParser.stripFurigana(b.jpRuby)
                                            )
                                        },
                                        modifier = Modifier.padding(14.dp)
                                    )
                                }
                            }
                        }
                    }
                }
            }
        }
    }
}
