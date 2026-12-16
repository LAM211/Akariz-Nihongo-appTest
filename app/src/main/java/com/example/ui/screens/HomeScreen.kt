package com.example.ui.screens

import androidx.compose.foundation.BorderStroke
import androidx.compose.foundation.Image
import androidx.compose.foundation.background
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
import androidx.compose.foundation.lazy.items
import androidx.compose.foundation.shape.CircleShape
import androidx.compose.foundation.shape.RoundedCornerShape
import androidx.compose.material.icons.Icons
import androidx.compose.material.icons.filled.Bookmark
import androidx.compose.material.icons.filled.CheckCircle
import androidx.compose.material.icons.outlined.BookmarkBorder
import androidx.compose.material.icons.outlined.MenuBook
import androidx.compose.material.icons.outlined.Translate
import androidx.compose.material.icons.outlined.Visibility
import androidx.compose.material.icons.outlined.VisibilityOff
import androidx.compose.material3.Card
import androidx.compose.material3.CardDefaults
import androidx.compose.material3.FilterChip
import androidx.compose.material3.Icon
import androidx.compose.material3.IconButton
import androidx.compose.material3.LinearProgressIndicator
import androidx.compose.material3.MaterialTheme
import androidx.compose.material3.Surface
import androidx.compose.material3.Text
import androidx.compose.runtime.Composable
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.draw.clip
import androidx.compose.ui.graphics.Brush
import androidx.compose.ui.graphics.Color
import androidx.compose.ui.layout.ContentScale
import androidx.compose.ui.platform.testTag
import androidx.compose.ui.res.painterResource
import androidx.compose.ui.text.font.FontWeight
import androidx.compose.ui.unit.dp
import androidx.compose.ui.unit.sp
import com.example.R
import com.example.data.local.BookmarkEntity
import com.example.data.local.ChapterProgressEntity
import com.example.data.local.StudyPreferences
import com.example.model.BookPart
import com.example.model.ChapterData
import com.example.model.JlptLevel
import com.example.ui.HomeUiState
import com.example.ui.theme.JapaneseFontFamily
import com.example.ui.theme.MyanmarFontFamily

@Composable
fun HomeScreen(
    homeState: HomeUiState,
    preferences: StudyPreferences,
    bookmarks: List<BookmarkEntity>,
    onSelectBookFilter: (BookPart?) -> Unit,
    onToggleGlobalFurigana: () -> Unit,
    onToggleGlobalMyanmar: () -> Unit,
    onOpenChapter: (Int) -> Unit,
    onToggleChapterBookmark: (ChapterData) -> Unit,
    modifier: Modifier = Modifier
) {
    val bookmarkedIds = bookmarks.map { it.id }.toSet()

    Box(modifier = modifier.fillMaxSize(), contentAlignment = Alignment.TopCenter) {
        LazyColumn(
            modifier = Modifier
                .fillMaxSize()
                .widthIn(max = 760.dp),
            contentPadding = PaddingValues(16.dp),
            verticalArrangement = Arrangement.spacedBy(12.dp)
        ) {
            item {
                HeroStudyBanner(
                    completedCount = homeState.completedCount,
                    totalCount = homeState.totalCount,
                    preferences = preferences,
                    onToggleFurigana = onToggleGlobalFurigana,
                    onToggleMyanmar = onToggleGlobalMyanmar
                )
            }

            item {
                Row(
                    modifier = Modifier.fillMaxWidth(),
                    horizontalArrangement = Arrangement.spacedBy(10.dp)
                ) {
                    BookSpotlightCard(
                        title = "Minna I (N5)",
                        subtitle = "အခန်း ၁ – ၂၅",
                        drawableRes = R.drawable.img_book_n5,
                        selected = homeState.selectedBookFilter == BookPart.MINNA_I,
                        onClick = {
                            onSelectBookFilter(
                                if (homeState.selectedBookFilter == BookPart.MINNA_I) null else BookPart.MINNA_I
                            )
                        },
                        modifier = Modifier
                            .weight(1f)
                            .testTag("book_filter_minna1")
                    )
                    BookSpotlightCard(
                        title = "Minna II (N4)",
                        subtitle = "အခန်း ၂၆ – ၅၀",
                        drawableRes = R.drawable.img_book_n4,
                        selected = homeState.selectedBookFilter == BookPart.MINNA_II,
                        onClick = {
                            onSelectBookFilter(
                                if (homeState.selectedBookFilter == BookPart.MINNA_II) null else BookPart.MINNA_II
                            )
                        },
                        modifier = Modifier
                            .weight(1f)
                            .testTag("book_filter_minna2")
                    )
                }
            }

            item {
                Row(
                    modifier = Modifier.fillMaxWidth(),
                    horizontalArrangement = Arrangement.spacedBy(8.dp),
                    verticalAlignment = Alignment.CenterVertically
                ) {
                    FilterChip(
                        selected = homeState.selectedBookFilter == null,
                        onClick = { onSelectBookFilter(null) },
                        label = { Text("အားလုံး (${homeState.totalCount})") },
                        modifier = Modifier.testTag("chip_filter_all")
                    )
                    FilterChip(
                        selected = homeState.selectedBookFilter == BookPart.MINNA_I,
                        onClick = { onSelectBookFilter(BookPart.MINNA_I) },
                        label = { Text("Book I (N5)") },
                        modifier = Modifier.testTag("chip_filter_n5")
                    )
                    FilterChip(
                        selected = homeState.selectedBookFilter == BookPart.MINNA_II,
                        onClick = { onSelectBookFilter(BookPart.MINNA_II) },
                        label = { Text("Book II (N4)") },
                        modifier = Modifier.testTag("chip_filter_n4")
                    )
                }
            }

            items(homeState.chapters, key = { it.chapterNumber }) { chapter ->
                val progress = homeState.progressMap[chapter.chapterNumber]
                val bookmarkId = "ch_${chapter.chapterNumber}"
                ChapterListCard(
                    chapter = chapter,
                    progress = progress,
                    isBookmarked = bookmarkId in bookmarkedIds,
                    onClick = { onOpenChapter(chapter.chapterNumber) },
                    onBookmarkClick = { onToggleChapterBookmark(chapter) }
                )
            }

            item { Spacer(modifier = Modifier.height(12.dp)) }
        }
    }
}

@Composable
private fun HeroStudyBanner(
    completedCount: Int,
    totalCount: Int,
    preferences: StudyPreferences,
    onToggleFurigana: () -> Unit,
    onToggleMyanmar: () -> Unit
) {
    val progressFraction = if (totalCount > 0) completedCount.toFloat() / totalCount else 0f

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
                Row(
                    modifier = Modifier.fillMaxWidth(),
                    horizontalArrangement = Arrangement.spacedBy(8.dp)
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
            }
        }
    }
}

@Composable
private fun BookSpotlightCard(
    title: String,
    subtitle: String,
    drawableRes: Int,
    selected: Boolean,
    onClick: () -> Unit,
    modifier: Modifier = Modifier
) {
    Card(
        modifier = modifier.clickable(onClick = onClick),
        shape = MaterialTheme.shapes.medium,
        border = BorderStroke(
            width = if (selected) 2.dp else 1.dp,
            color = if (selected) MaterialTheme.colorScheme.primary else MaterialTheme.colorScheme.outlineVariant
        ),
        colors = CardDefaults.cardColors(
            containerColor = if (selected) {
                MaterialTheme.colorScheme.primaryContainer.copy(alpha = 0.4f)
            } else {
                MaterialTheme.colorScheme.surface
            }
        )
    ) {
        Column(modifier = Modifier.padding(10.dp)) {
            Image(
                painter = painterResource(id = drawableRes),
                contentDescription = title,
                contentScale = ContentScale.Crop,
                modifier = Modifier
                    .fillMaxWidth()
                    .height(82.dp)
                    .clip(RoundedCornerShape(10.dp))
            )
            Spacer(modifier = Modifier.height(8.dp))
            Text(
                text = title,
                style = MaterialTheme.typography.titleMedium,
                color = MaterialTheme.colorScheme.onSurface
            )
            Text(
                text = subtitle,
                fontFamily = MyanmarFontFamily,
                style = MaterialTheme.typography.bodyMedium,
                color = MaterialTheme.colorScheme.onSurfaceVariant
            )
        }
    }
}

@Composable
private fun ChapterListCard(
    chapter: ChapterData,
    progress: ChapterProgressEntity?,
    isBookmarked: Boolean,
    onClick: () -> Unit,
    onBookmarkClick: () -> Unit
) {
    val isDone = progress?.isFullyCompleted == true
    val fraction = progress?.completionFraction ?: 0f

    Card(
        modifier = Modifier
            .fillMaxWidth()
            .clickable(onClick = onClick)
            .testTag("chapter_card_${chapter.chapterNumber}"),
        shape = MaterialTheme.shapes.medium,
        colors = CardDefaults.cardColors(containerColor = MaterialTheme.colorScheme.surface),
        border = BorderStroke(1.dp, MaterialTheme.colorScheme.outlineVariant)
    ) {
        Row(
            modifier = Modifier.padding(14.dp),
            verticalAlignment = Alignment.CenterVertically
        ) {
            Surface(
                shape = CircleShape,
                color = if (isDone) MaterialTheme.colorScheme.tertiaryContainer else MaterialTheme.colorScheme.primaryContainer,
                modifier = Modifier.size(46.dp)
            ) {
                Box(contentAlignment = Alignment.Center) {
                    if (isDone) {
                        Icon(
                            imageVector = Icons.Filled.CheckCircle,
                            contentDescription = "Completed",
                            tint = MaterialTheme.colorScheme.tertiary
                        )
                    } else {
                        Text(
                            text = "${chapter.chapterNumber}",
                            style = MaterialTheme.typography.titleMedium,
                            fontWeight = FontWeight.Bold,
                            color = MaterialTheme.colorScheme.onPrimaryContainer
                        )
                    }
                }
            }

            Spacer(modifier = Modifier.width(12.dp))

            Column(modifier = Modifier.weight(1f)) {
                Row(
                    verticalAlignment = Alignment.CenterVertically,
                    horizontalArrangement = Arrangement.spacedBy(6.dp)
                ) {
                    Surface(
                        color = if (chapter.jlptLevel == JlptLevel.N5) {
                            MaterialTheme.colorScheme.primaryContainer
                        } else {
                            MaterialTheme.colorScheme.secondaryContainer
                        },
                        shape = RoundedCornerShape(6.dp)
                    ) {
                        Text(
                            text = chapter.jlptLevel.label,
                            style = MaterialTheme.typography.labelSmall,
                            color = if (chapter.jlptLevel == JlptLevel.N5) {
                                MaterialTheme.colorScheme.onPrimaryContainer
                            } else {
                                MaterialTheme.colorScheme.onSecondaryContainer
                            },
                            modifier = Modifier.padding(horizontal = 6.dp, vertical = 2.dp)
                        )
                    }
                    Text(
                        text = "第${chapter.chapterNumber}課",
                        fontFamily = JapaneseFontFamily,
                        style = MaterialTheme.typography.labelLarge,
                        color = MaterialTheme.colorScheme.primary
                    )
                }

                Spacer(modifier = Modifier.height(4.dp))

                Text(
                    text = chapter.titleJp,
                    fontFamily = JapaneseFontFamily,
                    style = MaterialTheme.typography.titleMedium,
                    color = MaterialTheme.colorScheme.onSurface
                )
                Text(
                    text = chapter.titleMm,
                    fontFamily = MyanmarFontFamily,
                    style = MaterialTheme.typography.bodyMedium,
                    color = MaterialTheme.colorScheme.onSurfaceVariant
                )

                if (fraction > 0f) {
                    Spacer(modifier = Modifier.height(6.dp))
                    LinearProgressIndicator(
                        progress = { fraction },
                        modifier = Modifier
                            .fillMaxWidth()
                            .height(5.dp)
                            .clip(RoundedCornerShape(4.dp)),
                        color = MaterialTheme.colorScheme.tertiary,
                        trackColor = MaterialTheme.colorScheme.surfaceVariant
                    )
                }
            }

            IconButton(
                onClick = onBookmarkClick,
                modifier = Modifier.testTag("bookmark_chapter_${chapter.chapterNumber}")
            ) {
                Icon(
                    imageVector = if (isBookmarked) Icons.Filled.Bookmark else Icons.Outlined.BookmarkBorder,
                    contentDescription = "Bookmark chapter ${chapter.chapterNumber}",
                    tint = if (isBookmarked) MaterialTheme.colorScheme.secondary else MaterialTheme.colorScheme.onSurfaceVariant
                )
            }
        }
    }
}
