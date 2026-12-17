package com.example.ui.screens

import android.content.Intent
import androidx.activity.compose.rememberLauncherForActivityResult
import androidx.activity.result.contract.ActivityResultContracts
import androidx.compose.foundation.BorderStroke
import androidx.compose.foundation.layout.Arrangement
import androidx.compose.foundation.layout.Box
import androidx.compose.foundation.layout.Column
import androidx.compose.foundation.layout.ExperimentalLayoutApi
import androidx.compose.foundation.layout.FlowRow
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
import androidx.compose.foundation.shape.RoundedCornerShape
import androidx.compose.material.icons.Icons
import androidx.compose.material.icons.outlined.BugReport
import androidx.compose.material.icons.outlined.DeleteOutline
import androidx.compose.material.icons.outlined.FileOpen
import androidx.compose.material.icons.outlined.Restore
import androidx.compose.material.icons.outlined.Share
import androidx.compose.material.icons.outlined.SystemUpdateAlt
import androidx.compose.material.icons.outlined.WarningAmber
import androidx.compose.material3.AlertDialog
import androidx.compose.material3.Button
import androidx.compose.material3.Card
import androidx.compose.material3.CardDefaults
import androidx.compose.material3.FilterChip
import androidx.compose.material3.Icon
import androidx.compose.material3.IconButton
import androidx.compose.material3.MaterialTheme
import androidx.compose.material3.OutlinedButton
import androidx.compose.material3.OutlinedTextField
import androidx.compose.material3.ScrollableTabRow
import androidx.compose.material3.Surface
import androidx.compose.material3.Switch
import androidx.compose.material3.Tab
import androidx.compose.material3.Text
import androidx.compose.material3.TextButton
import androidx.compose.runtime.Composable
import androidx.compose.runtime.getValue
import androidx.compose.runtime.mutableIntStateOf
import androidx.compose.runtime.mutableStateOf
import androidx.compose.runtime.remember
import androidx.compose.runtime.setValue
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.platform.LocalContext
import androidx.compose.ui.platform.testTag
import androidx.compose.ui.text.font.FontWeight
import androidx.compose.ui.unit.dp
import androidx.compose.ui.unit.sp
import com.example.BuildConfig
import com.example.data.curriculum.ErrorReportManager
import com.example.data.curriculum.KanjiExtrasRepository
import com.example.data.local.AppThemeMode
import com.example.data.local.BugReportEntity
import com.example.data.local.ChapterPatchEntity
import com.example.data.local.StudyPreferences
import com.example.model.ChapterData
import com.example.model.KanjiGroupType
import com.example.ui.theme.JapaneseFontFamily
import com.example.ui.theme.MyanmarFontFamily

@Composable
fun ExtrasScreen(
    chapters: List<ChapterData>,
    patches: List<ChapterPatchEntity>,
    bugReports: List<BugReportEntity>,
    preferences: StudyPreferences,
    patchStatusMessage: String?,
    errorReportManager: ErrorReportManager,
    onApplyPatchJson: (String) -> Unit,
    onRollbackPatch: (Int) -> Unit,
    onClearPatchStatus: () -> Unit,
    onSubmitBugReport: (String, String, Int?) -> Unit,
    onDeleteBugReport: (Long) -> Unit,
    onSetThemeMode: (AppThemeMode) -> Unit,
    onSetGlobalFurigana: (Boolean) -> Unit,
    onSetGlobalMyanmar: (Boolean) -> Unit,
    onOpenChapter: (Int) -> Unit,
    modifier: Modifier = Modifier
) {
    var selectedTab by remember { mutableIntStateOf(0) }
    val tabs = listOf(
        "漢字 Kanji အုပ်စု",
        "လေ့လာနည်း Tips",
        "Patch & Settings",
        "Bug Report"
    )

    Box(modifier = modifier.fillMaxSize(), contentAlignment = Alignment.TopCenter) {
        Column(
            modifier = Modifier
                .fillMaxSize()
                .widthIn(max = 760.dp)
        ) {
            ScrollableTabRow(selectedTabIndex = selectedTab, edgePadding = 12.dp) {
                tabs.forEachIndexed { index, title ->
                    Tab(
                        selected = selectedTab == index,
                        onClick = { selectedTab = index },
                        text = { Text(title, fontFamily = MyanmarFontFamily) },
                        modifier = Modifier.testTag("extras_tab_$index")
                    )
                }
            }

            when (selectedTab) {
                0 -> KanjiGroupsTab(onOpenChapter = onOpenChapter)
                1 -> StudyTipsTab()
                2 -> PatchAndSettingsTab(
                    chapters = chapters,
                    patches = patches,
                    preferences = preferences,
                    patchStatusMessage = patchStatusMessage,
                    onApplyPatchJson = onApplyPatchJson,
                    onRollbackPatch = onRollbackPatch,
                    onClearPatchStatus = onClearPatchStatus,
                    onSetThemeMode = onSetThemeMode,
                    onSetGlobalFurigana = onSetGlobalFurigana,
                    onSetGlobalMyanmar = onSetGlobalMyanmar
                )
                3 -> BugReporterTab(
                    bugReports = bugReports,
                    errorReportManager = errorReportManager,
                    onSubmitBugReport = onSubmitBugReport,
                    onDeleteBugReport = onDeleteBugReport
                )
            }
        }
    }
}

@Composable
private fun KanjiGroupsTab(onOpenChapter: (Int) -> Unit) {
    var filterType by remember { mutableStateOf<KanjiGroupType?>(null) }
    val groups = remember(filterType) {
        if (filterType == null) KanjiExtrasRepository.kanjiGroups
        else KanjiExtrasRepository.kanjiGroups.filter { it.category == filterType }
    }

    LazyColumn(
        contentPadding = PaddingValues(16.dp),
        verticalArrangement = Arrangement.spacedBy(12.dp),
        modifier = Modifier.fillMaxSize()
    ) {
        item {
            Text(
                text = "Kanji တွဲမှတ်နည်း အုပ်စုများ",
                fontFamily = MyanmarFontFamily,
                style = MaterialTheme.typography.headlineSmall
            )
            Text(
                text = "မျိုးတူစု၊ ဆန့်ကျင်ဘက်နှင့် ရေးသားပုံဆင်တူ ခန်းဂျီးများကို စုစည်းပေးထားပါသည်။",
                fontFamily = MyanmarFontFamily,
                style = MaterialTheme.typography.bodyMedium,
                color = MaterialTheme.colorScheme.onSurfaceVariant
            )
            Spacer(modifier = Modifier.height(8.dp))
            Row(
                horizontalArrangement = Arrangement.spacedBy(6.dp),
                modifier = Modifier.fillMaxWidth()
            ) {
                FilterChip(
                    selected = filterType == null,
                    onClick = { filterType = null },
                    label = { Text("အားလုံး", fontFamily = MyanmarFontFamily) }
                )
                FilterChip(
                    selected = filterType == KanjiGroupType.SIMILAR_CATEGORY,
                    onClick = { filterType = KanjiGroupType.SIMILAR_CATEGORY },
                    label = { Text("မျိုးတူစု", fontFamily = MyanmarFontFamily) }
                )
                FilterChip(
                    selected = filterType == KanjiGroupType.ANTONYM,
                    onClick = { filterType = KanjiGroupType.ANTONYM },
                    label = { Text("ဆန့်ကျင်ဘက်", fontFamily = MyanmarFontFamily) }
                )
                FilterChip(
                    selected = filterType == KanjiGroupType.LOOK_ALIKE,
                    onClick = { filterType = KanjiGroupType.LOOK_ALIKE },
                    label = { Text("ပုံဆင်တူ", fontFamily = MyanmarFontFamily) }
                )
            }
        }

        items(groups, key = { it.id }) { group ->
            Card(
                colors = CardDefaults.cardColors(containerColor = MaterialTheme.colorScheme.surface),
                border = BorderStroke(1.dp, MaterialTheme.colorScheme.outlineVariant)
            ) {
                Column(modifier = Modifier.padding(14.dp)) {
                    Surface(
                        color = MaterialTheme.colorScheme.primaryContainer,
                        shape = RoundedCornerShape(6.dp)
                    ) {
                        Text(
                            text = "${group.category.titleMm} • ${group.category.badgeJp}",
                            fontFamily = MyanmarFontFamily,
                            style = MaterialTheme.typography.labelSmall,
                            color = MaterialTheme.colorScheme.onPrimaryContainer,
                            modifier = Modifier.padding(horizontal = 8.dp, vertical = 3.dp)
                        )
                    }
                    Spacer(modifier = Modifier.height(6.dp))
                    Text(
                        text = group.titleMm,
                        fontFamily = MyanmarFontFamily,
                        style = MaterialTheme.typography.titleMedium
                    )
                    Text(
                        text = group.descriptionMm,
                        fontFamily = MyanmarFontFamily,
                        style = MaterialTheme.typography.bodyMedium,
                        color = MaterialTheme.colorScheme.onSurfaceVariant
                    )
                    Spacer(modifier = Modifier.height(8.dp))
                    group.items.forEach { item ->
                        Surface(
                            color = MaterialTheme.colorScheme.surfaceVariant.copy(alpha = 0.45f),
                            shape = RoundedCornerShape(10.dp),
                            modifier = Modifier
                                .fillMaxWidth()
                                .padding(vertical = 3.dp)
                        ) {
                            Column(modifier = Modifier.padding(10.dp)) {
                                Row(
                                    modifier = Modifier.fillMaxWidth(),
                                    horizontalArrangement = Arrangement.SpaceBetween,
                                    verticalAlignment = Alignment.CenterVertically
                                ) {
                                    Text(
                                        text = item.kanji,
                                        fontFamily = JapaneseFontFamily,
                                        fontSize = 18.sp,
                                        fontWeight = FontWeight.Bold
                                    )
                                    Text(
                                        text = item.kana,
                                        fontFamily = JapaneseFontFamily,
                                        style = MaterialTheme.typography.bodyMedium,
                                        color = MaterialTheme.colorScheme.primary
                                    )
                                }
                                Text(
                                    text = item.meaningMm,
                                    fontFamily = MyanmarFontFamily,
                                    style = MaterialTheme.typography.bodyMedium
                                )
                                if (item.hintMm.isNotBlank()) {
                                    Text(
                                        text = item.hintMm,
                                        fontFamily = MyanmarFontFamily,
                                        style = MaterialTheme.typography.bodyMedium,
                                        fontSize = 12.sp,
                                        color = MaterialTheme.colorScheme.onSurfaceVariant
                                    )
                                }
                            }
                        }
                    }
                    if (group.relatedChapters.isNotEmpty()) {
                        Spacer(modifier = Modifier.height(6.dp))
                        Row(horizontalArrangement = Arrangement.spacedBy(6.dp)) {
                            group.relatedChapters.take(4).forEach { chNum ->
                                OutlinedButton(onClick = { onOpenChapter(chNum) }) {
                                    Text("Ch $chNum")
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
private fun StudyTipsTab() {
    LazyColumn(
        contentPadding = PaddingValues(16.dp),
        verticalArrangement = Arrangement.spacedBy(12.dp),
        modifier = Modifier.fillMaxSize()
    ) {
        item {
            Text(
                text = "ကိုယ်တိုင်လေ့လာနည်းနှင့် ဆရာ့မှတ်စုများ",
                fontFamily = MyanmarFontFamily,
                style = MaterialTheme.typography.headlineSmall
            )
        }
        items(KanjiExtrasRepository.studyGuideTips, key = { it.id }) { tip ->
            Card(
                colors = CardDefaults.cardColors(containerColor = MaterialTheme.colorScheme.surface),
                border = BorderStroke(1.dp, MaterialTheme.colorScheme.outlineVariant)
            ) {
                Column(modifier = Modifier.padding(14.dp)) {
                    Surface(
                        color = MaterialTheme.colorScheme.secondaryContainer,
                        shape = RoundedCornerShape(6.dp)
                    ) {
                        Text(
                            text = tip.categoryMm,
                            fontFamily = MyanmarFontFamily,
                            style = MaterialTheme.typography.labelSmall,
                            modifier = Modifier.padding(horizontal = 8.dp, vertical = 2.dp)
                        )
                    }
                    Spacer(modifier = Modifier.height(6.dp))
                    Text(
                        text = tip.titleMm,
                        fontFamily = MyanmarFontFamily,
                        style = MaterialTheme.typography.titleMedium
                    )
                    Spacer(modifier = Modifier.height(6.dp))
                    Text(
                        text = tip.bodyMm,
                        fontFamily = MyanmarFontFamily,
                        style = MaterialTheme.typography.bodyLarge
                    )
                    if (tip.warningMm.isNotBlank()) {
                        Spacer(modifier = Modifier.height(8.dp))
                        Surface(
                            color = MaterialTheme.colorScheme.secondaryContainer.copy(alpha = 0.55f),
                            shape = RoundedCornerShape(10.dp),
                            modifier = Modifier.fillMaxWidth()
                        ) {
                            Row(modifier = Modifier.padding(10.dp)) {
                                Icon(
                                    imageVector = Icons.Outlined.WarningAmber,
                                    contentDescription = null,
                                    tint = MaterialTheme.colorScheme.secondary,
                                    modifier = Modifier.size(18.dp)
                                )
                                Spacer(modifier = Modifier.width(8.dp))
                                Text(
                                    text = tip.warningMm,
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
}

@OptIn(ExperimentalLayoutApi::class)
@Composable
private fun PatchAndSettingsTab(
    chapters: List<ChapterData>,
    patches: List<ChapterPatchEntity>,
    preferences: StudyPreferences,
    patchStatusMessage: String?,
    onApplyPatchJson: (String) -> Unit,
    onRollbackPatch: (Int) -> Unit,
    onClearPatchStatus: () -> Unit,
    onSetThemeMode: (AppThemeMode) -> Unit,
    onSetGlobalFurigana: (Boolean) -> Unit,
    onSetGlobalMyanmar: (Boolean) -> Unit
) {
    val context = LocalContext.current
    var showPasteDialog by remember { mutableStateOf(false) }

    val filePickerLauncher = rememberLauncherForActivityResult(
        contract = ActivityResultContracts.OpenDocument()
    ) { uri ->
        if (uri != null) {
            runCatching {
                context.contentResolver.openInputStream(uri)?.bufferedReader()?.use { it.readText() }
            }.getOrNull()?.let { json ->
                onApplyPatchJson(json)
            }
        }
    }

    LazyColumn(
        contentPadding = PaddingValues(16.dp),
        verticalArrangement = Arrangement.spacedBy(12.dp),
        modifier = Modifier.fillMaxSize()
    ) {
        item {
            Card(
                colors = CardDefaults.cardColors(containerColor = MaterialTheme.colorScheme.surface),
                border = BorderStroke(1.dp, MaterialTheme.colorScheme.outlineVariant)
            ) {
                Column(modifier = Modifier.padding(14.dp)) {
                    Text(
                        text = "အပြင်အဆင်နှင့် စာဖတ်စနစ် (Preferences)",
                        fontFamily = MyanmarFontFamily,
                        style = MaterialTheme.typography.titleMedium
                    )
                    Spacer(modifier = Modifier.height(10.dp))
                    Row(
                        modifier = Modifier.fillMaxWidth(),
                        horizontalArrangement = Arrangement.SpaceBetween,
                        verticalAlignment = Alignment.CenterVertically
                    ) {
                        Text("Furigana မူလဖွင့်ထားမည်", fontFamily = MyanmarFontFamily)
                        Switch(
                            checked = preferences.showFurigana,
                            onCheckedChange = onSetGlobalFurigana
                        )
                    }
                    Row(
                        modifier = Modifier.fillMaxWidth(),
                        horizontalArrangement = Arrangement.SpaceBetween,
                        verticalAlignment = Alignment.CenterVertically
                    ) {
                        Text("မြန်မာဘာသာ မူလဖွင့်ထားမည်", fontFamily = MyanmarFontFamily)
                        Switch(
                            checked = preferences.showMyanmar,
                            onCheckedChange = onSetGlobalMyanmar
                        )
                    }
                    Spacer(modifier = Modifier.height(6.dp))
                    Text("Theme ရွေးချယ်မှု", fontFamily = MyanmarFontFamily, style = MaterialTheme.typography.labelLarge)
                    Spacer(modifier = Modifier.height(6.dp))
                    FlowRow(
                        horizontalArrangement = Arrangement.spacedBy(8.dp),
                        verticalArrangement = Arrangement.spacedBy(4.dp)
                    ) {
                        AppThemeMode.entries.forEach { mode ->
                            FilterChip(
                                selected = preferences.themeMode == mode,
                                onClick = { onSetThemeMode(mode) },
                                label = { Text(mode.labelShort) },
                                modifier = Modifier.testTag("settings_theme_${mode.name.lowercase()}")
                            )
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
                Column(modifier = Modifier.padding(14.dp)) {
                    Row(verticalAlignment = Alignment.CenterVertically) {
                        Icon(Icons.Outlined.SystemUpdateAlt, contentDescription = null, tint = MaterialTheme.colorScheme.primary)
                        Spacer(modifier = Modifier.width(8.dp))
                        Text(
                            text = "Chapter Data Patch & Rollback Center",
                            style = MaterialTheme.typography.titleMedium
                        )
                    }
                    Spacer(modifier = Modifier.height(6.dp))
                    Text(
                        text = "App Version: ${BuildConfig.VERSION_NAME} • Bundled Curriculum: ${chapters.size} ခန်း (v1.0.0)\n" +
                            "App ကို Uninstall လုပ်စရာမလိုဘဲ အခန်းအလိုက် JSON Patch ဖိုင်များကို စိတ်ချစွာ Update / Rollback ပြုလုပ်နိုင်ပါသည်။",
                        fontFamily = MyanmarFontFamily,
                        style = MaterialTheme.typography.bodyMedium,
                        color = MaterialTheme.colorScheme.onSurfaceVariant
                    )
                    Spacer(modifier = Modifier.height(10.dp))
                    Row(horizontalArrangement = Arrangement.spacedBy(8.dp)) {
                        Button(
                            onClick = { filePickerLauncher.launch(arrayOf("application/json", "text/plain")) },
                            modifier = Modifier.testTag("pick_patch_file_btn")
                        ) {
                            Icon(Icons.Outlined.FileOpen, contentDescription = null, modifier = Modifier.size(18.dp))
                            Spacer(modifier = Modifier.width(6.dp))
                            Text("JSON File ဖွင့်မည်", fontFamily = MyanmarFontFamily)
                        }
                        OutlinedButton(
                            onClick = { showPasteDialog = true },
                            modifier = Modifier.testTag("paste_patch_json_btn")
                        ) {
                            Text("JSON ထည့်မည်", fontFamily = MyanmarFontFamily)
                        }
                    }

                    if (!patchStatusMessage.isNullOrBlank()) {
                        Spacer(modifier = Modifier.height(10.dp))
                        Surface(
                            color = MaterialTheme.colorScheme.primaryContainer,
                            shape = RoundedCornerShape(10.dp),
                            modifier = Modifier.fillMaxWidth()
                        ) {
                            Row(
                                modifier = Modifier.padding(10.dp),
                                horizontalArrangement = Arrangement.SpaceBetween,
                                verticalAlignment = Alignment.CenterVertically
                            ) {
                                Text(
                                    text = patchStatusMessage,
                                    fontFamily = MyanmarFontFamily,
                                    modifier = Modifier.weight(1f)
                                )
                                TextButton(onClick = onClearPatchStatus) {
                                    Text("OK")
                                }
                            }
                        }
                    }
                }
            }
        }

        if (patches.isNotEmpty()) {
            item {
                Text(
                    text = "Active Chapter Patches (${patches.size})",
                    style = MaterialTheme.typography.titleMedium
                )
            }
            items(patches, key = { it.chapterNumber }) { patch ->
                Card(
                    colors = CardDefaults.cardColors(containerColor = MaterialTheme.colorScheme.surface),
                    border = BorderStroke(1.dp, MaterialTheme.colorScheme.outlineVariant)
                ) {
                    Row(
                        modifier = Modifier
                            .fillMaxWidth()
                            .padding(14.dp),
                        horizontalArrangement = Arrangement.SpaceBetween,
                        verticalAlignment = Alignment.CenterVertically
                    ) {
                        Column(modifier = Modifier.weight(1f)) {
                            Text(
                                text = "Chapter ${patch.chapterNumber} • Patch v${patch.patchVersion}",
                                style = MaterialTheme.typography.titleMedium
                            )
                            Text(
                                text = "Rollback protection active",
                                style = MaterialTheme.typography.bodyMedium,
                                color = MaterialTheme.colorScheme.tertiary
                            )
                        }
                        OutlinedButton(onClick = { onRollbackPatch(patch.chapterNumber) }) {
                            Icon(Icons.Outlined.Restore, contentDescription = null, modifier = Modifier.size(18.dp))
                            Spacer(modifier = Modifier.width(6.dp))
                            Text("Rollback")
                        }
                    }
                }
            }
        }
    }

    if (showPasteDialog) {
        var jsonInput by remember { mutableStateOf("") }
        AlertDialog(
            onDismissRequest = { showPasteDialog = false },
            title = { Text("Chapter Patch JSON ထည့်သွင်းရန်", fontFamily = MyanmarFontFamily) },
            text = {
                OutlinedTextField(
                    value = jsonInput,
                    onValueChange = { jsonInput = it },
                    label = { Text("ChapterData JSON") },
                    minLines = 5,
                    modifier = Modifier.fillMaxWidth()
                )
            },
            confirmButton = {
                Button(
                    onClick = {
                        onApplyPatchJson(jsonInput)
                        showPasteDialog = false
                    },
                    enabled = jsonInput.isNotBlank()
                ) {
                    Text("Apply Patch")
                }
            },
            dismissButton = {
                TextButton(onClick = { showPasteDialog = false }) {
                    Text("Cancel")
                }
            }
        )
    }
}

@Composable
private fun BugReporterTab(
    bugReports: List<BugReportEntity>,
    errorReportManager: ErrorReportManager,
    onSubmitBugReport: (String, String, Int?) -> Unit,
    onDeleteBugReport: (Long) -> Unit
) {
    val context = LocalContext.current
    var title by remember { mutableStateOf("") }
    var details by remember { mutableStateOf("") }
    var chapterText by remember { mutableStateOf("") }

    LazyColumn(
        contentPadding = PaddingValues(16.dp),
        verticalArrangement = Arrangement.spacedBy(12.dp),
        modifier = Modifier.fillMaxSize()
    ) {
        item {
            Card(
                colors = CardDefaults.cardColors(containerColor = MaterialTheme.colorScheme.surface),
                border = BorderStroke(1.dp, MaterialTheme.colorScheme.outlineVariant)
            ) {
                Column(
                    modifier = Modifier.padding(14.dp),
                    verticalArrangement = Arrangement.spacedBy(10.dp)
                ) {
                    Row(verticalAlignment = Alignment.CenterVertically) {
                        Icon(Icons.Outlined.BugReport, contentDescription = null, tint = MaterialTheme.colorScheme.secondary)
                        Spacer(modifier = Modifier.width(8.dp))
                        Text(
                            text = "Bug & Content Error Reporter",
                            style = MaterialTheme.typography.titleMedium
                        )
                    }
                    Text(
                        text = "App Version (${BuildConfig.VERSION_NAME}), Data Version, Chapter ID, Screen Name နှင့် စက်အချက်အလက် (${errorReportManager.deviceSummary()}) ကို အလိုအလျောက် ပူးတွဲပေးပါမည်။",
                        fontFamily = MyanmarFontFamily,
                        style = MaterialTheme.typography.bodyMedium,
                        color = MaterialTheme.colorScheme.onSurfaceVariant
                    )
                    OutlinedTextField(
                        value = title,
                        onValueChange = { title = it },
                        label = { Text("အကြောင်းအရာ ခေါင်းစဉ်", fontFamily = MyanmarFontFamily) },
                        singleLine = true,
                        modifier = Modifier.fillMaxWidth().testTag("bug_title_input")
                    )
                    OutlinedTextField(
                        value = chapterText,
                        onValueChange = { chapterText = it.filter { ch -> ch.isDigit() } },
                        label = { Text("Chapter ID (Optional 1–50)") },
                        singleLine = true,
                        modifier = Modifier.fillMaxWidth()
                    )
                    OutlinedTextField(
                        value = details,
                        onValueChange = { details = it },
                        label = { Text("အသေးစိတ် ရှင်းလင်းချက်", fontFamily = MyanmarFontFamily) },
                        minLines = 3,
                        modifier = Modifier.fillMaxWidth().testTag("bug_details_input")
                    )
                    Button(
                        onClick = {
                            onSubmitBugReport(
                                title,
                                details,
                                chapterText.toIntOrNull()
                            )
                            title = ""
                            details = ""
                            chapterText = ""
                        },
                        enabled = details.isNotBlank(),
                        modifier = Modifier.testTag("submit_bug_report_btn")
                    ) {
                        Text("Report မှတ်တမ်းသိမ်းမည်", fontFamily = MyanmarFontFamily)
                    }
                }
            }
        }

        if (bugReports.isNotEmpty()) {
            item {
                Text(
                    text = "Saved Diagnostics & Reports (${bugReports.size})",
                    style = MaterialTheme.typography.titleMedium
                )
            }
            items(bugReports, key = { it.id }) { report ->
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
                            Text(
                                text = report.errorTitle,
                                style = MaterialTheme.typography.titleMedium,
                                modifier = Modifier.weight(1f)
                            )
                            Row {
                                IconButton(
                                    onClick = {
                                        val shareText = errorReportManager.formatShareText(report)
                                        val intent = Intent(Intent.ACTION_SEND).apply {
                                            type = "text/plain"
                                            putExtra(Intent.EXTRA_SUBJECT, report.errorTitle)
                                            putExtra(Intent.EXTRA_TEXT, shareText)
                                        }
                                        context.startActivity(Intent.createChooser(intent, "Send Bug Report"))
                                    }
                                ) {
                                    Icon(Icons.Outlined.Share, contentDescription = "Share bug report")
                                }
                                IconButton(onClick = { onDeleteBugReport(report.id) }) {
                                    Icon(Icons.Outlined.DeleteOutline, contentDescription = "Delete report")
                                }
                            }
                        }
                        Text(
                            text = "App: ${report.appVersion} • Data: ${report.dataVersion} • Ch: ${report.chapterId ?: "-"} • ${report.screenName}",
                            style = MaterialTheme.typography.labelSmall,
                            color = MaterialTheme.colorScheme.primary
                        )
                        Spacer(modifier = Modifier.height(4.dp))
                        Text(
                            text = report.errorDetails,
                            style = MaterialTheme.typography.bodyMedium,
                            color = MaterialTheme.colorScheme.onSurfaceVariant
                        )
                    }
                }
            }
        }
    }
}
