package com.example.ui.components

import androidx.compose.foundation.BorderStroke
import androidx.compose.foundation.Image
import androidx.compose.foundation.background
import androidx.compose.foundation.layout.Arrangement
import androidx.compose.foundation.layout.Box
import androidx.compose.foundation.layout.Column
import androidx.compose.foundation.layout.Row
import androidx.compose.foundation.layout.Spacer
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
import androidx.compose.material.icons.outlined.GraphicEq
import androidx.compose.material.icons.outlined.Image
import androidx.compose.material3.Card
import androidx.compose.material3.CardDefaults
import androidx.compose.material3.FilterChip
import androidx.compose.material3.FilledTonalIconButton
import androidx.compose.material3.Icon
import androidx.compose.material3.IconButton
import androidx.compose.material3.MaterialTheme
import androidx.compose.material3.Surface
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
import androidx.compose.ui.text.font.FontWeight
import androidx.compose.ui.unit.dp
import com.example.media.AudioPlaybackStatus
import com.example.media.AudioUiState
import com.example.model.MediaSlot
import com.example.ui.theme.JapaneseFontFamily
import com.example.ui.theme.MyanmarFontFamily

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
    val isThisActive = audioState.activeSlotId == slotId
    val isPlaying = isThisActive && (
        audioState.status == AudioPlaybackStatus.PLAYING_ASSET ||
            audioState.status == AudioPlaybackStatus.PLAYING_TTS_FALLBACK
        )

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
                        Text(
                            text = if (isThisActive) audioState.statusMessageMm else "နားထောင်ရန် Play ကို နှိပ်ပါ (Slot: $slotId)",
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
            Row(
                horizontalArrangement = Arrangement.spacedBy(8.dp),
                verticalAlignment = Alignment.CenterVertically
            ) {
                Text(
                    text = "အမြန်နှုန်း:",
                    style = MaterialTheme.typography.labelLarge,
                    fontFamily = MyanmarFontFamily,
                    color = MaterialTheme.colorScheme.onSurfaceVariant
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
        }
    }
}

@Composable
fun IllustrationSlotCard(
    slot: MediaSlot,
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
                        .height(170.dp)
                        .clip(RoundedCornerShape(12.dp))
                )
            } else {
                // Clean, informative non-crashing textbook illustration slot placeholder
                Box(
                    modifier = Modifier
                        .fillMaxWidth()
                        .clip(RoundedCornerShape(12.dp))
                        .background(MaterialTheme.colorScheme.surfaceVariant.copy(alpha = 0.6f))
                        .padding(16.dp)
                ) {
                    Row(verticalAlignment = Alignment.CenterVertically) {
                        Surface(
                            shape = RoundedCornerShape(12.dp),
                            color = MaterialTheme.colorScheme.primaryContainer,
                            modifier = Modifier.size(48.dp)
                        ) {
                            Box(contentAlignment = Alignment.Center) {
                                Icon(
                                    imageVector = Icons.Outlined.Image,
                                    contentDescription = null,
                                    tint = MaterialTheme.colorScheme.onPrimaryContainer
                                )
                            }
                        }
                        Spacer(modifier = Modifier.width(12.dp))
                        Column(modifier = Modifier.weight(1f)) {
                            Text(
                                text = slot.titleMm,
                                style = MaterialTheme.typography.titleMedium,
                                fontFamily = MyanmarFontFamily,
                                fontWeight = FontWeight.SemiBold
                            )
                            Text(
                                text = slot.captionJp,
                                style = MaterialTheme.typography.bodyMedium,
                                fontFamily = JapaneseFontFamily,
                                color = MaterialTheme.colorScheme.primary
                            )
                            Text(
                                text = slot.assetStatusNoteMm,
                                style = MaterialTheme.typography.labelSmall,
                                fontFamily = MyanmarFontFamily,
                                color = MaterialTheme.colorScheme.onSurfaceVariant
                            )
                        }
                    }
                }
            }
            Spacer(modifier = Modifier.height(8.dp))
            Text(
                text = slot.captionMm,
                style = MaterialTheme.typography.bodyMedium,
                fontFamily = MyanmarFontFamily,
                color = MaterialTheme.colorScheme.onSurfaceVariant
            )
        }
    }
}
