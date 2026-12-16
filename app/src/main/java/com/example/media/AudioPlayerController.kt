package com.example.media

import android.content.Context
import android.media.MediaPlayer
import android.speech.tts.TextToSpeech
import android.speech.tts.UtteranceProgressListener
import kotlinx.coroutines.flow.MutableStateFlow
import kotlinx.coroutines.flow.StateFlow
import kotlinx.coroutines.flow.asStateFlow
import java.util.Locale

enum class AudioPlaybackStatus {
    IDLE,
    PLAYING_ASSET,
    PLAYING_TTS_FALLBACK,
    PAUSED,
    ASSET_MISSING_READY
}

data class AudioUiState(
    val activeSlotId: String? = null,
    val status: AudioPlaybackStatus = AudioPlaybackStatus.IDLE,
    val speed: Float = 1.0f,
    val statusMessageMm: String = "အသံဖိုင် နားထောင်ရန် အသင့်ဖြစ်ပါပြီ"
)

class AudioPlayerController(private val context: Context) {
    private val _state = MutableStateFlow(AudioUiState())
    val state: StateFlow<AudioUiState> = _state.asStateFlow()

    private var mediaPlayer: MediaPlayer? = null
    private var tts: TextToSpeech? = null
    private var ttsReady = false
    private var lastTextToSpeak: String = ""
    private var lastSlotId: String? = null
    private var lastRawName: String? = null

    init {
        runCatching {
            tts = TextToSpeech(context.applicationContext) { status ->
                if (status == TextToSpeech.SUCCESS) {
                    val res = tts?.setLanguage(Locale.JAPAN)
                    ttsReady = res != TextToSpeech.LANG_MISSING_DATA &&
                        res != TextToSpeech.LANG_NOT_SUPPORTED
                    tts?.setOnUtteranceProgressListener(object : UtteranceProgressListener() {
                        override fun onStart(utteranceId: String?) {}
                        override fun onDone(utteranceId: String?) {
                            _state.value = _state.value.copy(
                                status = AudioPlaybackStatus.IDLE,
                                statusMessageMm = "ဖတ်ပြမှု ပြီးဆုံးပါပြီ (ထပ်မံနားထောင်ရန် Replay နှိပ်ပါ)"
                            )
                        }

                        @Deprecated("Deprecated in Java")
                        override fun onError(utteranceId: String?) {
                            _state.value = _state.value.copy(
                                status = AudioPlaybackStatus.ASSET_MISSING_READY,
                                statusMessageMm = "မူရင်းအသံဖိုင် မထည့်သွင်းရသေးပါ (စက်တွင်း TTS မရနိုင်ပါ)"
                            )
                        }
                    })
                }
            }
        }
    }

    fun playOrPause(
        slotId: String,
        rawAssetName: String?,
        fallbackJapaneseText: String,
        speed: Float
    ) {
        val current = _state.value
        if (current.activeSlotId == slotId && current.status == AudioPlaybackStatus.PLAYING_ASSET) {
            mediaPlayer?.pause()
            _state.value = current.copy(
                status = AudioPlaybackStatus.PAUSED,
                statusMessageMm = "ခေတ္တရပ်ထားပါသည်"
            )
            return
        }
        if (current.activeSlotId == slotId && current.status == AudioPlaybackStatus.PAUSED) {
            mediaPlayer?.start()
            _state.value = current.copy(
                status = AudioPlaybackStatus.PLAYING_ASSET,
                statusMessageMm = "မူရင်းအသံဖိုင် ဖွင့်နေပါသည် (${speed}x)"
            )
            return
        }
        if (current.activeSlotId == slotId && current.status == AudioPlaybackStatus.PLAYING_TTS_FALLBACK) {
            stop()
            return
        }

        startNewPlayback(slotId, rawAssetName, fallbackJapaneseText, speed)
    }

    fun replay(speed: Float) {
        val slotId = lastSlotId ?: return
        stop()
        startNewPlayback(slotId, lastRawName, lastTextToSpeak, speed)
    }

    fun setSpeed(speed: Float) {
        _state.value = _state.value.copy(speed = speed)
        runCatching {
            mediaPlayer?.let { mp ->
                if (mp.isPlaying) {
                    mp.playbackParams = mp.playbackParams.setSpeed(speed)
                }
            }
            tts?.setSpeechRate(speed)
        }
    }

    private fun startNewPlayback(
        slotId: String,
        rawAssetName: String?,
        fallbackJapaneseText: String,
        speed: Float
    ) {
        stopMediaOnly()
        lastSlotId = slotId
        lastRawName = rawAssetName
        lastTextToSpeak = fallbackJapaneseText

        val rawResId = if (!rawAssetName.isNullOrBlank()) {
            context.resources.getIdentifier(rawAssetName, "raw", context.packageName)
        } else {
            0
        }

        if (rawResId != 0) {
            runCatching {
                val mp = MediaPlayer.create(context, rawResId)
                if (mp != null) {
                    mediaPlayer = mp
                    mp.playbackParams = mp.playbackParams.setSpeed(speed)
                    mp.setOnCompletionListener {
                        _state.value = _state.value.copy(
                            status = AudioPlaybackStatus.IDLE,
                            statusMessageMm = "အသံဖိုင် ဖွင့်ခြင်း ပြီးဆုံးပါပြီ"
                        )
                    }
                    mp.start()
                    _state.value = AudioUiState(
                        activeSlotId = slotId,
                        status = AudioPlaybackStatus.PLAYING_ASSET,
                        speed = speed,
                        statusMessageMm = "မူရင်းအသံဖိုင် ဖွင့်နေပါသည် (${speed}x)"
                    )
                    return
                }
            }
        }

        // Clean fallback: use device offline Japanese TTS if available, else show non-crashing status
        if (ttsReady && fallbackJapaneseText.isNotBlank()) {
            tts?.setSpeechRate(speed)
            tts?.speak(fallbackJapaneseText, TextToSpeech.QUEUE_FLUSH, null, slotId)
            _state.value = AudioUiState(
                activeSlotId = slotId,
                status = AudioPlaybackStatus.PLAYING_TTS_FALLBACK,
                speed = speed,
                statusMessageMm = "မူရင်း MP3 မထည့်သွင်းရသေးသဖြင့် Offline ဂျပန်အသံထွက်ဖြင့် ဖတ်ပြနေပါသည် (${speed}x)"
            )
        } else {
            _state.value = AudioUiState(
                activeSlotId = slotId,
                status = AudioPlaybackStatus.ASSET_MISSING_READY,
                speed = speed,
                statusMessageMm = "အသံဖိုင် Slot ($slotId) — MP3 ဖိုင် မထည့်သွင်းရသေးပါ (Audio Pack ထည့်သွင်းပြီးပါက ဤနေရာတွင် တိုက်ရိုက်နားထောင်နိုင်ပါမည်)"
            )
        }
    }

    fun stop() {
        stopMediaOnly()
        _state.value = _state.value.copy(
            status = AudioPlaybackStatus.IDLE,
            statusMessageMm = "ရပ်နားထားပါသည်"
        )
    }

    private fun stopMediaOnly() {
        runCatching {
            mediaPlayer?.stop()
            mediaPlayer?.release()
        }
        mediaPlayer = null
        runCatching { tts?.stop() }
    }

    fun release() {
        stopMediaOnly()
        runCatching { tts?.shutdown() }
        tts = null
    }
}
