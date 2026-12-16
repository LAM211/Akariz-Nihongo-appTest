package com.example.data.local

import android.content.Context
import androidx.datastore.core.DataStore
import androidx.datastore.preferences.core.Preferences
import androidx.datastore.preferences.core.booleanPreferencesKey
import androidx.datastore.preferences.core.edit
import androidx.datastore.preferences.core.floatPreferencesKey
import androidx.datastore.preferences.preferencesDataStore
import kotlinx.coroutines.flow.Flow
import kotlinx.coroutines.flow.map

private val Context.studyDataStore: DataStore<Preferences> by preferencesDataStore(name = "minna_study_prefs")

data class StudyPreferences(
    val showFurigana: Boolean = true,
    val showMyanmar: Boolean = true,
    val playbackSpeed: Float = 1.0f,
    val darkModeOverride: Boolean? = null
)

class StudyPreferencesRepository(private val context: Context) {
    private object Keys {
        val SHOW_FURIGANA = booleanPreferencesKey("show_furigana")
        val SHOW_MYANMAR = booleanPreferencesKey("show_myanmar")
        val PLAYBACK_SPEED = floatPreferencesKey("playback_speed")
        val DARK_MODE_SET = booleanPreferencesKey("dark_mode_set")
        val DARK_MODE_VALUE = booleanPreferencesKey("dark_mode_value")
    }

    val preferencesFlow: Flow<StudyPreferences> = context.studyDataStore.data.map { prefs ->
        val darkOverride = if (prefs[Keys.DARK_MODE_SET] == true) {
            prefs[Keys.DARK_MODE_VALUE] ?: false
        } else {
            null
        }
        StudyPreferences(
            showFurigana = prefs[Keys.SHOW_FURIGANA] ?: true,
            showMyanmar = prefs[Keys.SHOW_MYANMAR] ?: true,
            playbackSpeed = prefs[Keys.PLAYBACK_SPEED] ?: 1.0f,
            darkModeOverride = darkOverride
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

    suspend fun setDarkModeOverride(dark: Boolean?) {
        context.studyDataStore.edit { prefs ->
            if (dark == null) {
                prefs[Keys.DARK_MODE_SET] = false
            } else {
                prefs[Keys.DARK_MODE_SET] = true
                prefs[Keys.DARK_MODE_VALUE] = dark
            }
        }
    }
}
