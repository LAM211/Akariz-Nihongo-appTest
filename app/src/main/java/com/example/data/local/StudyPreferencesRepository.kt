package com.example.data.local

import android.content.Context
import androidx.datastore.core.DataStore
import androidx.datastore.preferences.core.Preferences
import androidx.datastore.preferences.core.booleanPreferencesKey
import androidx.datastore.preferences.core.edit
import androidx.datastore.preferences.core.floatPreferencesKey
import androidx.datastore.preferences.core.stringPreferencesKey
import androidx.datastore.preferences.preferencesDataStore
import kotlinx.coroutines.flow.Flow
import kotlinx.coroutines.flow.map

private val Context.studyDataStore: DataStore<Preferences> by preferencesDataStore(name = "minna_study_prefs")

enum class AppThemeMode(val labelMm: String, val labelShort: String) {
    SYSTEM("စက်အတိုင်း", "System"),
    LIGHT("အလင်း", "Light"),
    DARK("အမှောင်", "Dark"),
    SEPIA("Sepia စာဖတ်", "Sepia")
}

data class StudyPreferences(
    val showFurigana: Boolean = true,
    val showMyanmar: Boolean = true,
    val playbackSpeed: Float = 1.0f,
    val themeMode: AppThemeMode = AppThemeMode.SYSTEM
)

class StudyPreferencesRepository(private val context: Context) {
    private object Keys {
        val SHOW_FURIGANA = booleanPreferencesKey("show_furigana")
        val SHOW_MYANMAR = booleanPreferencesKey("show_myanmar")
        val PLAYBACK_SPEED = floatPreferencesKey("playback_speed")
        val DARK_MODE_SET = booleanPreferencesKey("dark_mode_set")
        val DARK_MODE_VALUE = booleanPreferencesKey("dark_mode_value")
        val APP_THEME_MODE = stringPreferencesKey("app_theme_mode")
    }

    val preferencesFlow: Flow<StudyPreferences> = context.studyDataStore.data.map { prefs ->
        val storedTheme = prefs[Keys.APP_THEME_MODE]?.let { raw ->
            runCatching { AppThemeMode.valueOf(raw) }.getOrNull()
        }
        val resolvedTheme = storedTheme ?: when {
            prefs[Keys.DARK_MODE_SET] != true -> AppThemeMode.SYSTEM
            prefs[Keys.DARK_MODE_VALUE] == true -> AppThemeMode.DARK
            else -> AppThemeMode.LIGHT
        }
        StudyPreferences(
            showFurigana = prefs[Keys.SHOW_FURIGANA] ?: true,
            showMyanmar = prefs[Keys.SHOW_MYANMAR] ?: true,
            playbackSpeed = prefs[Keys.PLAYBACK_SPEED] ?: 1.0f,
            themeMode = resolvedTheme
        )
    }

    suspend fun setShowFurigana(show: Boolean) {
        context.studyDataStore.edit { it[Keys.SHOW_FURIGANA] = show }
    }

    suspend fun setShowMyanmar(show: Boolean) {
        context.studyDataStore.edit { it[Keys.SHOW_MYANMAR] = show }
    }

    suspend fun setPlaybackSpeed(speed: Float) {
        context.studyDataStore.edit { it[Keys.PLAYBACK_SPEED] = speed }
    }

    suspend fun setThemeMode(mode: AppThemeMode) {
        context.studyDataStore.edit { prefs ->
            prefs[Keys.APP_THEME_MODE] = mode.name
            when (mode) {
                AppThemeMode.SYSTEM -> prefs[Keys.DARK_MODE_SET] = false
                AppThemeMode.DARK -> {
                    prefs[Keys.DARK_MODE_SET] = true
                    prefs[Keys.DARK_MODE_VALUE] = true
                }
                AppThemeMode.LIGHT, AppThemeMode.SEPIA -> {
                    prefs[Keys.DARK_MODE_SET] = true
                    prefs[Keys.DARK_MODE_VALUE] = false
                }
            }
        }
    }
}
