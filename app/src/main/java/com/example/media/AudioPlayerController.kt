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
    val ttsAvailable: Boolean = false,
    val activeDialogueLineIndex: Int? = null,
    val statusMessageMm: String = "အသံဖိုင် နားထောင်ရန် Play ကို နှိပ်ပါ"
)

class AudioPlayerController(private val context: Context) {
    private val _state = MutableStateFlow(AudioUiState())
    val state: StateFlow<AudioUiState> = _state.asStateFlow()

    private var mediaPlayer: MediaPlayer? = null
    private var tts: TextToSpeech? = null
    private var ttsReady = false
    private var lastTextToSpeak: String = ""
    private var lastDialogueLines: List<Pair<String, String>> = emptyList()
    private var currentDialogueIdx: Int = 0
    private var lastSlotId: String? = null
    private var lastRawName: String? = null
    private var currentPlaybackSpeed: Float = 1.0f

    init {
        initTts()
    }

    fun refreshTtsAvailability() {
        if (!ttsReady) {
            runCatching { tts?.shutdown() }
            initTts()
        }
    }

    private fun initTts() {
        runCatching {
            tts = TextToSpeech(context.applicationContext) { status ->
                if (status == TextToSpeech.SUCCESS) {
                    val res = tts?.setLanguage(Locale.JAPAN)
                    val available = res != TextToSpeech.LANG_MISSING_DATA &&
                        res != TextToSpeech.LANG_NOT_SUPPORTED
                    ttsReady = available
                    _state.value = _state.value.copy(ttsAvailable = available)
                    tts?.setOnUtteranceProgressListener(object : UtteranceProgressListener() {
                        override fun onStart(utteranceId: String?) {}

                        override fun onDone(utteranceId: String?) {
                            if (lastDialogueLines.isNotEmpty() &&
                                _state.value.status == AudioPlaybackStatus.PLAYING_TTS_FALLBACK &&
                                utteranceId?.startsWith("dlg_") == true
                            ) {
                                val nextIdx = currentDialogueIdx + 1
                                if (nextIdx < lastDialogueLines.size) {
                                    currentDialogueIdx = nextIdx
                                    speakDialogueLine(nextIdx, currentPlaybackSpeed)
                                    return
                                }
                            }
                            _state.value = _state.value.copy(
                                status = AudioPlaybackStatus.IDLE,
                                activeDialogueLineIndex = null,
                                statusMessageMm = "ဖတ်ပြမှု ပြီးဆုံးပါပြီ (ထပ်မံနားထောင်ရန် Replay နှိပ်ပါ)"
                            )
                        }

                        @Deprecated("Deprecated in Java")
                        override fun onError(utteranceId: String?) {
                            _state.value = _state.value.copy(
                                status = AudioPlaybackStatus.ASSET_MISSING_READY,
                                activeDialogueLineIndex = null,
                                statusMessageMm = "စက်တွင်း Japanese Voice Data မရှိသေးပါ (Voice Install ခလုတ်ကို နှိပ်၍ ထည့်သွင်းနိုင်ပါသည်)"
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
                statusMessageMm = "အသံဖိုင် ဖွင့်နေပါသည် (${speed}x)"
            )
            return
        }
        if (current.activeSlotId == slotId && current.status == AudioPlaybackStatus.PLAYING_TTS_FALLBACK) {
            stop()
            return
        }

        lastDialogueLines = emptyList()
        startNewPlayback(slotId, rawAssetName, fallbackJapaneseText, speed)
    }

    fun playDialogueSequence(
        slotId: String,
        rawAssetName: String?,
        lines: List<Pair<String, String>>,
        speed: Float
    ) {
        val current = _state.value
        if (current.activeSlotId == slotId && current.status == AudioPlaybackStatus.PLAYING_ASSET) {
            mediaPlayer?.pause()
            _state.value = current.copy(status = AudioPlaybackStatus.PAUSED, statusMessageMm = "ခေတ္တရပ်ထားပါသည်")
            return
        }
        if (current.activeSlotId == slotId && current.status == AudioPlaybackStatus.PAUSED) {
            mediaPlayer?.start()
            _state.value = current.copy(status = AudioPlaybackStatus.PLAYING_ASSET, statusMessageMm = "အသံဖိုင် ဖွင့်နေပါသည် (${speed}x)")
            return
        }
        if (current.activeSlotId == slotId && current.status == AudioPlaybackStatus.PLAYING_TTS_FALLBACK) {
            stop()
            return
        }

        stopMediaOnly()
        currentPlaybackSpeed = speed
        lastSlotId = slotId
        lastRawName = rawAssetName
        lastDialogueLines = lines
        lastTextToSpeak = lines.joinToString("。") { it.second }

        if (tryPlayBundledRawAsset(slotId, rawAssetName, speed)) {
            return
        }

        if (ttsReady && lines.isNotEmpty()) {
            currentDialogueIdx = 0
            speakDialogueLine(0, speed)
        } else {
            _state.value = AudioUiState(
                activeSlotId = slotId,
                status = AudioPlaybackStatus.ASSET_MISSING_READY,
                speed = speed,
                ttsAvailable = ttsReady,
                activeDialogueLineIndex = null,
                statusMessageMm = "ဖုန်းထဲတွင် Japanese Offline Voice Data မရှိသေးပါ (အောက်ပါ Voice Install ခလုတ်ကို နှိပ်၍ တစ်ကြိမ်တည်း ထည့်သွင်းနိုင်ပါသည်)"
            )
        }
    }

    private fun speakDialogueLine(index: Int, speed: Float) {
        val (speaker, text) = lastDialogueLines.getOrNull(index) ?: return
        val distinctSpeakers = lastDialogueLines.map { it.first }.distinct()
        val speakerBucket = distinctSpeakers.indexOf(speaker).coerceAtLeast(0) % 3
        val pitch = when (speakerBucket) {
            0 -> 1.04f
            1 -> 0.88f
            else -> 1.14f
        }
        tts?.setPitch(pitch)
        tts?.setSpeechRate(speed)
        tts?.speak(text, TextToSpeech.QUEUE_FLUSH, null, "dlg_${lastSlotId}_$index")
        _state.value = _state.value.copy(
            activeSlotId = lastSlotId,
            status = AudioPlaybackStatus.PLAYING_TTS_FALLBACK,
            speed = speed,
            ttsAvailable = true,
            activeDialogueLineIndex = index,
            statusMessageMm = "$speaker ပြောဆိုနေပါသည် (${index + 1}/${lastDialogueLines.size} • ${speed}x)"
        )
    }

    fun replay(speed: Float) {
        val slotId = lastSlotId ?: return
        if (lastDialogueLines.isNotEmpty()) {
            stopMediaOnly()
            currentPlaybackSpeed = speed
            if (!tryPlayBundledRawAsset(slotId, lastRawName, speed)) {
                if (ttsReady) {
                    currentDialogueIdx = 0
                    speakDialogueLine(0, speed)
                }
            }
        } else {
            stop()
            startNewPlayback(slotId, lastRawName, lastTextToSpeak, speed)
        }
    }

    fun setSpeed(speed: Float) {
        currentPlaybackSpeed = speed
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

    private fun tryPlayBundledRawAsset(slotId: String, rawAssetName: String?, speed: Float): Boolean {
        val rawResId = if (!rawAssetName.isNullOrBlank()) {
            context.resources.getIdentifier(rawAssetName, "raw", context.packageName)
        } else {
            0
        }
        if (rawResId != 0) {
            val mp = runCatching { MediaPlayer.create(context, rawResId) }.getOrNull()
            if (mp != null) {
                mediaPlayer = mp
                mp.playbackParams = mp.playbackParams.setSpeed(speed)
                mp.setOnCompletionListener {
                    _state.value = _state.value.copy(
                        status = AudioPlaybackStatus.IDLE,
                        activeDialogueLineIndex = null,
                        statusMessageMm = "အသံဖိုင် ဖွင့်ခြင်း ပြီးဆုံးပါပြီ"
                    )
                }
                mp.start()
                _state.value = AudioUiState(
                    activeSlotId = slotId,
                    status = AudioPlaybackStatus.PLAYING_ASSET,
                    speed = speed,
                    ttsAvailable = ttsReady,
                    activeDialogueLineIndex = null,
                    statusMessageMm = "အသံဖိုင် ဖွင့်နေပါသည် (${speed}x)"
                )
                return true
            }
        }
        return false
    }

    private fun startNewPlayback(
        slotId: String,
        rawAssetName: String?,
        fallbackJapaneseText: String,
        speed: Float
    ) {
        stopMediaOnly()
        currentPlaybackSpeed = speed
        lastSlotId = slotId
        lastRawName = rawAssetName
        lastTextToSpeak = fallbackJapaneseText

        if (tryPlayBundledRawAsset(slotId, rawAssetName, speed)) {
            return
        }

        if (ttsReady && fallbackJapaneseText.isNotBlank()) {
            tts?.setPitch(1.0f)
            tts?.setSpeechRate(speed)
            tts?.speak(fallbackJapaneseText, TextToSpeech.QUEUE_FLUSH, null, slotId)
            _state.value = AudioUiState(
                activeSlotId = slotId,
                status = AudioPlaybackStatus.PLAYING_TTS_FALLBACK,
                speed = speed,
                ttsAvailable = true,
                activeDialogueLineIndex = null,
                statusMessageMm = "Offline ဂျပန်အသံထွက်ဖြင့် ဖတ်ပြနေပါသည် (${speed}x)"
            )
        } else {
            _state.value = AudioUiState(
                activeSlotId = slotId,
                status = AudioPlaybackStatus.ASSET_MISSING_READY,
                speed = speed,
                ttsAvailable = false,
                activeDialogueLineIndex = null,
                statusMessageMm = "ဖုန်းထဲတွင် Japanese Offline Voice Data မရှိသေးပါ (Voice Install ခလုတ်ကို နှိပ်၍ ထည့်သွင်းနိုင်ပါသည်)"
            )
        }
    }

    fun stop() {
        stopMediaOnly()
        _state.value = _state.value.copy(
            status = AudioPlaybackStatus.IDLE,
            activeDialogueLineIndex = null,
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
