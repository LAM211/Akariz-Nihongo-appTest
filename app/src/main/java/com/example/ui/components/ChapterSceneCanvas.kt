package com.example.ui.components

import androidx.compose.foundation.Canvas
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
import androidx.compose.material3.MaterialTheme
import androidx.compose.material3.Surface
import androidx.compose.material3.Text
import androidx.compose.runtime.Composable
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.draw.clip
import androidx.compose.ui.geometry.CornerRadius
import androidx.compose.ui.geometry.Offset
import androidx.compose.ui.geometry.Size
import androidx.compose.ui.graphics.Color
import androidx.compose.ui.graphics.Path
import androidx.compose.ui.graphics.StrokeCap
import androidx.compose.ui.graphics.drawscope.DrawScope
import androidx.compose.ui.graphics.drawscope.Stroke
import androidx.compose.ui.text.font.FontWeight
import androidx.compose.ui.unit.dp
import androidx.compose.ui.unit.sp
import com.example.model.MediaSlot
import com.example.ui.theme.JapaneseFontFamily
import com.example.ui.theme.MyanmarFontFamily
import kotlin.math.cos
import kotlin.math.sin

private enum class DiagramTheme {
    SELF_INTRO,
    CLOCK_TIME,
    LOCATION_MAP,
    GIVING_RECEIVING,
    COMPARISON_BARS,
    VERB_CONJUGATION,
    CONDITION_FLOW,
    VOICE_PASSIVE_CAUSATIVE,
    TIMELINE_EVIDENCE,
    KEIGO_HIERARCHY
}

private fun themeForChapter(chapterNumber: Int): DiagramTheme = when (chapterNumber) {
    1, 9 -> DiagramTheme.SELF_INTRO
    4, 5 -> DiagramTheme.CLOCK_TIME
    2, 3, 10, 23 -> DiagramTheme.LOCATION_MAP
    7, 24, 41 -> DiagramTheme.GIVING_RECEIVING
    6, 8, 11, 12, 19 -> DiagramTheme.COMPARISON_BARS
    13, 14, 15, 16, 17, 18, 20, 21, 22, 27, 29, 31, 32, 33, 34 -> DiagramTheme.VERB_CONJUGATION
    25, 26, 28, 30, 35, 36, 42, 45 -> DiagramTheme.CONDITION_FLOW
    37, 48 -> DiagramTheme.VOICE_PASSIVE_CAUSATIVE
    38, 39, 40, 43, 44, 46, 47 -> DiagramTheme.TIMELINE_EVIDENCE
    49, 50 -> DiagramTheme.KEIGO_HIERARCHY
    else -> DiagramTheme.VERB_CONJUGATION
}

@Composable
fun ChapterVisualDiagram(
    chapterNumber: Int,
    slot: MediaSlot,
    modifier: Modifier = Modifier
) {
    val primary = MaterialTheme.colorScheme.primary
    val secondary = MaterialTheme.colorScheme.secondary
    val tertiary = MaterialTheme.colorScheme.tertiary
    val surfaceContainer = MaterialTheme.colorScheme.primaryContainer.copy(alpha = 0.45f)
    val onSurface = MaterialTheme.colorScheme.onSurface
    val theme = themeForChapter(chapterNumber)

    Column(
        modifier = modifier
            .fillMaxWidth()
            .clip(RoundedCornerShape(14.dp))
            .background(surfaceContainer)
            .padding(14.dp)
    ) {
        Row(
            modifier = Modifier.fillMaxWidth(),
            horizontalArrangement = Arrangement.SpaceBetween,
            verticalAlignment = Alignment.CenterVertically
        ) {
            Surface(
                color = primary,
                shape = RoundedCornerShape(6.dp)
            ) {
                Text(
                    text = "第${chapterNumber}課 図解",
                    fontFamily = JapaneseFontFamily,
                    style = MaterialTheme.typography.labelSmall,
                    color = MaterialTheme.colorScheme.onPrimary,
                    modifier = Modifier.padding(horizontal = 8.dp, vertical = 3.dp)
                )
            }
            Text(
                text = slot.captionJp,
                fontFamily = JapaneseFontFamily,
                style = MaterialTheme.typography.labelLarge,
                color = primary,
                fontWeight = FontWeight.SemiBold,
                maxLines = 1
            )
        }

        Spacer(modifier = Modifier.height(10.dp))

        Row(
            modifier = Modifier.fillMaxWidth(),
            verticalAlignment = Alignment.CenterVertically
        ) {
            Canvas(
                modifier = Modifier
                    .size(width = 132.dp, height = 96.dp)
                    .clip(RoundedCornerShape(10.dp))
                    .background(MaterialTheme.colorScheme.surface)
                    .padding(8.dp)
            ) {
                when (theme) {
                    DiagramTheme.SELF_INTRO -> drawSelfIntro(primary, secondary, tertiary)
                    DiagramTheme.CLOCK_TIME -> drawClockDiagram(primary, secondary, onSurface)
                    DiagramTheme.LOCATION_MAP -> drawLocationGrid(primary, secondary, tertiary)
                    DiagramTheme.GIVING_RECEIVING -> drawGivingReceiving(primary, secondary, tertiary)
                    DiagramTheme.COMPARISON_BARS -> drawComparisonBars(primary, secondary, tertiary)
                    DiagramTheme.VERB_CONJUGATION -> drawVerbBridge(primary, secondary, tertiary)
                    DiagramTheme.CONDITION_FLOW -> drawConditionFlow(primary, secondary, tertiary)
                    DiagramTheme.VOICE_PASSIVE_CAUSATIVE -> drawVoiceArrows(primary, secondary, tertiary)
                    DiagramTheme.TIMELINE_EVIDENCE -> drawTimelineGauge(primary, secondary, tertiary)
                    DiagramTheme.KEIGO_HIERARCHY -> drawKeigoSteps(primary, secondary, tertiary)
                }
            }

            Spacer(modifier = Modifier.width(12.dp))

            Column(modifier = Modifier.weight(1f)) {
                Text(
                    text = slot.titleMm,
                    fontFamily = MyanmarFontFamily,
                    style = MaterialTheme.typography.titleMedium,
                    fontWeight = FontWeight.Bold,
                    color = onSurface
                )
                Spacer(modifier = Modifier.height(4.dp))
                Text(
                    text = diagramLegendMm(chapterNumber, theme),
                    fontFamily = MyanmarFontFamily,
                    style = MaterialTheme.typography.bodyMedium,
                    fontSize = 13.sp,
                    color = MaterialTheme.colorScheme.onSurfaceVariant
                )
            }
        }
    }
}

private fun diagramLegendMm(chapterNumber: Int, theme: DiagramTheme): String = when (theme) {
    DiagramTheme.SELF_INTRO -> "မိတ်ဆက်စကား၊ လူပုဂ္ဂိုလ်နှစ်ဦး အပြန်အလှန်ပြောဆိုပုံ (A は B です)"
    DiagramTheme.CLOCK_TIME -> "နာရီ၊ မိနစ်နှင့် သွားလာမှု ဦးတည်ရာ မြားပြဇယား (〜時から・〜へ)"
    DiagramTheme.LOCATION_MAP -> "တည်နေရာ (上・下・前・後・左・右) နှင့် လမ်းညွှန်မြေပုံ"
    DiagramTheme.GIVING_RECEIVING -> "ပေးသူ ⇄ ယူသူ ဆက်စပ်မြားပြပုံ (あげる・もらう・くれる)"
    DiagramTheme.COMPARISON_BARS -> "အရေအတွက်၊ နှိုင်းယှဉ်ချက် (より・いちばん) နှင့် ပြောင်းလဲမှုဘား"
    DiagramTheme.VERB_CONJUGATION -> "ကြိယာအသွင်ပြောင်းလဲပုံ (ます形 → て/ない/辞書/可能形)"
    DiagramTheme.CONDITION_FLOW -> "အကြောင်းတရား → အကျိုးဆက် (〜たら・〜ば・〜ために・〜のに)"
    DiagramTheme.VOICE_PASSIVE_CAUSATIVE -> "ပြုလုပ်သူ ↔ ခံရသူ / စေခိုင်းသူ ဦးတည်မြား (受身・使役)"
    DiagramTheme.TIMELINE_EVIDENCE -> "အချိန်မှတ်တိုင် (これから→今→たった今) နှင့် အာရုံခံ ခန့်မှန်းချက်"
    DiagramTheme.KEIGO_HIERARCHY -> "တစ်ဖက်သား ဂုဏ်ပြု ↑ (尊敬語) နှင့် မိမိဘက် နှိမ့်ချ ↓ (謙譲語) — Ch $chapterNumber"
}

private fun DrawScope.drawArrow(start: Offset, end: Offset, color: Color, strokeWidth: Float = 5f) {
    drawLine(color = color, start = start, end = end, strokeWidth = strokeWidth, cap = StrokeCap.Round)
    val angle = kotlin.math.atan2((end.y - start.y).toDouble(), (end.x - start.x).toDouble())
    val headLen = 14f
    val p1 = Offset(
        (end.x - headLen * cos(angle - 0.5)).toFloat(),
        (end.y - headLen * sin(angle - 0.5)).toFloat()
    )
    val p2 = Offset(
        (end.x - headLen * cos(angle + 0.5)).toFloat(),
        (end.y - headLen * sin(angle + 0.5)).toFloat()
    )
    drawLine(color = color, start = end, end = p1, strokeWidth = strokeWidth, cap = StrokeCap.Round)
    drawLine(color = color, start = end, end = p2, strokeWidth = strokeWidth, cap = StrokeCap.Round)
}

private fun DrawScope.drawSelfIntro(primary: Color, secondary: Color, tertiary: Color) {
    val left = Offset(size.width * 0.28f, size.height * 0.38f)
    val right = Offset(size.width * 0.72f, size.height * 0.38f)
    drawCircle(color = primary, radius = size.minDimension * 0.16f, center = left)
    drawCircle(color = secondary, radius = size.minDimension * 0.16f, center = right)
    drawRoundRect(
        color = primary.copy(alpha = 0.2f),
        topLeft = Offset(size.width * 0.12f, size.height * 0.58f),
        size = Size(size.width * 0.32f, size.height * 0.28f),
        cornerRadius = CornerRadius(12f, 12f)
    )
    drawRoundRect(
        color = secondary.copy(alpha = 0.2f),
        topLeft = Offset(size.width * 0.56f, size.height * 0.58f),
        size = Size(size.width * 0.32f, size.height * 0.28f),
        cornerRadius = CornerRadius(12f, 12f)
    )
    drawArrow(Offset(size.width * 0.42f, size.height * 0.24f), Offset(size.width * 0.60f, size.height * 0.24f), tertiary, 4f)
}

private fun DrawScope.drawClockDiagram(primary: Color, secondary: Color, handColor: Color) {
    val center = Offset(size.width * 0.5f, size.height * 0.5f)
    val r = size.minDimension * 0.42f
    drawCircle(color = primary.copy(alpha = 0.12f), radius = r, center = center)
    drawCircle(color = primary, radius = r, center = center, style = Stroke(width = 5f))
    for (i in 0 until 12) {
        val rad = Math.toRadians(i * 30.0)
        val inner = Offset(center.x + (r * 0.8f * cos(rad)).toFloat(), center.y + (r * 0.8f * sin(rad)).toFloat())
        val outer = Offset(center.x + (r * 0.94f * cos(rad)).toFloat(), center.y + (r * 0.94f * sin(rad)).toFloat())
        drawLine(primary, inner, outer, strokeWidth = 3f)
    }
    drawLine(handColor, center, Offset(center.x, center.y - r * 0.65f), strokeWidth = 5f, cap = StrokeCap.Round)
    drawLine(secondary, center, Offset(center.x + r * 0.45f, center.y + r * 0.18f), strokeWidth = 6f, cap = StrokeCap.Round)
    drawCircle(color = secondary, radius = 5f, center = center)
}

private fun DrawScope.drawLocationGrid(primary: Color, secondary: Color, tertiary: Color) {
    val boxSize = Size(size.width * 0.36f, size.height * 0.36f)
    val centerBox = Offset(size.width * 0.32f, size.height * 0.32f)
    drawRoundRect(primary.copy(alpha = 0.25f), centerBox, boxSize, CornerRadius(10f, 10f))
    drawRoundRect(primary, centerBox, boxSize, CornerRadius(10f, 10f), style = Stroke(4f))
    drawCircle(secondary, radius = 9f, center = Offset(size.width * 0.5f, size.height * 0.5f))
    drawArrow(Offset(size.width * 0.5f, size.height * 0.28f), Offset(size.width * 0.5f, size.height * 0.08f), tertiary, 4f)
    drawArrow(Offset(size.width * 0.5f, size.height * 0.72f), Offset(size.width * 0.5f, size.height * 0.92f), tertiary, 4f)
    drawArrow(Offset(size.width * 0.28f, size.height * 0.5f), Offset(size.width * 0.08f, size.height * 0.5f), secondary, 4f)
    drawArrow(Offset(size.width * 0.72f, size.height * 0.5f), Offset(size.width * 0.92f, size.height * 0.5f), secondary, 4f)
}

private fun DrawScope.drawGivingReceiving(primary: Color, secondary: Color, tertiary: Color) {
    val a = Offset(size.width * 0.22f, size.height * 0.5f)
    val b = Offset(size.width * 0.78f, size.height * 0.5f)
    drawCircle(primary, size.minDimension * 0.17f, a)
    drawCircle(secondary, size.minDimension * 0.17f, b)
    drawArrow(Offset(size.width * 0.36f, size.height * 0.36f), Offset(size.width * 0.64f, size.height * 0.36f), primary, 5f)
    drawArrow(Offset(size.width * 0.64f, size.height * 0.64f), Offset(size.width * 0.36f, size.height * 0.64f), tertiary, 5f)
}

private fun DrawScope.drawComparisonBars(primary: Color, secondary: Color, tertiary: Color) {
    val barW = size.width * 0.18f
    drawRoundRect(primary.copy(alpha = 0.5f), Offset(size.width * 0.14f, size.height * 0.52f), Size(barW, size.height * 0.38f), CornerRadius(8f, 8f))
    drawRoundRect(secondary, Offset(size.width * 0.41f, size.height * 0.16f), Size(barW, size.height * 0.74f), CornerRadius(8f, 8f))
    drawRoundRect(tertiary.copy(alpha = 0.7f), Offset(size.width * 0.68f, size.height * 0.36f), Size(barW, size.height * 0.54f), CornerRadius(8f, 8f))
    drawLine(primary, Offset(size.width * 0.06f, size.height * 0.90f), Offset(size.width * 0.94f, size.height * 0.90f), strokeWidth = 4f)
}

private fun DrawScope.drawVerbBridge(primary: Color, secondary: Color, tertiary: Color) {
    drawRoundRect(primary.copy(alpha = 0.2f), Offset(size.width * 0.06f, size.height * 0.24f), Size(size.width * 0.34f, size.height * 0.52f), CornerRadius(12f, 12f))
    drawRoundRect(primary, Offset(size.width * 0.06f, size.height * 0.24f), Size(size.width * 0.34f, size.height * 0.52f), CornerRadius(12f, 12f), style = Stroke(4f))
    drawRoundRect(secondary.copy(alpha = 0.2f), Offset(size.width * 0.60f, size.height * 0.24f), Size(size.width * 0.34f, size.height * 0.52f), CornerRadius(12f, 12f))
    drawRoundRect(secondary, Offset(size.width * 0.60f, size.height * 0.24f), Size(size.width * 0.34f, size.height * 0.52f), CornerRadius(12f, 12f), style = Stroke(4f))
    drawArrow(Offset(size.width * 0.43f, size.height * 0.5f), Offset(size.width * 0.57f, size.height * 0.5f), tertiary, 5f)
}

private fun DrawScope.drawConditionFlow(primary: Color, secondary: Color, tertiary: Color) {
    val diamond = Path().apply {
        moveTo(size.width * 0.26f, size.height * 0.20f)
        lineTo(size.width * 0.44f, size.height * 0.50f)
        lineTo(size.width * 0.26f, size.height * 0.80f)
        lineTo(size.width * 0.08f, size.height * 0.50f)
        close()
    }
    drawPath(diamond, color = primary.copy(alpha = 0.22f))
    drawPath(diamond, color = primary, style = Stroke(width = 4f))
    drawArrow(Offset(size.width * 0.47f, size.height * 0.50f), Offset(size.width * 0.62f, size.height * 0.50f), secondary, 5f)
    drawRoundRect(tertiary.copy(alpha = 0.25f), Offset(size.width * 0.64f, size.height * 0.26f), Size(size.width * 0.30f, size.height * 0.48f), CornerRadius(12f, 12f))
    drawRoundRect(tertiary, Offset(size.width * 0.64f, size.height * 0.26f), Size(size.width * 0.30f, size.height * 0.48f), CornerRadius(12f, 12f), style = Stroke(4f))
}

private fun DrawScope.drawVoiceArrows(primary: Color, secondary: Color, tertiary: Color) {
    drawCircle(primary, size.minDimension * 0.16f, Offset(size.width * 0.22f, size.height * 0.34f))
    drawCircle(secondary, size.minDimension * 0.16f, Offset(size.width * 0.78f, size.height * 0.66f))
    drawArrow(Offset(size.width * 0.36f, size.height * 0.38f), Offset(size.width * 0.64f, size.height * 0.56f), tertiary, 5f)
    drawArrow(Offset(size.width * 0.64f, size.height * 0.70f), Offset(size.width * 0.36f, size.height * 0.52f), primary, 4f)
}

private fun DrawScope.drawTimelineGauge(primary: Color, secondary: Color, tertiary: Color) {
    val y = size.height * 0.52f
    drawLine(primary.copy(alpha = 0.4f), Offset(size.width * 0.10f, y), Offset(size.width * 0.90f, y), strokeWidth = 6f, cap = StrokeCap.Round)
    drawCircle(primary, 10f, Offset(size.width * 0.20f, y))
    drawCircle(secondary, 13f, Offset(size.width * 0.50f, y))
    drawCircle(tertiary, 10f, Offset(size.width * 0.80f, y))
    drawArrow(Offset(size.width * 0.24f, size.height * 0.28f), Offset(size.width * 0.46f, size.height * 0.28f), secondary, 4f)
    drawArrow(Offset(size.width * 0.54f, size.height * 0.76f), Offset(size.width * 0.76f, size.height * 0.76f), tertiary, 4f)
}

private fun DrawScope.drawKeigoSteps(primary: Color, secondary: Color, tertiary: Color) {
    // Upper bar = Sonkeigo (Opponent elevated), middle = Teineigo, lower = Kenjougo (Self humble)
    drawRoundRect(secondary, Offset(size.width * 0.14f, size.height * 0.14f), Size(size.width * 0.46f, size.height * 0.18f), CornerRadius(8f, 8f))
    drawRoundRect(tertiary.copy(alpha = 0.6f), Offset(size.width * 0.27f, size.height * 0.42f), Size(size.width * 0.46f, size.height * 0.18f), CornerRadius(8f, 8f))
    drawRoundRect(primary, Offset(size.width * 0.40f, size.height * 0.70f), Size(size.width * 0.46f, size.height * 0.18f), CornerRadius(8f, 8f))
    drawArrow(Offset(size.width * 0.82f, size.height * 0.60f), Offset(size.width * 0.82f, size.height * 0.16f), secondary, 5f)
    drawArrow(Offset(size.width * 0.18f, size.height * 0.40f), Offset(size.width * 0.18f, size.height * 0.84f), primary, 5f)
}
