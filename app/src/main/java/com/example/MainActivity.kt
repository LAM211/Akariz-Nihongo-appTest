package com.example

import android.app.Activity
import android.os.Bundle
import androidx.activity.ComponentActivity
import androidx.activity.compose.setContent
import androidx.activity.enableEdgeToEdge
import androidx.compose.foundation.isSystemInDarkTheme
import androidx.compose.foundation.layout.Box
import androidx.compose.foundation.layout.BoxWithConstraints
import androidx.compose.foundation.layout.Row
import androidx.compose.foundation.layout.WindowInsets
import androidx.compose.foundation.layout.fillMaxSize
import androidx.compose.foundation.layout.padding
import androidx.compose.foundation.layout.safeDrawing
import androidx.compose.material.icons.Icons
import androidx.compose.material.icons.automirrored.filled.MenuBook
import androidx.compose.material.icons.automirrored.outlined.MenuBook
import androidx.compose.material.icons.filled.Bookmarks
import androidx.compose.material.icons.filled.Extension
import androidx.compose.material.icons.filled.Search
import androidx.compose.material.icons.outlined.Bookmarks
import androidx.compose.material.icons.outlined.Extension
import androidx.compose.material.icons.outlined.Search
import androidx.compose.material3.Icon
import androidx.compose.material3.NavigationBar
import androidx.compose.material3.NavigationBarItem
import androidx.compose.material3.NavigationRail
import androidx.compose.material3.NavigationRailItem
import androidx.compose.material3.Scaffold
import androidx.compose.material3.Text
import androidx.compose.runtime.Composable
import androidx.compose.runtime.LaunchedEffect
import androidx.compose.runtime.SideEffect
import androidx.compose.runtime.getValue
import androidx.compose.ui.Modifier
import androidx.compose.ui.graphics.vector.ImageVector
import androidx.compose.ui.platform.LocalView
import androidx.compose.ui.platform.testTag
import androidx.compose.ui.unit.dp
import androidx.core.view.WindowCompat
import androidx.lifecycle.compose.collectAsStateWithLifecycle
import androidx.lifecycle.viewmodel.compose.viewModel
import androidx.navigation.NavGraph.Companion.findStartDestination
import androidx.navigation.NavType
import androidx.navigation.compose.NavHost
import androidx.navigation.compose.composable
import androidx.navigation.compose.currentBackStackEntryAsState
import androidx.navigation.compose.rememberNavController
import androidx.navigation.navArgument
import com.example.data.local.AppThemeMode
import com.example.model.BookPart
import com.example.ui.StudyViewModel
import com.example.ui.screens.BookChaptersScreen
import com.example.ui.screens.BookmarksScreen
import com.example.ui.screens.ChapterDetailScreen
import com.example.ui.screens.ExtrasScreen
import com.example.ui.screens.GrammarStudyScreen
import com.example.ui.screens.HomeScreen
import com.example.ui.screens.KanjiStudyScreen
import com.example.ui.screens.SearchScreen
import com.example.ui.screens.VocabularyStudyScreen
import com.example.ui.theme.MinnaStudyTheme
import com.example.ui.theme.MyanmarFontFamily

private sealed class TopTab(
    val route: String,
    val labelMm: String,
    val selectedIcon: ImageVector,
    val unselectedIcon: ImageVector
) {
    data object Chapters : TopTab("chapters", "သင်ခန်းစာ", Icons.AutoMirrored.Filled.MenuBook, Icons.AutoMirrored.Outlined.MenuBook)
    data object Search : TopTab("search", "ရှာဖွေရန်", Icons.Filled.Search, Icons.Outlined.Search)
    data object Bookmarks : TopTab("bookmarks", "မှတ်စု", Icons.Filled.Bookmarks, Icons.Outlined.Bookmarks)
    data object Extras : TopTab("extras", "အထွေထွေ", Icons.Filled.Extension, Icons.Outlined.Extension)
}

private val topTabs = listOf(TopTab.Chapters, TopTab.Search, TopTab.Bookmarks, TopTab.Extras)

class MainActivity : ComponentActivity() {
    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
        enableEdgeToEdge()
        setContent {
            val viewModel: StudyViewModel = viewModel()
            val prefs by viewModel.preferences.collectAsStateWithLifecycle()
            val systemDark = isSystemInDarkTheme()
            val isLightBarIcons = when (prefs.themeMode) {
                AppThemeMode.DARK -> false
                AppThemeMode.LIGHT, AppThemeMode.SEPIA -> true
                AppThemeMode.SYSTEM -> !systemDark
            }
            val view = LocalView.current
            if (!view.isInEditMode) {
                SideEffect {
                    val window = (view.context as? Activity)?.window ?: return@SideEffect
                    val controller = WindowCompat.getInsetsController(window, view)
                    controller.isAppearanceLightStatusBars = isLightBarIcons
                    controller.isAppearanceLightNavigationBars = isLightBarIcons
                }
            }

            MinnaStudyTheme(
                themeMode = prefs.themeMode,
                systemDarkTheme = systemDark
            ) {
                MinnaStudyAppShell(viewModel = viewModel)
            }
        }
    }
}

@Composable
fun MinnaStudyAppShell(viewModel: StudyViewModel) {
    val navController = rememberNavController()
    val backStackEntry by navController.currentBackStackEntryAsState()
    val currentRoute = backStackEntry?.destination?.route ?: TopTab.Chapters.route
    val showTopChrome = topTabs.any { it.route == currentRoute }

    val homeState by viewModel.homeState.collectAsStateWithLifecycle()
    val allChapters by viewModel.allChapters.collectAsStateWithLifecycle()
    val prefs by viewModel.preferences.collectAsStateWithLifecycle()
    val bookmarks by viewModel.bookmarks.collectAsStateWithLifecycle()
    val searchQuery by viewModel.searchQuery.collectAsStateWithLifecycle()
    val searchResults by viewModel.searchResults.collectAsStateWithLifecycle()
    val patches by viewModel.patches.collectAsStateWithLifecycle()
    val bugReports by viewModel.bugReports.collectAsStateWithLifecycle()
    val patchStatus by viewModel.patchStatusMessage.collectAsStateWithLifecycle()
    val audioState by viewModel.audioState.collectAsStateWithLifecycle()

    BoxWithConstraints(modifier = Modifier.fillMaxSize()) {
        val useNavigationRail = maxWidth >= 600.dp

        Scaffold(
            contentWindowInsets = WindowInsets.safeDrawing,
            bottomBar = {
                if (showTopChrome && !useNavigationRail) {
                    NavigationBar {
                        topTabs.forEach { tab ->
                            val selected = currentRoute == tab.route
                            NavigationBarItem(
                                selected = selected,
                                onClick = {
                                    navController.navigate(tab.route) {
                                        popUpTo(navController.graph.findStartDestination().id) {
                                            saveState = true
                                        }
                                        launchSingleTop = true
                                        restoreState = true
                                    }
                                },
                                icon = {
                                    Icon(
                                        imageVector = if (selected) tab.selectedIcon else tab.unselectedIcon,
                                        contentDescription = tab.labelMm
                                    )
                                },
                                label = {
                                    Text(
                                        text = tab.labelMm,
                                        fontFamily = MyanmarFontFamily,
                                        maxLines = 1
                                    )
                                },
                                modifier = Modifier.testTag("nav_${tab.route}")
                            )
                        }
                    }
                }
            }
        ) { innerPadding ->
            Row(
                modifier = Modifier
                    .fillMaxSize()
                    .padding(innerPadding)
            ) {
                if (showTopChrome && useNavigationRail) {
                    NavigationRail {
                        topTabs.forEach { tab ->
                            val selected = currentRoute == tab.route
                            NavigationRailItem(
                                selected = selected,
                                onClick = {
                                    navController.navigate(tab.route) {
                                        popUpTo(navController.graph.findStartDestination().id) {
                                            saveState = true
                                        }
                                        launchSingleTop = true
                                        restoreState = true
                                    }
                                },
                                icon = {
                                    Icon(
                                        imageVector = if (selected) tab.selectedIcon else tab.unselectedIcon,
                                        contentDescription = tab.labelMm
                                    )
                                },
                                label = {
                                    Text(
                                        text = tab.labelMm,
                                        fontFamily = MyanmarFontFamily,
                                        maxLines = 1
                                    )
                                }
                            )
                        }
                    }
                }

                Box(modifier = Modifier.weight(1f).fillMaxSize()) {
                    NavHost(
                        navController = navController,
                        startDestination = TopTab.Chapters.route
                    ) {
                        composable(TopTab.Chapters.route) {
                            LaunchedEffect(Unit) {
                                viewModel.updateScreenContext("ChaptersHome", null)
                            }
                            HomeScreen(
                                homeState = homeState,
                                allChapters = allChapters,
                                preferences = prefs,
                                onToggleGlobalFurigana = { viewModel.setGlobalFurigana(!prefs.showFurigana) },
                                onToggleGlobalMyanmar = { viewModel.setGlobalMyanmar(!prefs.showMyanmar) },
                                onSelectThemeMode = viewModel::setThemeMode,
                                onOpenBook = { book -> navController.navigate("book/${book.name}") },
                                onOpenVocabularyStudy = { navController.navigate("vocab_study") },
                                onOpenGrammarStudy = { navController.navigate("grammar_study") },
                                onOpenKanjiStudy = { navController.navigate("kanji_study") }
                            )
                        }

                        composable(
                            route = "book/{bookPart}",
                            arguments = listOf(navArgument("bookPart") { type = NavType.StringType })
                        ) { entry ->
                            val bookArg = entry.arguments?.getString("bookPart")
                            val bookPart = runCatching {
                                if (bookArg != null) BookPart.valueOf(bookArg) else BookPart.MINNA_I
                            }.getOrDefault(BookPart.MINNA_I)

                            LaunchedEffect(bookPart) {
                                viewModel.updateScreenContext("BookChapters_${bookPart.name}", null)
                            }

                            BookChaptersScreen(
                                bookPart = bookPart,
                                chapters = allChapters,
                                progressMap = homeState.progressMap,
                                bookmarks = bookmarks,
                                onBack = { navController.popBackStack() },
                                onOpenChapter = { chNum -> navController.navigate("chapter/$chNum") },
                                onToggleChapterBookmark = { ch ->
                                    viewModel.toggleBookmark(
                                        id = "ch_${ch.chapterNumber}",
                                        itemType = "CHAPTER",
                                        chapterNumber = ch.chapterNumber,
                                        titleJp = "第${ch.chapterNumber}課: ${ch.titleJp}",
                                        subText = ch.jlptLevel.label,
                                        meaningMm = ch.titleMm
                                    )
                                }
                            )
                        }

                        composable("vocab_study") {
                            LaunchedEffect(Unit) {
                                viewModel.updateScreenContext("VocabularyStudy", null)
                            }
                            VocabularyStudyScreen(
                                chapters = allChapters,
                                preferences = prefs,
                                bookmarks = bookmarks,
                                onBack = { navController.popBackStack() },
                                onToggleGlobalFurigana = { viewModel.setGlobalFurigana(!prefs.showFurigana) },
                                onToggleGlobalMyanmar = { viewModel.setGlobalMyanmar(!prefs.showMyanmar) },
                                onSpeakVocab = { chNum, vocab ->
                                    viewModel.playAudio("vs_${chNum}_${vocab.id}", null, vocab.kana)
                                },
                                onToggleBookmark = { chNum, vocab ->
                                    viewModel.toggleBookmark(
                                        id = "vocab_${chNum}_${vocab.id}",
                                        itemType = "VOCAB",
                                        chapterNumber = chNum,
                                        titleJp = if (vocab.kanji.isNotBlank()) vocab.kanji else vocab.kana,
                                        subText = vocab.kana,
                                        meaningMm = vocab.meaningMm
                                    )
                                },
                                onOpenFullChapter = { chNum -> navController.navigate("chapter/$chNum") }
                            )
                        }

                        composable("grammar_study") {
                            LaunchedEffect(Unit) {
                                viewModel.updateScreenContext("GrammarStudy", null)
                            }
                            GrammarStudyScreen(
                                chapters = allChapters,
                                preferences = prefs,
                                bookmarks = bookmarks,
                                onBack = { navController.popBackStack() },
                                onToggleGlobalFurigana = { viewModel.setGlobalFurigana(!prefs.showFurigana) },
                                onToggleGlobalMyanmar = { viewModel.setGlobalMyanmar(!prefs.showMyanmar) },
                                onSpeakSentence = { id, jp -> viewModel.playAudio(id, null, jp) },
                                onToggleBookmark = { chNum, id, titleJp, sub, mm ->
                                    viewModel.toggleBookmark(id, "GRAMMAR", chNum, titleJp, sub, mm)
                                }
                            )
                        }

                        composable("kanji_study") {
                            LaunchedEffect(Unit) {
                                viewModel.updateScreenContext("KanjiStudy", null)
                            }
                            KanjiStudyScreen(
                                onBack = { navController.popBackStack() },
                                onSpeakJapanese = { id, jp -> viewModel.playAudio(id, null, jp) },
                                onOpenChapter = { chNum -> navController.navigate("chapter/$chNum") }
                            )
                        }

                        composable(TopTab.Search.route) {
                            LaunchedEffect(Unit) {
                                viewModel.updateScreenContext("OfflineSearch", null)
                            }
                            SearchScreen(
                                query = searchQuery,
                                results = searchResults,
                                onQueryChange = viewModel::updateSearchQuery,
                                onOpenChapter = { chNum -> navController.navigate("chapter/$chNum") }
                            )
                        }

                        composable(TopTab.Bookmarks.route) {
                            LaunchedEffect(Unit) {
                                viewModel.updateScreenContext("Bookmarks", null)
                            }
                            BookmarksScreen(
                                bookmarks = bookmarks,
                                onOpenChapter = { chNum -> navController.navigate("chapter/$chNum") },
                                onRemoveBookmark = viewModel::removeBookmark
                            )
                        }

                        composable(TopTab.Extras.route) {
                            LaunchedEffect(Unit) {
                                viewModel.updateScreenContext("ExtrasAndSettings", null)
                            }
                            ExtrasScreen(
                                chapters = allChapters,
                                patches = patches,
                                bugReports = bugReports,
                                preferences = prefs,
                                patchStatusMessage = patchStatus,
                                errorReportManager = viewModel.errorReportManager,
                                onApplyPatchJson = viewModel::applyPatch,
                                onRollbackPatch = viewModel::rollbackPatch,
                                onClearPatchStatus = viewModel::clearPatchStatus,
                                onSubmitBugReport = viewModel::submitBugReport,
                                onDeleteBugReport = viewModel::deleteBugReport,
                                onSetThemeMode = viewModel::setThemeMode,
                                onSetGlobalFurigana = viewModel::setGlobalFurigana,
                                onSetGlobalMyanmar = viewModel::setGlobalMyanmar,
                                onOpenChapter = { chNum -> navController.navigate("chapter/$chNum") }
                            )
                        }

                        composable(
                            route = "chapter/{chapterNumber}",
                            arguments = listOf(navArgument("chapterNumber") { type = NavType.IntType })
                        ) { entry ->
                            val chNum = entry.arguments?.getInt("chapterNumber") ?: 1
                            val chapter = allChapters.firstOrNull { it.chapterNumber == chNum }
                            val progress = homeState.progressMap[chNum]

                            LaunchedEffect(chNum, chapter?.version) {
                                viewModel.updateScreenContext(
                                    screenName = "ChapterDetail",
                                    chapterId = chNum,
                                    dataVersion = chapter?.version ?: "1.0.0"
                                )
                            }

                            if (chapter != null) {
                                ChapterDetailScreen(
                                    chapter = chapter,
                                    progress = progress,
                                    preferences = prefs,
                                    bookmarks = bookmarks,
                                    audioState = audioState,
                                    onBack = { navController.popBackStack() },
                                    onToggleGlobalFurigana = { viewModel.setGlobalFurigana(!prefs.showFurigana) },
                                    onToggleGlobalMyanmar = { viewModel.setGlobalMyanmar(!prefs.showMyanmar) },
                                    onToggleSectionDone = { sec -> viewModel.toggleSectionCompletion(chNum, sec) },
                                    onToggleBookmark = { id, type, titleJp, sub, mm ->
                                        viewModel.toggleBookmark(id, type, chNum, titleJp, sub, mm)
                                    },
                                    onPlayAudio = viewModel::playAudio,
                                    onPlayDialogue = viewModel::playDialogue,
                                    onReplayAudio = viewModel::replayAudio,
                                    onSpeedChange = viewModel::setPlaybackSpeed,
                                    onReportBug = { title, details ->
                                        viewModel.submitBugReport(title, details, chNum)
                                    }
                                )
                            }
                        }
                    }
                }
            }
        }
    }
}
