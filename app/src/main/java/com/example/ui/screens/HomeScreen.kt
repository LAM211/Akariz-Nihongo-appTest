package com.example.ui.screens

import androidx.compose.foundation.BorderStroke
import androidx.compose.foundation.Image
import androidx.compose.foundation.background
import androidx.compose.foundation.clickable
import androidx.compose.foundation.isSystemInDarkTheme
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
import androidx.compose.foundation.layout.padding
import androidx.compose.foundation.layout.size
import androidx.compose.foundation.layout.width
import androidx.compose.foundation.layout.widthIn
import androidx.compose.foundation.lazy.LazyColumn
import androidx.compose.foundation.shape.RoundedCornerShape
import androidx.compose.material.icons.Icons
import androidx.compose.material.icons.automirrored.outlined.MenuBook
import androidx.compose.material.icons.outlined.AutoStories
import androidx.compose.material.icons.outlined.DarkMode
import androidx.compose.material.icons.outlined.LightMode
import androidx.compose.material.icons.outlined.MenuBook
import androidx.compose.material.icons.outlined.Style
import androidx.compose.material.icons.outlined.Translate
import androidx.compose.material.icons.outlined.Visibility
import androidx.compose.material.icons.outlined.VisibilityOff
import androidx.compose.material3.Card
import androidx.compose.material3.CardDefaults
import androidx.compose.material3.FilterChip
import androidx.compose.material3.Icon
import androidx.compose.material3.LinearProgressIndicator
import androidx.compose.material3.MaterialTheme
import androidx.compose.material3.Surface
import androidx.compose.material3.Text
import androidx.compose.runtime.Composable
import androidx.compose.runtime.remember
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.draw.clip
import androidx.compose.ui.graphics.Brush
import androidx.compose.ui.graphics.Color
import androidx.compose.ui.graphics.vector.ImageVector
import androidx.compose.ui.layout.ContentScale
import androidx.compose.ui.platform.testTag
import androidx.compose.ui.res.painterResource
import androidx.compose.ui.text.font.FontWeight
import androidx.compose.ui.unit.dp
import androidx.compose.ui.unit.sp
import com.example.R
import com.example.data.curriculum.KanjiFlashcardsRepository
import com.example.data.local.AppThemeMode
import com.example.data.local.StudyPreferences
import com.example.model.BookPart
import com.example.model.ChapterData
import com.example.ui.HomeUiState
import com.example.ui.theme.JapaneseFontFamily
import com.example.ui.theme.MyanmarFontFamily

@Composable
fun HomeScreen(
    homeState: HomeUiState,
    allChapters: List<ChapterData>,
    preferences: StudyPreferences,
    onToggleGlobalFurigana: () -> Unit,
    onToggleGlobalMyanmar: () -> Unit,
    onSelectThemeMode: (AppThemeMode) -> Unit,
    onOpenBook: (BookPart) -> Unit,
    onOpenVocabularyStudy: () -> Unit,
    onOpenGrammarStudy: () -> Unit,
    onOpenKanjiStudy: () -> Unit,
    modifier: Modifier = Modifier
) {
    val book1Chapters = remember(allChapters) { allChapters.filter { it.book == BookPart.MINNA_I } }
    val book2Chapters = remember(allChapters) { allChapters.filter { it.book == BookPart.MINNA_II } }
    val book1Done = remember(book1Chapters, homeState.progressMap) {
        book1Chapters.count { homeState.progressMap[it.chapterNumber]?.isFullyCompleted == true }
    }
    val book2Done = remember(book2Chapters, homeState.progressMap) {
        book2Chapters.count { homeState.progressMap[it.chapterNumber]?.isFullyCompleted == true }
    }

    Box(modifier = modifier.fillMaxSize(), contentAlignment = Alignment.TopCenter) {
        LazyColumn(
            modifier = Modifier
                .fillMaxSize()
                .widthIn(max = 760.dp),
            contentPadding = PaddingValues(16.dp),
            verticalArrangement = Arrangement.spacedBy(16.dp)
        ) {
            item {
                HeroStudyBanner(
                    completedCount = homeState.completedCount,
                    totalCount = homeState.totalCount,
                    preferences = preferences,
                    onToggleFurigana = onToggleGlobalFurigana,
                    onToggleMyanmar = onToggleGlobalMyanmar,
                    onSelectThemeMode = onSelectThemeMode
                )
            }

            item {
                Text(
                    text = "သင်ရိုးစာအုပ်များ (Textbooks)",
                    fontFamily = MyanmarFontFamily,
                    style = MaterialTheme.typography.titleMedium,
                    fontWeight = FontWeight.Bold,
                    color = MaterialTheme.colorScheme.onBackground
                )
                Spacer(modifier = Modifier.height(10.dp))
                Row(
                    modifier = Modifier
                        .fillMaxWidth()
                        .height(IntrinsicSize.Min),
                    horizontalArrangement = Arrangement.spacedBy(12.dp)
                ) {
                    BookSpotlightCard(
                        title = "Minna I (N5)",
                        subtitle = "အခန်း ၁ – ၂၅",
                        progressText = "$book1Done / ${book1Chapters.size} ခန်း",
                        drawableRes = R.drawable.img_book_n5,
                        onClick = { onOpenBook(BookPart.MINNA_I) },
                        modifier = Modifier
                            .weight(1f)
                            .fillMaxHeight()
                            .testTag("book_card_minna1")
                    )
                    BookSpotlightCard(
                        title = "Minna II (N4)",
                        subtitle = "အခန်း ၂၆ – ၅၀",
                        progressText = "$book2Done / ${book2Chapters.size} ခန်း",
                        drawableRes = R.drawable.img_book_n4,
                        onClick = { onOpenBook(BookPart.MINNA_II) },
                        modifier = Modifier
                            .weight(1f)
                            .fillMaxHeight()
                            .testTag("book_card_minna2")
                    )
                }
            }

            item {
                Text(
                    text = "လေ့လာမှုကဏ္ဍများ (Study Modules)",
                    fontFamily = MyanmarFontFamily,
                    style = MaterialTheme.typography.titleMedium,
                    fontWeight = FontWeight.Bold,
                    color = MaterialTheme.colorScheme.onBackground
                )
                Spacer(modifier = Modifier.height(10.dp))
                StudyModulesGrid(
                    totalChapters = allChapters.size,
                    kanjiCount = KanjiFlashcardsRepository.cards.size,
                    onOpenVocabularyStudy = onOpenVocabularyStudy,
                    onOpenGrammarStudy = onOpenGrammarStudy,
                    onOpenKanjiStudy = onOpenKanjiStudy
                )
            }

            item { Spacer(modifier = Modifier.height(8.dp)) }
        }
    }
}

@OptIn(ExperimentalLayoutApi::class)
@Composable
private fun HeroStudyBanner(
    completedCount: Int,
    totalCount: Int,
    preferences: StudyPreferences,
    onToggleFurigana: () -> Unit,
    onToggleMyanmar: () -> Unit,
    onSelectThemeMode: (AppThemeMode) -> Unit
) {
    val progressFraction = if (totalCount > 0) completedCount.toFloat() / totalCount else 0f
    val systemDark = isSystemInDarkTheme()
    val effectiveTheme = when (preferences.themeMode) {
        AppThemeMode.SYSTEM -> if (systemDark) AppThemeMode.DARK else AppThemeMode.LIGHT
        else -> preferences.themeMode
    }

    Card(
        shape = MaterialTheme.shapes.large,
        colors = CardDefaults.cardColors(containerColor = MaterialTheme.colorScheme.surface),
        border = BorderStroke(1.dp, MaterialTheme.colorScheme.outlineVariant),
        modifier = Modifier.fillMaxWidth()
    ) {
        Column {
            Box(
                modifier = Modifier
                    .fillMaxWidth()
                    .height(165.dp)
            ) {
                Image(
                    painter = painterResource(id = R.drawable.img_hero_study),
                    contentDescription = "Japanese study desk illustration",
                    contentScale = ContentScale.Crop,
                    modifier = Modifier.fillMaxSize()
                )
                Box(
                    modifier = Modifier
                        .fillMaxSize()
                        .background(
                            Brush.verticalGradient(
                                colors = listOf(
                                    Color.Black.copy(alpha = 0.15f),
                                    Color.Black.copy(alpha = 0.72f)
                                )
                            )
                        )
                )
                Column(
                    modifier = Modifier
                        .align(Alignment.BottomStart)
                        .padding(16.dp)
                ) {
                    Surface(
                        color = MaterialTheme.colorScheme.secondary,
                        shape = RoundedCornerShape(8.dp)
                    ) {
                        Text(
                            text = "OFFLINE COMPLETE • JLPT N5–N4",
                            style = MaterialTheme.typography.labelSmall,
                            color = Color.White,
                            modifier = Modifier.padding(horizontal = 8.dp, vertical = 3.dp)
                        )
                    }
                    Spacer(modifier = Modifier.height(6.dp))
                    Text(
                        text = "みんなの日本語 I & II",
                        fontFamily = JapaneseFontFamily,
                        fontSize = 22.sp,
                        fontWeight = FontWeight.Bold,
                        color = Color.White
                    )
                    Text(
                        text = "အင်တာနက်မလိုဘဲ အခန်း ၁ မှ ၅၀ အထိ စနစ်တကျ လေ့လာပါ",
                        fontFamily = MyanmarFontFamily,
                        style = MaterialTheme.typography.bodyMedium,
                        color = Color.White.copy(alpha = 0.92f)
                    )
                }
            }

            Column(modifier = Modifier.padding(16.dp)) {
                Row(
                    modifier = Modifier.fillMaxWidth(),
                    horizontalArrangement = Arrangement.SpaceBetween,
                    verticalAlignment = Alignment.CenterVertically
                ) {
                    Text(
                        text = "သင်ခန်းစာ ပြီးမြောက်မှု: $completedCount / $totalCount ခန်း",
                        fontFamily = MyanmarFontFamily,
                        style = MaterialTheme.typography.labelLarge,
                        color = MaterialTheme.colorScheme.onSurface
                    )
                    Text(
                        text = "${(progressFraction * 100).toInt()}%",
                        style = MaterialTheme.typography.labelLarge,
                        color = MaterialTheme.colorScheme.primary
                    )
                }
                Spacer(modifier = Modifier.height(8.dp))
                LinearProgressIndicator(
                    progress = { progressFraction },
                    modifier = Modifier
                        .fillMaxWidth()
                        .height(8.dp)
                        .clip(RoundedCornerShape(6.dp)),
                    color = MaterialTheme.colorScheme.tertiary,
                    trackColor = MaterialTheme.colorScheme.surfaceVariant
                )
                Spacer(modifier = Modifier.height(12.dp))
                FlowRow(
                    modifier = Modifier.fillMaxWidth(),
                    horizontalArrangement = Arrangement.spacedBy(8.dp),
                    verticalArrangement = Arrangement.spacedBy(4.dp)
                ) {
                    FilterChip(
                        selected = preferences.showFurigana,
                        onClick = onToggleFurigana,
                        leadingIcon = {
                            Icon(
                                imageVector = if (preferences.showFurigana) Icons.Outlined.Visibility else Icons.Outlined.VisibilityOff,
                                contentDescription = null,
                                modifier = Modifier.size(18.dp)
                            )
                        },
                        label = {
                            Text(
                                text = if (preferences.showFurigana) "Furigana ဖွင့်" else "Furigana ပိတ်",
                                fontFamily = MyanmarFontFamily
                            )
                        },
                        modifier = Modifier.testTag("home_toggle_furigana")
                    )
                    FilterChip(
                        selected = preferences.showMyanmar,
                        onClick = onToggleMyanmar,
                        leadingIcon = {
                            Icon(
                                imageVector = Icons.Outlined.Translate,
                                contentDescription = null,
                                modifier = Modifier.size(18.dp)
                            )
                        },
                        label = {
                            Text(
                                text = if (preferences.showMyanmar) "မြန်မာ ဖွင့်" else "မြန်မာ ပိတ်",
                                fontFamily = MyanmarFontFamily
                            )
                        },
                        modifier = Modifier.testTag("home_toggle_myanmar")
                    )
                }

                Spacer(modifier = Modifier.height(8.dp))

                Row(
                    modifier = Modifier.fillMaxWidth(),
                    horizontalArrangement = Arrangement.spacedBy(8.dp),
                    verticalAlignment = Alignment.CenterVertically
                ) {
                    ThemeQuickChip(
                        selected = effectiveTheme == AppThemeMode.LIGHT,
                        icon = Icons.Outlined.LightMode,
                        label = "Light",
                        onClick = { onSelectThemeMode(AppThemeMode.LIGHT) },
                        modifier = Modifier
                            .weight(1f)
                            .testTag("home_theme_light")
                    )
                    ThemeQuickChip(
                        selected = effectiveTheme == AppThemeMode.DARK,
                        icon = Icons.Outlined.DarkMode,
                        label = "Dark",
                        onClick = { onSelectThemeMode(AppThemeMode.DARK) },
                        modifier = Modifier
                            .weight(1f)
                            .testTag("home_theme_dark")
                    )
                    ThemeQuickChip(
                        selected = effectiveTheme == AppThemeMode.SEPIA,
                        icon = Icons.Outlined.AutoStories,
                        label = "Sepia",
                        onClick = { onSelectThemeMode(AppThemeMode.SEPIA) },
                        modifier = Modifier
                            .weight(1f)
                            .testTag("home_theme_sepia")
                    )
                }
            }
        }
    }
}

@Composable
private fun ThemeQuickChip(
    selected: Boolean,
    icon: ImageVector,
    label: String,
    onClick: () -> Unit,
    modifier: Modifier = Modifier
) {
    FilterChip(
        selected = selected,
        onClick = onClick,
        leadingIcon = {
            Icon(
                imageVector = icon,
                contentDescription = null,
                modifier = Modifier.size(17.dp)
            )
        },
        label = {
            Text(
                text = label,
                maxLines = 1,
                style = MaterialTheme.typography.labelLarge
            )
        },
        modifier = modifier
    )
}

@Composable
private fun BookSpotlightCard(
    title: String,
    subtitle: String,
    progressText: String,
    drawableRes: Int,
    onClick: () -> Unit,
    modifier: Modifier = Modifier
) {
    Card(
        modifier = modifier.clickable(onClick = onClick),
        shape = MaterialTheme.shapes.medium,
        border = BorderStroke(1.dp, MaterialTheme.colorScheme.outlineVariant),
        colors = CardDefaults.cardColors(containerColor = MaterialTheme.colorScheme.surface)
    ) {
        Column(modifier = Modifier.padding(12.dp)) {
            Image(
                painter = painterResource(id = drawableRes),
                contentDescription = title,
                contentScale = ContentScale.Crop,
                modifier = Modifier
                    .fillMaxWidth()
                    .height(88.dp)
                    .clip(RoundedCornerShape(10.dp))
            )
            Spacer(modifier = Modifier.height(10.dp))
            Text(
                text = title,
                style = MaterialTheme.typography.titleMedium,
                fontWeight = FontWeight.Bold,
                color = MaterialTheme.colorScheme.onSurface
            )
            Text(
                text = subtitle,
                fontFamily = MyanmarFontFamily,
                style = MaterialTheme.typography.bodyMedium,
                color = MaterialTheme.colorScheme.onSurfaceVariant
            )
            Spacer(modifier = Modifier.height(6.dp))
            Surface(
                color = MaterialTheme.colorScheme.primaryContainer.copy(alpha = 0.6f),
                shape = RoundedCornerShape(6.dp)
            ) {
                Text(
                    text = progressText,
                    fontFamily = MyanmarFontFamily,
                    style = MaterialTheme.typography.labelSmall,
                    color = MaterialTheme.colorScheme.onPrimaryContainer,
                    modifier = Modifier.padding(horizontal = 8.dp, vertical = 3.dp)
                )
            }
        }
    }
}

@Composable
private fun StudyModulesGrid(
    totalChapters: Int,
    kanjiCount: Int,
    onOpenVocabularyStudy: () -> Unit,
    onOpenGrammarStudy: () -> Unit,
    onOpenKanjiStudy: () -> Unit
) {
    BoxWithConstraints(modifier = Modifier.fillMaxWidth()) {
        val isWide = maxWidth >= 540.dp
        if (isWide) {
            Row(
                modifier = Modifier
                    .fillMaxWidth()
                    .height(IntrinsicSize.Min),
                horizontalArrangement = Arrangement.spacedBy(12.dp)
            ) {
                StudyModuleGridCard(
                    badgeJp = "語彙",
                    title = "Vocabulary",
                    subtitleMm = "အခန်း ၁–$totalChapters ဝေါဟာရ",
                    icon = Icons.Outlined.Translate,
                    accentColor = MaterialTheme.colorScheme.primary,
                    onClick = onOpenVocabularyStudy,
                    modifier = Modifier
                        .weight(1f)
                        .fillMaxHeight()
                        .testTag("home_module_vocabulary")
                )
                StudyModuleGridCard(
                    badgeJp = "文法",
                    title = "Grammar",
                    subtitleMm = "သဒ္ဒါပုံစံနှင့် ရှင်းလင်းချက်",
                    icon = Icons.AutoMirrored.Outlined.MenuBook,
                    accentColor = MaterialTheme.colorScheme.secondary,
                    onClick = onOpenGrammarStudy,
                    modifier = Modifier
                        .weight(1f)
                        .fillMaxHeight()
                        .testTag("home_module_grammar")
                )
                StudyModuleGridCard(
                    badgeJp = "漢字",
                    title = "Kanji",
                    subtitleMm = "$kanjiCount လုံး Flashcards",
                    icon = Icons.Outlined.Style,
                    accentColor = MaterialTheme.colorScheme.tertiary,
                    onClick = onOpenKanjiStudy,
                    modifier = Modifier
                        .weight(1f)
                        .fillMaxHeight()
                        .testTag("home_module_kanji")
                )
            }
        } else {
            Column(verticalArrangement = Arrangement.spacedBy(12.dp)) {
                Row(
                    modifier = Modifier
                        .fillMaxWidth()
                        .height(IntrinsicSize.Min),
                    horizontalArrangement = Arrangement.spacedBy(12.dp)
                ) {
                    StudyModuleGridCard(
                        badgeJp = "語彙",
                        title = "Vocabulary",
                        subtitleMm = "အခန်း ၁–$totalChapters ဝေါဟာရ",
                        icon = Icons.Outlined.Translate,
                        accentColor = MaterialTheme.colorScheme.primary,
                        onClick = onOpenVocabularyStudy,
                        modifier = Modifier
                            .weight(1f)
                            .fillMaxHeight()
                            .testTag("home_module_vocabulary")
                    )
                    StudyModuleGridCard(
                        badgeJp = "文法",
                        title = "Grammar",
                        subtitleMm = "သဒ္ဒါပုံစံနှင့် ရှင်းလင်းချက်",
                        icon = Icons.AutoMirrored.Outlined.MenuBook,
                        accentColor = MaterialTheme.colorScheme.secondary,
                        onClick = onOpenGrammarStudy,
                        modifier = Modifier
                            .weight(1f)
                            .fillMaxHeight()
                            .testTag("home_module_grammar")
                    )
                }
                StudyModuleGridCard(
                    badgeJp = "漢字",
                    title = "Kanji",
                    subtitleMm = "N5–N4 Kanji Flashcards ($kanjiCount လုံး) • တွဲဖက်စကားလုံးနှင့် မှတ်ဉာဏ်နည်း",
                    icon = Icons.Outlined.Style,
                    accentColor = MaterialTheme.colorScheme.tertiary,
                    onClick = onOpenKanjiStudy,
                    modifier = Modifier
                        .fillMaxWidth()
                        .testTag("home_module_kanji")
                )
            }
        }
    }
}

@Composable
private fun StudyModuleGridCard(
    badgeJp: String,
    title: String,
    subtitleMm: String,
    icon: ImageVector,
    accentColor: Color,
    onClick: () -> Unit,
    modifier: Modifier = Modifier
) {
    Card(
        modifier = modifier.clickable(onClick = onClick),
        shape = MaterialTheme.shapes.medium,
        colors = CardDefaults.cardColors(containerColor = MaterialTheme.colorScheme.surface),
        border = BorderStroke(1.dp, MaterialTheme.colorScheme.outlineVariant)
    ) {
        Column(modifier = Modifier.padding(14.dp)) {
            Row(
                modifier = Modifier.fillMaxWidth(),
                horizontalArrangement = Arrangement.SpaceBetween,
                verticalAlignment = Alignment.CenterVertically
            ) {
                Surface(
                    shape = RoundedCornerShape(10.dp),
                    color = accentColor.copy(alpha = 0.14f),
                    modifier = Modifier.size(40.dp)
                ) {
                    Box(contentAlignment = Alignment.Center) {
                        Icon(
                            imageVector = icon,
                            contentDescription = title,
                            tint = accentColor,
                            modifier = Modifier.size(22.dp)
                        )
                    }
                }
                Surface(
                    color = accentColor.copy(alpha = 0.14f),
                    shape = RoundedCornerShape(6.dp)
                ) {
                    Text(
                        text = badgeJp,
                        fontFamily = JapaneseFontFamily,
                        style = MaterialTheme.typography.labelMedium,
                        fontWeight = FontWeight.Bold,
                        color = accentColor,
                        modifier = Modifier.padding(horizontal = 8.dp, vertical = 3.dp)
                    )
                }
            }
            Spacer(modifier = Modifier.height(10.dp))
            Text(
                text = title,
                style = MaterialTheme.typography.titleMedium,
                fontWeight = FontWeight.Bold,
                color = MaterialTheme.colorScheme.onSurface
            )
            Spacer(modifier = Modifier.height(2.dp))
            Text(
                text = subtitleMm,
                fontFamily = MyanmarFontFamily,
                style = MaterialTheme.typography.bodySmall,
                color = MaterialTheme.colorScheme.onSurfaceVariant
            )
        }
    }
}
