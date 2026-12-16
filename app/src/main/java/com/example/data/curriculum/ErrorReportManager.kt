package com.example.data.curriculum

import android.os.Build
import com.example.BuildConfig
import com.example.data.local.BugReportDao
import com.example.data.local.BugReportEntity
import kotlinx.coroutines.CoroutineScope
import kotlinx.coroutines.Dispatchers
import kotlinx.coroutines.SupervisorJob
import kotlinx.coroutines.launch
import java.io.PrintWriter
import java.io.StringWriter
import java.text.SimpleDateFormat
import java.util.Date
import java.util.Locale

class ErrorReportManager(private val bugReportDao: BugReportDao) {
    private val scope = CoroutineScope(SupervisorJob() + Dispatchers.IO)

    @Volatile
    var currentScreenName: String = "Home"

    @Volatile
    var currentChapterId: Int? = null

    @Volatile
    var currentDataVersion: String = "1.0.0"

    fun deviceSummary(): String {
        return "${Build.MANUFACTURER} ${Build.MODEL} (Android ${Build.VERSION.RELEASE}, SDK ${Build.VERSION.SDK_INT})"
    }

    fun installUncaughtHandler() {
        val previous = Thread.getDefaultUncaughtExceptionHandler()
        Thread.setDefaultUncaughtExceptionHandler { thread, throwable ->
            val sw = StringWriter()
            throwable.printStackTrace(PrintWriter(sw))
            val report = BugReportEntity(
                errorTitle = "Crash on ${thread.name}: ${throwable.javaClass.simpleName}",
                errorDetails = sw.toString().take(3500),
                appVersion = "${BuildConfig.VERSION_NAME} (${BuildConfig.VERSION_CODE})",
                dataVersion = currentDataVersion,
                chapterId = currentChapterId,
                screenName = currentScreenName,
                deviceInfo = deviceSummary()
            )
            runCatching {
                scope.launch { bugReportDao.insertReport(report) }
                Thread.sleep(150)
            }
            previous?.uncaughtException(thread, throwable)
        }
    }

    suspend fun logReport(
        title: String,
        details: String,
        chapterId: Int? = currentChapterId,
        screenName: String = currentScreenName
    ) {
        bugReportDao.insertReport(
            BugReportEntity(
                errorTitle = title.ifBlank { "User Bug Report" },
                errorDetails = details.ifBlank { "No additional notes provided." },
                appVersion = "${BuildConfig.VERSION_NAME} (${BuildConfig.VERSION_CODE})",
                dataVersion = currentDataVersion,
                chapterId = chapterId,
                screenName = screenName,
                deviceInfo = deviceSummary()
            )
        )
    }

    fun formatShareText(report: BugReportEntity): String {
        val dateStr = SimpleDateFormat("yyyy-MM-dd HH:mm:ss", Locale.US).format(Date(report.createdAt))
        return buildString {
            appendLine("=== MinnaStudy Bug Report ===")
            appendLine("Time: $dateStr")
            appendLine("App Version: ${report.appVersion}")
            appendLine("Data Version: ${report.dataVersion}")
            appendLine("Chapter ID: ${report.chapterId ?: "N/A"}")
            appendLine("Screen: ${report.screenName}")
            appendLine("Device: ${report.deviceInfo}")
            appendLine("Title: ${report.errorTitle}")
            appendLine("--- Details ---")
            appendLine(report.errorDetails)
        }
    }
}
