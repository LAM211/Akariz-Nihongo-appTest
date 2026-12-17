package com.example.ui.components

import androidx.compose.animation.AnimatedVisibility
import androidx.compose.foundation.background
import androidx.compose.foundation.clickable
import androidx.compose.foundation.layout.Arrangement
import androidx.compose.foundation.layout.Box
import androidx.compose.foundation.layout.Column
import androidx.compose.foundation.layout.ExperimentalLayoutApi
import androidx.compose.foundation.layout.FlowRow
import androidx.compose.foundation.layout.Row
import androidx.compose.foundation.layout.Spacer
import androidx.compose.foundation.layout.fillMaxWidth
import androidx.compose.foundation.layout.height
import androidx.compose.foundation.layout.padding
import androidx.compose.foundation.layout.size
import androidx.compose.foundation.shape.RoundedCornerShape
import androidx.compose.material.icons.Icons
import androidx.compose.material.icons.automirrored.outlined.VolumeUp
import androidx.compose.material.icons.outlined.Translate
import androidx.compose.material.icons.outlined.Visibility
import androidx.compose.material.icons.outlined.VisibilityOff
import androidx.compose.material3.Icon
import androidx.compose.material3.IconButton
import androidx.compose.material3.MaterialTheme
import androidx.compose.material3.Surface
import androidx.compose.material3.Text
import androidx.compose.runtime.Composable
import androidx.compose.runtime.getValue
import androidx.compose.runtime.mutableStateOf
import androidx.compose.runtime.remember
import androidx.compose.runtime.setValue
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.draw.clip
import androidx.compose.ui.graphics.Color
import androidx.compose.ui.layout.LastBaseline
import androidx.compose.ui.platform.LocalDensity
import androidx.compose.ui.platform.testTag
import androidx.compose.ui.text.PlatformTextStyle
import androidx.compose.ui.text.TextStyle
import androidx.compose.ui.text.font.FontWeight
import androidx.compose.ui.text.style.TextAlign
import androidx.compose.ui.unit.TextUnit
import androidx.compose.ui.unit.dp
import androidx.compose.ui.unit.sp
import com.example.ui.theme.JapaneseFontFamily
import com.example.ui.theme.MyanmarFontFamily
import com.example.util.FuriganaParser

/**
 * Renders Japanese text with optional Furigana strictly above Kanji.
 * Reserving a consistent top ruby band keeps every token (Kanji and plain kana)
 * locked to the exact same text baseline so toggling Furigana never shifts Kanji downward.
 */
@OptIn(ExperimentalLayoutApi::class)
@Composable
fun FuriganaText(
    jpRuby: String,
    showFurigana: Boolean,
    modifier: Modifier = Modifier,
    fontSize: TextUnit = 17.sp,
    furiganaSize: TextUnit = 10.sp,
    textColor: Color = MaterialTheme.colorScheme.onSurface,
    furiganaColor: Color = MaterialTheme.colorScheme.primary,
    fontWeight: FontWeight = FontWeight.Normal,
    reserveFuriganaSpace: Boolean = true
) {
    val tokens = remember(jpRuby) { FuriganaParser.parse(jpRuby) }
    val density = LocalDensity.current
    val rubySlotHeight = remember(furiganaSize, density) {
        with(density) { (furiganaSize * 1.35f).toDp() }
    }
    val baseLineHeight = remember(fontSize) { fontSize * 1.3f }
    val rubyLineHeight = remember(furiganaSize) { furiganaSize * 1.15f }

    @Suppress("DEPRECATION")
    val noFontPadStyle = remember {
        TextStyle(platformStyle = PlatformTextStyle(includeFontPadding = false))
    }

    FlowRow(
        modifier = modifier,
        horizontalArrangement = Arrangement.Start,
        verticalArrangement = Arrangement.Bottom
    ) {
        tokens.forEach { token ->
            if (token.base == "\n") {
                Spacer(modifier = Modifier.fillMaxWidth().height(6.dp))
            } else {
                val hasRuby = !token.furigana.isNullOrBlank()
                Column(
                    horizontalAlignment = Alignment.CenterHorizontally,
                    verticalArrangement = Arrangement.Bottom,
                    modifier = Modifier
                        .alignBy(LastBaseline)
                        .padding(horizontal = if (hasRuby) 1.dp else 0.dp)
                ) {
                    if (reserveFuriganaSpace || (showFurigana && hasRuby)) {
                        Box(
                            modifier = Modifier.height(rubySlotHeight),
                            contentAlignment = Alignment.BottomCenter
                        ) {
                            if (showFurigana && hasRuby) {
                                Text(
                                    text = token.furigana!!,
                                    fontFamily = JapaneseFontFamily,
                                    fontSize = furiganaSize,
                                    lineHeight = rubyLineHeight,
                                    color = furiganaColor,
                                    fontWeight = FontWeight.Medium,
                                    textAlign = TextAlign.Center,
                                    softWrap = false,
                                    maxLines = 1,
                                    style = noFontPadStyle
                                )
                            }
                        }
                    }
                    Text(
                        text = token.base,
                        fontFamily = JapaneseFontFamily,
                        fontSize = fontSize,
                        lineHeight = baseLineHeight,
                        color = textColor,
                        fontWeight = fontWeight,
                        style = noFontPadStyle
                    )
                }
            }
        }
    }
}

/**
 * Displays a Japanese sentence with independent per-item Furigana and Myanmar reveal overrides,
 * initialized from the global toggles so students can hide globally and tap-to-peek per sentence.
 */
@Composable
fun StudySentenceBlock(
    jpRuby: String,
    meaningMm: String,
    globalShowFurigana: Boolean,
    globalShowMyanmar: Boolean,
    modifier: Modifier = Modifier,
    noteMm: String = "",
    badgeText: String? = null,
    onSpeak: (() -> Unit)? = null,
    testTagPrefix: String = "sentence"
) {
    var localFuriganaOverride by remember(globalShowFurigana, jpRuby) {
        mutableStateOf<Boolean?>(null)
    }
    var localMyanmarOverride by remember(globalShowMyanmar, meaningMm) {
        mutableStateOf<Boolean?>(null)
    }

    val effectiveFurigana = localFuriganaOverride ?: globalShowFurigana
    val effectiveMyanmar = localMyanmarOverride ?: globalShowMyanmar

    Column(modifier = modifier.fillMaxWidth()) {
        Row(
            modifier = Modifier.fillMaxWidth(),
            verticalAlignment = Alignment.Top,
            horizontalArrangement = Arrangement.SpaceBetween
        ) {
            Column(modifier = Modifier.weight(1f)) {
                if (!badgeText.isNullOrBlank()) {
                    Surface(
                        color = MaterialTheme.colorScheme.primaryContainer,
                        shape = RoundedCornerShape(6.dp),
                        modifier = Modifier.padding(bottom = 6.dp)
                    ) {
                        Text(
                            text = badgeText,
                            style = MaterialTheme.typography.labelSmall,
                            color = MaterialTheme.colorScheme.onPrimaryContainer,
                            modifier = Modifier.padding(horizontal = 8.dp, vertical = 2.dp)
                        )
                    }
                }
                FuriganaText(
                    jpRuby = jpRuby,
                    showFurigana = effectiveFurigana,
                    fontSize = 17.sp,
                    reserveFuriganaSpace = true
                )
            }

            Row(verticalAlignment = Alignment.CenterVertically) {
                if (onSpeak != null) {
                    IconButton(
                        onClick = onSpeak,
                        modifier = Modifier.testTag("${testTagPrefix}_speak")
                    ) {
                        Icon(
                            imageVector = Icons.AutoMirrored.Outlined.VolumeUp,
                            contentDescription = "Listen to Japanese sentence",
                            modifier = Modifier.size(18.dp),
                            tint = MaterialTheme.colorScheme.primary
                        )
                    }
                }
                IconButton(
                    onClick = { localFuriganaOverride = !effectiveFurigana },
                    modifier = Modifier.testTag("${testTagPrefix}_toggle_furigana")
                ) {
                    Icon(
                        imageVector = if (effectiveFurigana) Icons.Outlined.Visibility else Icons.Outlined.VisibilityOff,
                        contentDescription = "Toggle sentence furigana",
                        modifier = Modifier.size(18.dp),
                        tint = if (effectiveFurigana) MaterialTheme.colorScheme.primary else MaterialTheme.colorScheme.onSurfaceVariant
                    )
                }
                IconButton(
                    onClick = { localMyanmarOverride = !effectiveMyanmar },
                    modifier = Modifier.testTag("${testTagPrefix}_toggle_myanmar")
                ) {
                    Icon(
                        imageVector = Icons.Outlined.Translate,
                        contentDescription = "Toggle sentence Myanmar translation",
                        modifier = Modifier.size(18.dp),
                        tint = if (effectiveMyanmar) MaterialTheme.colorScheme.secondary else MaterialTheme.colorScheme.onSurfaceVariant
                    )
                }
            }
        }

        AnimatedVisibility(visible = effectiveMyanmar) {
            Column(
                modifier = Modifier
                    .fillMaxWidth()
                    .padding(top = 8.dp)
                    .clip(RoundedCornerShape(10.dp))
                    .background(MaterialTheme.colorScheme.surfaceVariant.copy(alpha = 0.55f))
                    .padding(horizontal = 12.dp, vertical = 8.dp)
            ) {
                Text(
                    text = meaningMm,
                    fontFamily = MyanmarFontFamily,
                    style = MaterialTheme.typography.bodyMedium,
                    color = MaterialTheme.colorScheme.onSurface
                )
                if (noteMm.isNotBlank()) {
                    Spacer(modifier = Modifier.height(4.dp))
                    Text(
                        text = noteMm,
                        fontFamily = MyanmarFontFamily,
                        style = MaterialTheme.typography.bodyMedium,
                        fontSize = 12.sp,
                        color = MaterialTheme.colorScheme.primary
                    )
                }
            }
        }

        if (!effectiveMyanmar) {
            Box(
                modifier = Modifier
                    .fillMaxWidth()
                    .padding(top = 8.dp)
                    .clip(RoundedCornerShape(10.dp))
                    .background(MaterialTheme.colorScheme.surfaceVariant.copy(alpha = 0.3f))
                    .clickable { localMyanmarOverride = true }
                    .padding(horizontal = 12.dp, vertical = 10.dp)
            ) {
                Text(
                    text = "မြန်မာအနက် ဖွင့်ကြည့်ရန် နှိပ်ပါ",
                    fontFamily = MyanmarFontFamily,
                    style = MaterialTheme.typography.labelLarge,
                    color = MaterialTheme.colorScheme.onSurfaceVariant
                )
            }
        }
    }
}
