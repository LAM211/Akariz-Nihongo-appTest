package com.example.ui.components

import android.content.Intent
import android.speech.tts.TextToSpeech
import androidx.compose.foundation.BorderStroke
import androidx.compose.foundation.Image
import androidx.compose.foundation.layout.Arrangement
import androidx.compose.foundation.layout.Column
import androidx.compose.foundation.layout.ExperimentalLayoutApi
import androidx.compose.foundation.layout.FlowRow
import androidx.compose.foundation.layout.Row
import androidx.compose.foundation.layout.Spacer
import androidx.compose.foundation.layout.aspectRatio
import androidx.compose.foundation.layout.fillMaxWidth
import androidx.compose.foundation.layout.height
import androidx.compose.foundation.layout.padding
import androidx.compose.foundation.layout.size
import androidx.compose.foundation.layout.width
import androidx.compose.foundation.shape.RoundedCornerShape
import androidx.compose.material.icons.Icons
import androidx.compose.material.icons.filled.Pause
import androidx.compose.material.icons.filled.PlayArrow
import androidx.compose.material.icons.filled.Replay
import androidx.compose.material.icons.outlined.Download
import androidx.compose.material.icons.outlined.GraphicEq
import androidx.compose.material3.Card
import androidx.compose.material3.CardDefaults
import androidx.compose.material3.FilterChip
import androidx.compose.material3.FilledTonalIconButton
import androidx.compose.material3.Icon
import androidx.compose.material3.IconButton
import androidx.compose.material3.MaterialTheme
import androidx.compose.material3.OutlinedButton
import androidx.compose.material3.Text
import androidx.compose.runtime.Composable
import androidx.compose.runtime.remember
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.draw.clip
import androidx.compose.ui.layout.ContentScale
import androidx.compose.ui.platform.LocalContext
import androidx.compose.ui.platform.testTag
import androidx.compose.ui.res.painterResource
import androidx.compose.ui.unit.dp
import com.example.media.AudioPlaybackStatus
import com.example.media.AudioUiState
import com.example.model.MediaSlot
import com.example.ui.theme.MyanmarFontFamily

@OptIn(ExperimentalLayoutApi::class)
@Composable
fun AudioPlayerCard(
    slotId: String,
    titleMm: String,
    rawAssetName: String?,
    fallbackJapaneseText: String,
    audioState: AudioUiState,
    currentSpeed: Float,
    onPlayPause: () -> Unit,
    onReplay: () -> Unit,
    onSpeedChange: (Float) -> Unit,
    modifier: Modifier = Modifier
) {
    val context = LocalContext.current
    val isThisActive = audioState.activeSlotId == slotId
    val isPlaying = isThisActive && (
        audioState.status == AudioPlaybackStatus.PLAYING_ASSET ||
            audioState.status == AudioPlaybackStatus.PLAYING_TTS_FALLBACK
        )
    val hasBundledRaw = remember(rawAssetName) {
        !rawAssetName.isNullOrBlank() &&
            context.resources.getIdentifier(rawAssetName, "raw", context.packageName) != 0
    }

    Card(
        modifier = modifier.fillMaxWidth(),
        colors = CardDefaults.cardColors(
            containerColor = MaterialTheme.colorScheme.primaryContainer.copy(alpha = 0.45f)
        ),
        border = BorderStroke(1.dp, MaterialTheme.colorScheme.outline.copy(alpha = 0.5f))
    ) {
        Column(modifier = Modifier.padding(14.dp)) {
            Row(
                verticalAlignment = Alignment.CenterVertically,
                horizontalArrangement = Arrangement.SpaceBetween,
                modifier = Modifier.fillMaxWidth()
            ) {
                Row(
                    verticalAlignment = Alignment.CenterVertically,
                    modifier = Modifier.weight(1f)
                ) {
                    Icon(
                        imageVector = Icons.Outlined.GraphicEq,
                        contentDescription = null,
                        tint = MaterialTheme.colorScheme.primary,
                        modifier = Modifier.size(22.dp)
                    )
                    Spacer(modifier = Modifier.width(8.dp))
                    Column {
                        Text(
                            text = titleMm,
                            style = MaterialTheme.typography.titleMedium,
                            fontFamily = MyanmarFontFamily,
                            color = MaterialTheme.colorScheme.onSurface
                        )
                        val defaultHint = when {
                            hasBundledRaw -> "အသံဖိုင် အသင့်ရှိပါသည် • Play နှိပ်၍ နားထောင်ပါ"
                            audioState.ttsAvailable -> "Offline ဂျပန်အသံထွက် အသင့်ဖြစ်ပါသည် • Play နှိပ်၍ နားထောင်ပါ"
                            else -> "နားထောင်ရန် Play ကို နှိပ်ပါ (စက်တွင်း Japanese Voice မရှိပါက Voice Install နှိပ်ပါ)"
                        }
                        Text(
                            text = if (isThisActive) audioState.statusMessageMm else defaultHint,
                            style = MaterialTheme.typography.bodyMedium,
                            fontFamily = MyanmarFontFamily,
                            color = MaterialTheme.colorScheme.onSurfaceVariant
                        )
                    }
                }

                Row(verticalAlignment = Alignment.CenterVertically) {
                    FilledTonalIconButton(
                        onClick = onPlayPause,
                        modifier = Modifier.testTag("audio_play_${slotId}")
                    ) {
                        Icon(
                            imageVector = if (isPlaying) Icons.Filled.Pause else Icons.Filled.PlayArrow,
                            contentDescription = if (isPlaying) "Pause audio" else "Play audio"
                        )
                    }
                    IconButton(
                        onClick = onReplay,
                        modifier = Modifier.testTag("audio_replay_${slotId}")
                    ) {
                        Icon(
                            imageVector = Icons.Filled.Replay,
                            contentDescription = "Replay audio"
                        )
                    }
                }
            }

            Spacer(modifier = Modifier.height(8.dp))

            val speeds = listOf(0.75f, 1.0f, 1.25f, 1.5f)
            FlowRow(
                horizontalArrangement = Arrangement.spacedBy(8.dp),
                verticalArrangement = Arrangement.spacedBy(4.dp)
            ) {
                Text(
                    text = "အမြန်နှုန်း:",
                    style = MaterialTheme.typography.labelLarge,
                    fontFamily = MyanmarFontFamily,
                    color = MaterialTheme.colorScheme.onSurfaceVariant,
                    modifier = Modifier.align(Alignment.CenterVertically)
                )
                speeds.forEach { spd ->
                    FilterChip(
                        selected = currentSpeed == spd,
                        onClick = { onSpeedChange(spd) },
                        label = { Text("${spd}x") },
                        modifier = Modifier.testTag("audio_speed_${spd}")
                    )
                }
            }

            if (!hasBundledRaw && !audioState.ttsAvailable) {
                Spacer(modifier = Modifier.height(8.dp))
                OutlinedButton(
                    onClick = {
                        runCatching {
                            val intent = Intent(TextToSpeech.Engine.ACTION_INSTALL_TTS_DATA)
                            context.startActivity(intent)
                        }
                    },
                    modifier = Modifier.testTag("install_japanese_tts_btn")
                ) {
                    Icon(
                        imageVector = Icons.Outlined.Download,
                        contentDescription = null,
                        modifier = Modifier.size(18.dp)
                    )
                    Spacer(modifier = Modifier.width(6.dp))
                    Text("Japanese Offline Voice ထည့်သွင်းမည်", fontFamily = MyanmarFontFamily)
                }
            }
        }
    }
}

@Composable
fun IllustrationSlotCard(
    slot: MediaSlot,
    chapterNumber: Int = 1,
    modifier: Modifier = Modifier
) {
    val context = LocalContext.current
    val drawableResId = remember(slot.bundledDrawableName) {
        if (!slot.bundledDrawableName.isNullOrBlank()) {
            context.resources.getIdentifier(slot.bundledDrawableName, "drawable", context.packageName)
        } else {
            0
        }
    }

    Card(
        modifier = modifier.fillMaxWidth(),
        colors = CardDefaults.cardColors(containerColor = MaterialTheme.colorScheme.surface),
        border = BorderStroke(1.dp, MaterialTheme.colorScheme.outlineVariant)
    ) {
        Column(modifier = Modifier.padding(12.dp)) {
            if (drawableResId != 0) {
                Image(
                    painter = painterResource(id = drawableResId),
                    contentDescription = slot.captionMm,
                    contentScale = ContentScale.Crop,
                    modifier = Modifier
                        .fillMaxWidth()
                        .aspectRatio(16f / 9f)
                        .clip(RoundedCornerShape(12.dp))
                )
                Spacer(modifier = Modifier.height(8.dp))
                Text(
                    text = slot.captionMm,
                    style = MaterialTheme.typography.bodyMedium,
                    fontFamily = MyanmarFontFamily,
                    color = MaterialTheme.colorScheme.onSurfaceVariant
                )
            } else {
                ChapterVisualDiagram(
                    chapterNumber = chapterNumber,
                    slot = slot
                )
            }
        }
    }
}
