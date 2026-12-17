package com.example.ui.screens

import androidx.activity.compose.BackHandler
import androidx.compose.foundation.BorderStroke
import androidx.compose.foundation.Canvas
import androidx.compose.foundation.layout.Arrangement
import androidx.compose.foundation.layout.Box
import androidx.compose.foundation.layout.BoxWithConstraints
import androidx.compose.foundation.layout.Column
import androidx.compose.foundation.layout.ExperimentalLayoutApi
import androidx.compose.foundation.layout.FlowRow
import androidx.compose.foundation.layout.IntrinsicSize
import androidx.compose.foundation.layout.PaddingValues
import androidx.compose.foundation.layout.Row
import androidx.compose.foundation.layout.Spacer
import androidx.compose.foundation.layout.fillMaxHeight
import androidx.compose.foundation.layout.fillMaxSize
import androidx.compose.foundation.layout.fillMaxWidth
import androidx.compose.foundation.layout.height
import androidx.compose.foundation.layout.heightIn
import androidx.compose.foundation.layout.padding
import androidx.compose.foundation.layout.size
import androidx.compose.foundation.layout.width
import androidx.compose.foundation.layout.widthIn
import androidx.compose.foundation.lazy.LazyColumn
import androidx.compose.foundation.lazy.LazyRow
import androidx.compose.foundation.lazy.itemsIndexed
import androidx.compose.foundation.shape.CircleShape
import androidx.compose.foundation.shape.RoundedCornerShape
import androidx.compose.material.icons.Icons
import androidx.compose.material.icons.automirrored.filled.ArrowBack
import androidx.compose.material.icons.automirrored.filled.KeyboardArrowLeft
import androidx.compose.material.icons.automirrored.filled.KeyboardArrowRight
import androidx.compose.material.icons.automirrored.outlined.VolumeUp
import androidx.compose.material.icons.outlined.Add
import androidx.compose.material.icons.outlined.Clear
import androidx.compose.material.icons.outlined.CompareArrows
import androidx.compose.material.icons.outlined.Lightbulb
import androidx.compose.material.icons.outlined.Search
import androidx.compose.material3.Card
import androidx.compose.material3.CardDefaults
import androidx.compose.material3.ExperimentalMaterial3Api
import androidx.compose.material3.FilterChip
import androidx.compose.material3.HorizontalDivider
import androidx.compose.material3.Icon
import androidx.compose.material3.IconButton
import androidx.compose.material3.MaterialTheme
import androidx.compose.material3.OutlinedButton
import androidx.compose.material3.OutlinedTextField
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
import androidx.compose.ui.geometry.CornerRadius
import androidx.compose.ui.geometry.Offset
import androidx.compose.ui.geometry.Size
import androidx.compose.ui.graphics.Color
import androidx.compose.ui.graphics.Path
import androidx.compose.ui.graphics.PathEffect
import androidx.compose.ui.graphics.StrokeCap
import androidx.compose.ui.graphics.drawscope.DrawScope
import androidx.compose.ui.graphics.drawscope.Stroke
import androidx.compose.ui.platform.testTag
import androidx.compose.ui.text.font.FontWeight
import androidx.compose.ui.text.style.TextAlign
import androidx.compose.ui.unit.dp
import androidx.compose.ui.unit.sp
import com.example.data.curriculum.KanjiFlashcard
import com.example.data.curriculum.KanjiFlashcardsRepository
import com.example.data.curriculum.KanjiVisualMotif
import com.example.model.JlptLevel
import com.example.ui.theme.JapaneseFontFamily
import com.example.ui.theme.MyanmarFontFamily
import kotlin.math.cos
import kotlin.math.sin

private enum class ChapterRangeFilter(val labelMm: String, val range: IntRange?) {
    ALL("အခန်းအားလုံး", null),
    CH_1_12("Ch 1–12", 1..12),
    CH_13_25("Ch 13–25", 13..25),
    CH_26_38("Ch 26–38", 26..38),
    CH_39_50("Ch 39–50", 39..50)
}

@OptIn(ExperimentalMaterial3Api::class, ExperimentalLayoutApi::class)
@Composable
fun KanjiStudyScreen(
    onBack: () -> Unit,
    onSpeakJapanese: (String, String) -> Unit,
    onOpenChapter: (Int) -> Unit,
    modifier: Modifier = Modifier
) {
    BackHandler { onBack() }

    val allCards = remember { KanjiFlashcardsRepository.cards }
    val n5Count = remember(allCards) { allCards.count { it.jlptLevel == JlptLevel.N5 } }
    val n4Count = remember(allCards) { allCards.count { it.jlptLevel == JlptLevel.N4 } }

    var searchQuery by remember { mutableStateOf("") }
    var selectedLevelFilter by remember { mutableStateOf<JlptLevel?>(null) }
    var selectedRangeFilter by remember { mutableStateOf(ChapterRangeFilter.ALL) }

    val filteredCards = remember(allCards, searchQuery, selectedLevelFilter, selectedRangeFilter) {
        val q = searchQuery.trim().lowercase()
        allCards.filter { card ->
            val levelOk = selectedLevelFilter == null || card.jlptLevel == selectedLevelFilter
            val rangeOk = selectedRangeFilter.range == null ||
                card.relatedChapters.any { it in selectedRangeFilter.range!! }
            val queryOk = q.isEmpty() ||
                card.kanji.contains(q) ||
                card.onyomi.lowercase().contains(q) ||
                card.kunyomi.lowercase().contains(q) ||
                card.meaningMm.lowercase().contains(q) ||
                card.compounds.any {
                    it.word.contains(q) || it.reading.contains(q) || it.meaningMm.lowercase().contains(q)
                }
            levelOk && rangeOk && queryOk
        }
    }

    var selectedIndex by remember(searchQuery, selectedLevelFilter, selectedRangeFilter) { mutableIntStateOf(0) }
    val safeIndex = selectedIndex.coerceIn(0, (filteredCards.size - 1).coerceAtLeast(0))
    val activeCard = filteredCards.getOrNull(safeIndex)

    Scaffold(
        topBar = {
            TopAppBar(
                title = {
                    Column {
                        Text(
                            text = "漢字 • Kanji Flashcards (${allCards.size})",
                            style = MaterialTheme.typography.titleMedium,
                            fontWeight = FontWeight.Bold
                        )
                        Text(
                            text = "JLPT N5–N4 အပြည့်အစုံ • ပုံရိပ်၊ တွဲဖက်စကားလုံးနှင့် မှတ်ဉာဏ်နည်း",
                            fontFamily = MyanmarFontFamily,
                            style = MaterialTheme.typography.bodySmall,
                            color = MaterialTheme.colorScheme.onSurfaceVariant
                        )
                    }
                },
                navigationIcon = {
                    IconButton(
                        onClick = onBack,
                        modifier = Modifier.testTag("kanji_study_back_button")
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
            LazyColumn(
                modifier = Modifier
                    .fillMaxSize()
                    .widthIn(max = 820.dp),
                contentPadding = PaddingValues(16.dp),
                verticalArrangement = Arrangement.spacedBy(12.dp)
            ) {
                item {
                    OutlinedTextField(
                        value = searchQuery,
                        onValueChange = { searchQuery = it },
                        singleLine = true,
                        leadingIcon = {
                            Icon(Icons.Outlined.Search, contentDescription = null)
                        },
                        trailingIcon = {
                            if (searchQuery.isNotEmpty()) {
                                IconButton(onClick = { searchQuery = "" }) {
                                    Icon(Icons.Outlined.Clear, contentDescription = "Clear search")
                                }
                            }
                        },
                        placeholder = {
                            Text(
                                text = "Kanji / အသံထွက် / မြန်မာအနက်ဖြင့် ရှာရန် (ဥပမာ: 山, やま, တောင်)",
                                fontFamily = MyanmarFontFamily
                            )
                        },
                        shape = RoundedCornerShape(14.dp),
                        modifier = Modifier
                            .fillMaxWidth()
                            .testTag("kanji_search_input")
                    )
                }

                item {
                    Column(verticalArrangement = Arrangement.spacedBy(6.dp)) {
                        Row(
                            modifier = Modifier.fillMaxWidth(),
                            horizontalArrangement = Arrangement.SpaceBetween,
                            verticalAlignment = Alignment.CenterVertically
                        ) {
                            Row(horizontalArrangement = Arrangement.spacedBy(8.dp)) {
                                FilterChip(
                                    selected = selectedLevelFilter == null,
                                    onClick = { selectedLevelFilter = null },
                                    label = { Text("All (${allCards.size})") },
                                    modifier = Modifier.testTag("kanji_filter_all")
                                )
                                FilterChip(
                                    selected = selectedLevelFilter == JlptLevel.N5,
                                    onClick = { selectedLevelFilter = JlptLevel.N5 },
                                    label = { Text("N5 ($n5Count)") },
                                    modifier = Modifier.testTag("kanji_filter_n5")
                                )
                                FilterChip(
                                    selected = selectedLevelFilter == JlptLevel.N4,
                                    onClick = { selectedLevelFilter = JlptLevel.N4 },
                                    label = { Text("N4 ($n4Count)") },
                                    modifier = Modifier.testTag("kanji_filter_n4")
                                )
                            }
                            if (filteredCards.isNotEmpty()) {
                                Text(
                                    text = "${safeIndex + 1} / ${filteredCards.size}",
                                    style = MaterialTheme.typography.labelLarge,
                                    color = MaterialTheme.colorScheme.primary
                                )
                            }
                        }

                        LazyRow(horizontalArrangement = Arrangement.spacedBy(6.dp)) {
                            items(ChapterRangeFilter.entries.size) { i ->
                                val rf = ChapterRangeFilter.entries[i]
                                FilterChip(
                                    selected = selectedRangeFilter == rf,
                                    onClick = { selectedRangeFilter = rf },
                                    label = { Text(rf.labelMm, fontFamily = MyanmarFontFamily) }
                                )
                            }
                        }
                    }
                }

                if (filteredCards.isEmpty()) {
                    item {
                        Card(
                            colors = CardDefaults.cardColors(containerColor = MaterialTheme.colorScheme.surface),
                            border = BorderStroke(1.dp, MaterialTheme.colorScheme.outlineVariant),
                            modifier = Modifier.fillMaxWidth()
                        ) {
                            Column(
                                modifier = Modifier
                                    .fillMaxWidth()
                                    .padding(24.dp),
                                horizontalAlignment = Alignment.CenterHorizontally
                            ) {
                                Text(
                                    text = "ရှာဖွေထားသော Kanji မတွေ့ပါ",
                                    fontFamily = MyanmarFontFamily,
                                    style = MaterialTheme.typography.titleMedium,
                                    fontWeight = FontWeight.Bold
                                )
                                Spacer(modifier = Modifier.height(6.dp))
                                Text(
                                    text = "တခြားစာလုံး သို့မဟုတ် အခန်း Filter ကို ပြောင်း၍ ရှာဖွေကြည့်ပါ။",
                                    fontFamily = MyanmarFontFamily,
                                    style = MaterialTheme.typography.bodyMedium,
                                    color = MaterialTheme.colorScheme.onSurfaceVariant,
                                    textAlign = TextAlign.Center
                                )
                            }
                        }
                    }
                } else {
                    item {
                        LazyRow(horizontalArrangement = Arrangement.spacedBy(8.dp)) {
                            itemsIndexed(filteredCards, key = { _, item -> item.id }) { index, item ->
                                FilterChip(
                                    selected = index == safeIndex,
                                    onClick = { selectedIndex = index },
                                    label = {
                                        Text(
                                            text = item.kanji,
                                            fontFamily = JapaneseFontFamily,
                                            fontWeight = FontWeight.Bold
                                        )
                                    },
                                    modifier = Modifier.testTag("kanji_selector_${item.id}")
                                )
                            }
                        }
                    }
                }

                if (activeCard != null) {
                    item {
                        // Side-by-side layout: Active Kanji Flashcard + Empty Reserved Placeholder Card Slot
                        BoxWithConstraints(modifier = Modifier.fillMaxWidth()) {
                            val isWide = maxWidth >= 540.dp
                            Row(
                                modifier = Modifier
                                    .fillMaxWidth()
                                    .height(IntrinsicSize.Min),
                                horizontalArrangement = Arrangement.spacedBy(12.dp)
                            ) {
                                KanjiFlashcardView(
                                    card = activeCard,
                                    onSpeak = {
                                        val speech = activeCard.compounds.firstOrNull()?.reading ?: activeCard.kunyomi
                                        onSpeakJapanese("kanji_${activeCard.id}", speech)
                                    },
                                    modifier = Modifier
                                        .weight(if (isWide) 1.15f else 1.75f)
                                        .fillMaxHeight()
                                )

                                ReservedFutureSlotCard(
                                    modifier = Modifier
                                        .weight(if (isWide) 0.85f else 0.75f)
                                        .fillMaxHeight()
                                        .heightIn(min = 240.dp)
                                        .testTag("kanji_reserved_placeholder_slot")
                                )
                            }
                        }
                    }

                    item {
                        Row(
                            modifier = Modifier.fillMaxWidth(),
                            horizontalArrangement = Arrangement.spacedBy(10.dp)
                        ) {
                            OutlinedButton(
                                onClick = {
                                    selectedIndex = if (safeIndex > 0) safeIndex - 1 else filteredCards.lastIndex
                                },
                                modifier = Modifier
                                    .weight(1f)
                                    .testTag("kanji_prev_btn")
                            ) {
                                Icon(Icons.AutoMirrored.Filled.KeyboardArrowLeft, contentDescription = null)
                                Spacer(modifier = Modifier.width(4.dp))
                                Text("ရှေ့တစ်လုံး", fontFamily = MyanmarFontFamily)
                            }
                            OutlinedButton(
                                onClick = {
                                    selectedIndex = if (safeIndex < filteredCards.lastIndex) safeIndex + 1 else 0
                                },
                                modifier = Modifier
                                    .weight(1f)
                                    .testTag("kanji_next_btn")
                            ) {
                                Text("နောက်တစ်လုံး", fontFamily = MyanmarFontFamily)
                                Spacer(modifier = Modifier.width(4.dp))
                                Icon(Icons.AutoMirrored.Filled.KeyboardArrowRight, contentDescription = null)
                            }
                        }
                    }

                    item {
                        Card(
                            colors = CardDefaults.cardColors(containerColor = MaterialTheme.colorScheme.surface),
                            border = BorderStroke(1.dp, MaterialTheme.colorScheme.outlineVariant)
                        ) {
                            Column(modifier = Modifier.padding(16.dp)) {
                                Text(
                                    text = "熟語 • ဆက်စပ်တွဲဖက် စကားလုံးများ",
                                    fontFamily = MyanmarFontFamily,
                                    style = MaterialTheme.typography.titleMedium,
                                    fontWeight = FontWeight.Bold
                                )
                                Spacer(modifier = Modifier.height(10.dp))
                                activeCard.compounds.forEachIndexed { idx, compound ->
                                    if (idx > 0) {
                                        HorizontalDivider(modifier = Modifier.padding(vertical = 8.dp))
                                    }
                                    Row(
                                        modifier = Modifier.fillMaxWidth(),
                                        verticalAlignment = Alignment.CenterVertically,
                                        horizontalArrangement = Arrangement.SpaceBetween
                                    ) {
                                        Column(modifier = Modifier.weight(1f)) {
                                            Row(
                                                verticalAlignment = Alignment.CenterVertically,
                                                horizontalArrangement = Arrangement.spacedBy(8.dp)
                                            ) {
                                                Text(
                                                    text = compound.word,
                                                    fontFamily = JapaneseFontFamily,
                                                    style = MaterialTheme.typography.titleMedium,
                                                    fontWeight = FontWeight.Bold
                                                )
                                                Text(
                                                    text = "【${compound.reading}】",
                                                    fontFamily = JapaneseFontFamily,
                                                    style = MaterialTheme.typography.bodyMedium,
                                                    color = MaterialTheme.colorScheme.primary
                                                )
                                            }
                                            Text(
                                                text = compound.meaningMm,
                                                fontFamily = MyanmarFontFamily,
                                                style = MaterialTheme.typography.bodyMedium,
                                                color = MaterialTheme.colorScheme.onSurfaceVariant
                                            )
                                        }
                                        IconButton(
                                            onClick = {
                                                onSpeakJapanese(
                                                    "kanji_cmp_${activeCard.id}_$idx",
                                                    compound.reading
                                                )
                                            }
                                        ) {
                                            Icon(
                                                imageVector = Icons.AutoMirrored.Outlined.VolumeUp,
                                                contentDescription = "Listen to compound word",
                                                tint = MaterialTheme.colorScheme.primary
                                            )
                                        }
                                    }
                                }
                            }
                        }
                    }

                    item {
                        Card(
                            colors = CardDefaults.cardColors(containerColor = MaterialTheme.colorScheme.surface),
                            border = BorderStroke(1.dp, MaterialTheme.colorScheme.outlineVariant)
                        ) {
                            Column(modifier = Modifier.padding(16.dp)) {
                                Row(verticalAlignment = Alignment.CenterVertically) {
                                    Icon(
                                        imageVector = Icons.Outlined.CompareArrows,
                                        contentDescription = null,
                                        tint = MaterialTheme.colorScheme.secondary
                                    )
                                    Spacer(modifier = Modifier.width(8.dp))
                                    Text(
                                        text = "対義語 • ဆန့်ကျင်ဘက် / တွဲဖက်စကားလုံး",
                                        fontFamily = MyanmarFontFamily,
                                        style = MaterialTheme.typography.titleMedium,
                                        fontWeight = FontWeight.Bold
                                    )
                                }
                                Spacer(modifier = Modifier.height(8.dp))
                                FlowRow(
                                    horizontalArrangement = Arrangement.spacedBy(8.dp),
                                    verticalArrangement = Arrangement.spacedBy(8.dp)
                                ) {
                                    activeCard.antonyms.forEach { antonym ->
                                        Surface(
                                            color = MaterialTheme.colorScheme.secondaryContainer.copy(alpha = 0.6f),
                                            shape = RoundedCornerShape(10.dp)
                                        ) {
                                            Text(
                                                text = antonym,
                                                fontFamily = MyanmarFontFamily,
                                                style = MaterialTheme.typography.bodyMedium,
                                                color = MaterialTheme.colorScheme.onSecondaryContainer,
                                                modifier = Modifier.padding(horizontal = 10.dp, vertical = 6.dp)
                                            )
                                        }
                                    }
                                }

                                Spacer(modifier = Modifier.height(14.dp))

                                Surface(
                                    color = MaterialTheme.colorScheme.tertiaryContainer.copy(alpha = 0.48f),
                                    shape = RoundedCornerShape(12.dp),
                                    modifier = Modifier.fillMaxWidth()
                                ) {
                                    Row(modifier = Modifier.padding(12.dp)) {
                                        Icon(
                                            imageVector = Icons.Outlined.Lightbulb,
                                            contentDescription = null,
                                            tint = MaterialTheme.colorScheme.tertiary
                                        )
                                        Spacer(modifier = Modifier.width(8.dp))
                                        Column {
                                            Text(
                                                text = "ကိုယ်တိုင်လေ့လာ မှတ်ဉာဏ်နည်းလမ်း",
                                                fontFamily = MyanmarFontFamily,
                                                style = MaterialTheme.typography.labelLarge,
                                                color = MaterialTheme.colorScheme.tertiary
                                            )
                                            Spacer(modifier = Modifier.height(4.dp))
                                            Text(
                                                text = activeCard.memoryTipMm,
                                                fontFamily = MyanmarFontFamily,
                                                style = MaterialTheme.typography.bodyMedium
                                            )
                                        }
                                    }
                                }

                                if (activeCard.relatedChapters.isNotEmpty()) {
                                    Spacer(modifier = Modifier.height(12.dp))
                                    FlowRow(
                                        horizontalArrangement = Arrangement.spacedBy(8.dp),
                                        verticalArrangement = Arrangement.spacedBy(6.dp)
                                    ) {
                                        activeCard.relatedChapters.forEach { chNum ->
                                            FilterChip(
                                                selected = false,
                                                onClick = { onOpenChapter(chNum) },
                                                label = { Text("Ch $chNum ဖွင့်မည်", fontFamily = MyanmarFontFamily) }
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
    }
}

@Composable
private fun KanjiFlashcardView(
    card: KanjiFlashcard,
    onSpeak: () -> Unit,
    modifier: Modifier = Modifier
) {
    val primary = MaterialTheme.colorScheme.primary
    val secondary = MaterialTheme.colorScheme.secondary
    val tertiary = MaterialTheme.colorScheme.tertiary

    Card(
        modifier = modifier.testTag("kanji_flashcard_${card.id}"),
        shape = MaterialTheme.shapes.large,
        colors = CardDefaults.cardColors(containerColor = MaterialTheme.colorScheme.surface),
        border = BorderStroke(1.dp, MaterialTheme.colorScheme.outlineVariant)
    ) {
        Box(modifier = Modifier.fillMaxSize()) {
            // Faint background motif illustration matching the Kanji meaning
            Canvas(
                modifier = Modifier
                    .matchParentSize()
                    .padding(16.dp)
            ) {
                drawKanjiBackgroundMotif(
                    motif = card.motif,
                    primary = primary.copy(alpha = 0.13f),
                    secondary = secondary.copy(alpha = 0.11f),
                    tertiary = tertiary.copy(alpha = 0.12f)
                )
            }

            Column(
                modifier = Modifier
                    .fillMaxWidth()
                    .padding(16.dp),
                horizontalAlignment = Alignment.CenterHorizontally
            ) {
                Row(
                    modifier = Modifier.fillMaxWidth(),
                    horizontalArrangement = Arrangement.SpaceBetween,
                    verticalAlignment = Alignment.CenterVertically
                ) {
                    Surface(
                        color = MaterialTheme.colorScheme.primaryContainer,
                        shape = RoundedCornerShape(8.dp)
                    ) {
                        Text(
                            text = card.jlptLevel.label,
                            style = MaterialTheme.typography.labelSmall,
                            color = MaterialTheme.colorScheme.onPrimaryContainer,
                            modifier = Modifier.padding(horizontal = 8.dp, vertical = 3.dp)
                        )
                    }
                    IconButton(onClick = onSpeak) {
                        Icon(
                            imageVector = Icons.AutoMirrored.Outlined.VolumeUp,
                            contentDescription = "Listen to Kanji reading",
                            tint = MaterialTheme.colorScheme.primary
                        )
                    }
                }

                Text(
                    text = card.kanji,
                    fontFamily = JapaneseFontFamily,
                    fontSize = 68.sp,
                    fontWeight = FontWeight.Bold,
                    color = MaterialTheme.colorScheme.onSurface
                )

                Text(
                    text = card.meaningMm,
                    fontFamily = MyanmarFontFamily,
                    style = MaterialTheme.typography.titleMedium,
                    fontWeight = FontWeight.Bold,
                    textAlign = TextAlign.Center,
                    color = MaterialTheme.colorScheme.primary
                )

                Spacer(modifier = Modifier.height(10.dp))

                Surface(
                    color = MaterialTheme.colorScheme.surfaceVariant.copy(alpha = 0.65f),
                    shape = RoundedCornerShape(10.dp),
                    modifier = Modifier.fillMaxWidth()
                ) {
                    Column(modifier = Modifier.padding(10.dp)) {
                        Text(
                            text = "音読み (On): ${card.onyomi}",
                            fontFamily = JapaneseFontFamily,
                            style = MaterialTheme.typography.bodySmall,
                            color = MaterialTheme.colorScheme.onSurface
                        )
                        Spacer(modifier = Modifier.height(2.dp))
                        Text(
                            text = "訓読み (Kun): ${card.kunyomi}",
                            fontFamily = JapaneseFontFamily,
                            style = MaterialTheme.typography.bodySmall,
                            color = MaterialTheme.colorScheme.onSurfaceVariant
                        )
                    }
                }
            }
        }
    }
}

@Composable
private fun ReservedFutureSlotCard(
    modifier: Modifier = Modifier
) {
    val outlineColor = MaterialTheme.colorScheme.outline.copy(alpha = 0.55f)
    Surface(
        modifier = modifier,
        shape = MaterialTheme.shapes.large,
        color = MaterialTheme.colorScheme.surfaceVariant.copy(alpha = 0.25f)
    ) {
        Box(
            modifier = Modifier.fillMaxSize(),
            contentAlignment = Alignment.Center
        ) {
            Canvas(modifier = Modifier.matchParentSize().padding(2.dp)) {
                drawRoundRect(
                    color = outlineColor,
                    topLeft = Offset.Zero,
                    size = size,
                    cornerRadius = CornerRadius(22.dp.toPx(), 22.dp.toPx()),
                    style = Stroke(
                        width = 1.5.dp.toPx(),
                        pathEffect = PathEffect.dashPathEffect(floatArrayOf(12f, 10f), 0f)
                    )
                )
            }
            Column(
                modifier = Modifier.padding(12.dp),
                horizontalAlignment = Alignment.CenterHorizontally,
                verticalArrangement = Arrangement.Center
            ) {
                Surface(
                    shape = CircleShape,
                    color = MaterialTheme.colorScheme.surfaceVariant.copy(alpha = 0.7f),
                    modifier = Modifier.size(36.dp)
                ) {
                    Box(contentAlignment = Alignment.Center) {
                        Icon(
                            imageVector = Icons.Outlined.Add,
                            contentDescription = "Reserved future expansion slot",
                            tint = MaterialTheme.colorScheme.onSurfaceVariant,
                            modifier = Modifier.size(18.dp)
                        )
                    }
                }
                Spacer(modifier = Modifier.height(8.dp))
                Text(
                    text = "Reserved Slot",
                    style = MaterialTheme.typography.labelMedium,
                    color = MaterialTheme.colorScheme.onSurfaceVariant,
                    textAlign = TextAlign.Center
                )
                Text(
                    text = "နောက်ထပ် Update",
                    fontFamily = MyanmarFontFamily,
                    style = MaterialTheme.typography.bodySmall,
                    color = MaterialTheme.colorScheme.onSurfaceVariant.copy(alpha = 0.8f),
                    textAlign = TextAlign.Center
                )
            }
        }
    }
}

private fun DrawScope.drawKanjiBackgroundMotif(
    motif: KanjiVisualMotif,
    primary: Color,
    secondary: Color,
    tertiary: Color
) {
    val cx = size.width * 0.5f
    val cy = size.height * 0.45f
    val r = size.minDimension * 0.34f

    when (motif) {
        KanjiVisualMotif.SUN -> {
            drawCircle(secondary, r * 0.72f, Offset(cx, cy))
            drawCircle(secondary, r * 0.95f, Offset(cx, cy), style = Stroke(4f))
            for (i in 0 until 8) {
                val rad = Math.toRadians(i * 45.0)
                drawLine(
                    secondary,
                    Offset(cx + (r * 1.08f * cos(rad)).toFloat(), cy + (r * 1.08f * sin(rad)).toFloat()),
                    Offset(cx + (r * 1.32f * cos(rad)).toFloat(), cy + (r * 1.32f * sin(rad)).toFloat()),
                    strokeWidth = 6f,
                    cap = StrokeCap.Round
                )
            }
        }
        KanjiVisualMotif.MOON -> {
            drawCircle(primary, r * 0.95f, Offset(cx, cy))
            drawArc(
                color = secondary,
                startAngle = 35f,
                sweepAngle = 220f,
                useCenter = false,
                topLeft = Offset(cx - r, cy - r),
                size = Size(r * 2f, r * 2f),
                style = Stroke(width = 14f, cap = StrokeCap.Round)
            )
        }
        KanjiVisualMotif.MOUNTAIN -> {
            val peak = Path().apply {
                moveTo(size.width * 0.08f, size.height * 0.85f)
                lineTo(size.width * 0.36f, size.height * 0.38f)
                lineTo(size.width * 0.52f, size.height * 0.55f)
                lineTo(size.width * 0.68f, size.height * 0.24f)
                lineTo(size.width * 0.94f, size.height * 0.85f)
                close()
            }
            drawPath(peak, tertiary)
        }
        KanjiVisualMotif.WATER -> {
            for (row in 0..2) {
                val y = size.height * (0.35f + row * 0.18f)
                val wave = Path().apply {
                    moveTo(size.width * 0.1f, y)
                    quadraticTo(size.width * 0.3f, y - 22f, size.width * 0.5f, y)
                    quadraticTo(size.width * 0.7f, y + 22f, size.width * 0.9f, y)
                }
                drawPath(wave, primary, style = Stroke(width = 10f, cap = StrokeCap.Round))
            }
        }
        KanjiVisualMotif.TREE -> {
            drawRect(primary, Offset(cx - 10f, cy), Size(20f, r * 1.25f))
            drawCircle(tertiary, r * 0.72f, Offset(cx, cy - r * 0.15f))
            drawCircle(tertiary, r * 0.5f, Offset(cx - r * 0.5f, cy + r * 0.05f))
            drawCircle(tertiary, r * 0.5f, Offset(cx + r * 0.5f, cy + r * 0.05f))
        }
        KanjiVisualMotif.FIRE -> {
            val flame = Path().apply {
                moveTo(cx, cy - r * 1.1f)
                quadraticTo(cx + r, cy - r * 0.1f, cx + r * 0.55f, cy + r * 0.75f)
                quadraticTo(cx, cy + r * 1.0f, cx - r * 0.55f, cy + r * 0.75f)
                quadraticTo(cx - r, cy - r * 0.1f, cx, cy - r * 1.1f)
                close()
            }
            drawPath(flame, secondary)
        }
        KanjiVisualMotif.PERSON -> {
            drawCircle(primary, r * 0.38f, Offset(cx, cy - r * 0.55f))
            drawLine(primary, Offset(cx, cy - r * 0.15f), Offset(cx - r * 0.65f, cy + r * 0.85f), strokeWidth = 14f, cap = StrokeCap.Round)
            drawLine(primary, Offset(cx, cy - r * 0.15f), Offset(cx + r * 0.65f, cy + r * 0.85f), strokeWidth = 14f, cap = StrokeCap.Round)
        }
        KanjiVisualMotif.BOOK -> {
            drawRoundRect(primary, Offset(cx - r * 0.95f, cy - r * 0.65f), Size(r * 0.9f, r * 1.3f), CornerRadius(12f, 12f))
            drawRoundRect(tertiary, Offset(cx + r * 0.05f, cy - r * 0.65f), Size(r * 0.9f, r * 1.3f), CornerRadius(12f, 12f))
        }
        KanjiVisualMotif.TIME -> {
            drawCircle(primary, r * 0.95f, Offset(cx, cy), style = Stroke(width = 8f))
            drawLine(secondary, Offset(cx, cy), Offset(cx, cy - r * 0.65f), strokeWidth = 8f, cap = StrokeCap.Round)
            drawLine(primary, Offset(cx, cy), Offset(cx + r * 0.5f, cy + r * 0.25f), strokeWidth = 8f, cap = StrokeCap.Round)
        }
        KanjiVisualMotif.TALK -> {
            drawRoundRect(primary, Offset(cx - r * 0.95f, cy - r * 0.6f), Size(r * 1.9f, r * 1.15f), CornerRadius(24f, 24f))
            drawArc(secondary, -45f, 90f, false, Offset(cx + r * 0.8f, cy - r * 0.4f), Size(r * 0.5f, r * 0.8f), style = Stroke(6f))
        }
        KanjiVisualMotif.HEART -> {
            drawCircle(secondary, r * 0.5f, Offset(cx - r * 0.42f, cy - r * 0.25f))
            drawCircle(secondary, r * 0.5f, Offset(cx + r * 0.42f, cy - r * 0.25f))
            val tri = Path().apply {
                moveTo(cx - r * 0.88f, cy - r * 0.05f)
                lineTo(cx, cy + r * 0.95f)
                lineTo(cx + r * 0.88f, cy - r * 0.05f)
                close()
            }
            drawPath(tri, secondary)
        }
        KanjiVisualMotif.HOME -> {
            val roof = Path().apply {
                moveTo(cx, cy - r * 0.95f)
                lineTo(cx + r * 1.0f, cy - r * 0.1f)
                lineTo(cx - r * 1.0f, cy - r * 0.1f)
                close()
            }
            drawPath(roof, secondary)
            drawRect(primary, Offset(cx - r * 0.7f, cy - r * 0.1f), Size(r * 1.4f, r * 0.95f))
        }
        KanjiVisualMotif.GO_PATH -> {
            val road = Path().apply {
                moveTo(cx - r * 0.9f, cy + r * 0.9f)
                lineTo(cx - r * 0.25f, cy - r * 0.9f)
                lineTo(cx + r * 0.25f, cy - r * 0.9f)
                lineTo(cx + r * 0.9f, cy + r * 0.9f)
                close()
            }
            drawPath(road, primary)
        }
        KanjiVisualMotif.EYE_LOOK -> {
            drawOval(primary, Offset(cx - r, cy - r * 0.55f), Size(r * 2f, r * 1.1f), style = Stroke(8f))
            drawCircle(secondary, r * 0.36f, Offset(cx, cy))
        }
        KanjiVisualMotif.HAND_HOLD -> {
            drawRoundRect(primary, Offset(cx - r * 0.65f, cy - r * 0.35f), Size(r * 1.3f, r * 1.1f), CornerRadius(24f, 24f))
            drawCircle(secondary, r * 0.35f, Offset(cx, cy - r * 0.65f))
        }
        KanjiVisualMotif.UP_DOWN -> {
            drawLine(primary, Offset(cx, cy + r * 0.75f), Offset(cx, cy - r * 0.75f), strokeWidth = 10f, cap = StrokeCap.Round)
            drawLine(primary, Offset(cx - r * 0.4f, cy - r * 0.35f), Offset(cx, cy - r * 0.75f), strokeWidth = 10f, cap = StrokeCap.Round)
            drawLine(primary, Offset(cx + r * 0.4f, cy - r * 0.35f), Offset(cx, cy - r * 0.75f), strokeWidth = 10f, cap = StrokeCap.Round)
        }
    }
}
