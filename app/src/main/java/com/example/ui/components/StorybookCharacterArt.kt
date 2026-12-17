package com.example.ui.components

import androidx.compose.ui.geometry.CornerRadius
import androidx.compose.ui.geometry.Offset
import androidx.compose.ui.geometry.Size
import androidx.compose.ui.graphics.Color
import androidx.compose.ui.graphics.Path
import androidx.compose.ui.graphics.StrokeCap
import androidx.compose.ui.graphics.drawscope.DrawScope
import androidx.compose.ui.graphics.drawscope.Stroke
import androidx.compose.ui.text.TextMeasurer
import androidx.compose.ui.text.TextStyle
import androidx.compose.ui.text.drawText
import androidx.compose.ui.text.font.FontWeight
import androidx.compose.ui.unit.sp

private data class CharacterLook(
    val skin: Color,
    val hair: Color,
    val topColor: Color,
    val bottomColor: Color,
    val accent: Color,
    val hasGlasses: Boolean = false,
    val isFemale: Boolean = false,
    val longHair: Boolean = false,
    val isDoctor: Boolean = false,
    val hasCap: Boolean = false,
    val hasApron: Boolean = false,
    val isSenior: Boolean = false,
    val hasTie: Boolean = false
)

private fun lookFor(id: StoryCharacterId): CharacterLook = when (id) {
    StoryCharacterId.MILLER -> CharacterLook(
        skin = Color(0xFFFFDFC4), hair = Color(0xFF9E6B43), topColor = Color(0xFF284B7E),
        bottomColor = Color(0xFF37474F), accent = Color(0xFF90CAF9), hasTie = true
    )
    StoryCharacterId.YAMADA -> CharacterLook(
        skin = Color(0xFFFFDEC2), hair = Color(0xFF26262A), topColor = Color(0xFF455A64),
        bottomColor = Color(0xFF263238), accent = Color(0xFFB0BEC5), hasGlasses = true, hasTie = true
    )
    StoryCharacterId.TOMOKO -> CharacterLook(
        skin = Color(0xFFFFE0C8), hair = Color(0xFF4A2E23), topColor = Color(0xFFE07A5F),
        bottomColor = Color(0xFF6D4C41), accent = Color(0xFFFFF3E0), isFemale = true, hasApron = true
    )
    StoryCharacterId.SATO -> CharacterLook(
        skin = Color(0xFFFFE2CB), hair = Color(0xFF2C2627), topColor = Color(0xFFE57373),
        bottomColor = Color(0xFF37474F), accent = Color(0xFFFFCDD2), isFemale = true
    )
    StoryCharacterId.CARINA -> CharacterLook(
        skin = Color(0xFFF6D2B5), hair = Color(0xFF5D3A29), topColor = Color(0xFFF2A93B),
        bottomColor = Color(0xFF3949AB), accent = Color(0xFFFFF8E1), isFemale = true, longHair = true
    )
    StoryCharacterId.MARIA -> CharacterLook(
        skin = Color(0xFFF5CBA7), hair = Color(0xFF2D201D), topColor = Color(0xFF00897B),
        bottomColor = Color(0xFF263238), accent = Color(0xFFB2DFDB), isFemale = true, longHair = true
    )
    StoryCharacterId.SANTOS -> CharacterLook(
        skin = Color(0xFFE6B691), hair = Color(0xFF1F1C1D), topColor = Color(0xFF558B2F),
        bottomColor = Color(0xFF3E2723), accent = Color(0xFFC5E1A5)
    )
    StoryCharacterId.GUPTA -> CharacterLook(
        skin = Color(0xFFD19A72), hair = Color(0xFF1C1B1E), topColor = Color(0xFF880E4F),
        bottomColor = Color(0xFF263238), accent = Color(0xFFF8BBD0), hasGlasses = true, hasTie = true
    )
    StoryCharacterId.WAN -> CharacterLook(
        skin = Color(0xFFFFDFC4), hair = Color(0xFF222226), topColor = Color(0xFF42A5F5),
        bottomColor = Color(0xFF37474F), accent = Color(0xFFE3F2FD), hasGlasses = true
    )
    StoryCharacterId.KIMURA -> CharacterLook(
        skin = Color(0xFFFFE1C7), hair = Color(0xFF252328), topColor = Color(0xFF7E57C2),
        bottomColor = Color(0xFF311B92), accent = Color(0xFFD1C4E9), isFemale = true, longHair = true
    )
    StoryCharacterId.MATSUMOTO -> CharacterLook(
        skin = Color(0xFFFFDCB8), hair = Color(0xFF23252B), topColor = Color(0xFF2C3E50),
        bottomColor = Color(0xFF1C2833), accent = Color(0xFFAED6F1), hasTie = true
    )
    StoryCharacterId.RYOKO -> CharacterLook(
        skin = Color(0xFFFFE2CB), hair = Color(0xFF3B2822), topColor = Color(0xFFEC407A),
        bottomColor = Color(0xFF4A148C), accent = Color(0xFFFCE4EC), isFemale = true
    )
    StoryCharacterId.TAWAPON -> CharacterLook(
        skin = Color(0xFFE8BA95), hair = Color(0xFF1D1D22), topColor = Color(0xFF1E88E5),
        bottomColor = Color(0xFF37474F), accent = Color(0xFFFFCA28)
    )
    StoryCharacterId.KOBAYASHI -> CharacterLook(
        skin = Color(0xFFFFDEC2), hair = Color(0xFF2A2624), topColor = Color(0xFFFF7043),
        bottomColor = Color(0xFF3E2723), accent = Color(0xFFFFE0B2)
    )
    StoryCharacterId.SUZUKI -> CharacterLook(
        skin = Color(0xFFFFDFC4), hair = Color(0xFFCFD8DC), topColor = Color(0xFF43A047),
        bottomColor = Color(0xFF455A64), accent = Color(0xFFC8E6C9), isSenior = true, hasGlasses = true
    )
    StoryCharacterId.LEE -> CharacterLook(
        skin = Color(0xFFFFE0C5), hair = Color(0xFF242428), topColor = Color(0xFF66BB6A),
        bottomColor = Color(0xFF37474F), accent = Color(0xFFDCEDC8)
    )
    StoryCharacterId.JOSE -> CharacterLook(
        skin = Color(0xFFEDC2A0), hair = Color(0xFF2B201B), topColor = Color(0xFFFF8F00),
        bottomColor = Color(0xFF4E342E), accent = Color(0xFFFFECB3)
    )
    StoryCharacterId.DOCTOR -> CharacterLook(
        skin = Color(0xFFFFDFC4), hair = Color(0xFF372C28), topColor = Color(0xFFFFFFFF),
        bottomColor = Color(0xFF455A64), accent = Color(0xFF0288D1), isDoctor = true, hasGlasses = true, isFemale = true
    )
    StoryCharacterId.TAXI_DRIVER -> CharacterLook(
        skin = Color(0xFFFFDAB9), hair = Color(0xFF263238), topColor = Color(0xFF1A237E),
        bottomColor = Color(0xFF111827), accent = Color(0xFFFFFFFF), hasCap = true, hasTie = true
    )
    StoryCharacterId.BANK_STAFF -> CharacterLook(
        skin = Color(0xFFFFDFC4), hair = Color(0xFF262629), topColor = Color(0xFF00695C),
        bottomColor = Color(0xFF263238), accent = Color(0xFFB2DFDB), isFemale = true
    )
    StoryCharacterId.REAL_ESTATE -> CharacterLook(
        skin = Color(0xFFFFDEC2), hair = Color(0xFF26282E), topColor = Color(0xFF37474F),
        bottomColor = Color(0xFF1C262B), accent = Color(0xFF80CBC4), hasTie = true
    )
    StoryCharacterId.LIBRARY_STAFF -> CharacterLook(
        skin = Color(0xFFFFE2CB), hair = Color(0xFF3B2C28), topColor = Color(0xFF5C6BC0),
        bottomColor = Color(0xFF283593), accent = Color(0xFFE8EAF6), isFemale = true, hasGlasses = true
    )
    StoryCharacterId.CARETAKER -> CharacterLook(
        skin = Color(0xFFFFDAB9), hair = Color(0xFF90A4AE), topColor = Color(0xFF6D4C41),
        bottomColor = Color(0xFF3E2723), accent = Color(0xFFD7CCC8), isSenior = true
    )
    StoryCharacterId.TEACHER -> CharacterLook(
        skin = Color(0xFFFFE0C5), hair = Color(0xFF3B2E2B), topColor = Color(0xFF33691E),
        bottomColor = Color(0xFF1B5E20), accent = Color(0xFFDCEDC8), isFemale = true
    )
    StoryCharacterId.STYLIST -> CharacterLook(
        skin = Color(0xFFFFE1C7), hair = Color(0xFF6A1B4D), topColor = Color(0xFF263238),
        bottomColor = Color(0xFF1A1A1E), accent = Color(0xFFF48FB1), hasApron = true, isFemale = true
    )
    StoryCharacterId.BOSS -> CharacterLook(
        skin = Color(0xFFFFDCB8), hair = Color(0xFF455A64), topColor = Color(0xFF263238),
        bottomColor = Color(0xFF111827), accent = Color(0xFFCFD8DC), hasGlasses = true, hasTie = true
    )
    StoryCharacterId.EMCEE, StoryCharacterId.ANNOUNCER -> CharacterLook(
        skin = Color(0xFFFFDFC4), hair = Color(0xFF2B2626), topColor = Color(0xFF3F51B5),
        bottomColor = Color(0xFF1A237E), accent = Color(0xFFFFD54F), hasTie = true
    )
    StoryCharacterId.PROF_WIFE -> CharacterLook(
        skin = Color(0xFFFFE0C8), hair = Color(0xFF372C28), topColor = Color(0xFF7E57C2),
        bottomColor = Color(0xFF4527A0), accent = Color(0xFFEDE7F6), isFemale = true, hasApron = true
    )
    StoryCharacterId.CLERK, StoryCharacterId.STATION_STAFF -> CharacterLook(
        skin = Color(0xFFFFDFC4), hair = Color(0xFF252529), topColor = Color(0xFF00838F),
        bottomColor = Color(0xFF263238), accent = Color(0xFFE0F7FA), hasApron = id == StoryCharacterId.CLERK, hasCap = id == StoryCharacterId.STATION_STAFF
    )
    StoryCharacterId.WOMAN -> CharacterLook(
        skin = Color(0xFFFFE1C7), hair = Color(0xFF3B2822), topColor = Color(0xFFEC407A),
        bottomColor = Color(0xFF37474F), accent = Color(0xFFF8BBD0), isFemale = true
    )
    StoryCharacterId.MAN -> CharacterLook(
        skin = Color(0xFFFFDCB8), hair = Color(0xFF2E2E34), topColor = Color(0xFF546E7A),
        bottomColor = Color(0xFF263238), accent = Color(0xFFCFD8DC)
    )
}

internal fun DrawScope.drawStoryCharacter(
    actor: StoryActor,
    textMeasurer: TextMeasurer,
    accentColor: Color
) {
    val w = size.width
    val h = size.height
    val look = lookFor(actor.id)
    val cx = w * actor.xFraction
    val feetY = if (actor.pose == CharacterPose.SITTING) h * 0.80f else h * 0.85f
    val charH = h * 0.56f
    val dir = if (actor.facingRight) 1f else -1f
    val outline = Color(0xFF2B2420)

    // Soft ground shadow
    drawOval(
        Color.Black.copy(alpha = 0.14f),
        Offset(cx - w * 0.065f, feetY - h * 0.02f),
        Size(w * 0.13f, h * 0.045f)
    )

    val bowOffset = if (actor.pose == CharacterPose.BOWING) dir * w * 0.016f else 0f
    val torsoTopY = feetY - charH * 0.62f
    val headCenter = Offset(cx + bowOffset, feetY - charH * 0.78f)
    val headR = charH * 0.145f

    // Long hair back layer
    if (look.longHair) {
        drawRoundRect(
            look.hair,
            Offset(headCenter.x - headR * 1.15f, headCenter.y - headR * 0.4f),
            Size(headR * 2.3f, headR * 2.15f),
            CornerRadius(headR * 0.8f)
        )
    }

    // Legs / Skirt
    if (actor.pose != CharacterPose.SITTING) {
        if (look.isFemale) {
            val skirtPath = Path().apply {
                moveTo(cx - charH * 0.09f, feetY - charH * 0.34f)
                lineTo(cx + charH * 0.09f, feetY - charH * 0.34f)
                lineTo(cx + charH * 0.13f, feetY - charH * 0.12f)
                lineTo(cx - charH * 0.13f, feetY - charH * 0.12f)
                close()
            }
            drawPath(skirtPath, look.bottomColor)
            drawRect(look.skin, Offset(cx - charH * 0.06f, feetY - charH * 0.12f), Size(charH * 0.04f, charH * 0.10f))
            drawRect(look.skin, Offset(cx + charH * 0.02f, feetY - charH * 0.12f), Size(charH * 0.04f, charH * 0.10f))
        } else {
            drawRoundRect(look.bottomColor, Offset(cx - charH * 0.085f, feetY - charH * 0.34f), Size(charH * 0.07f, charH * 0.32f), CornerRadius(6f))
            drawRoundRect(look.bottomColor, Offset(cx + charH * 0.015f, feetY - charH * 0.34f), Size(charH * 0.07f, charH * 0.32f), CornerRadius(6f))
        }
        // Shoes
        drawRoundRect(Color(0xFF3E2723), Offset(cx - charH * 0.095f, feetY - charH * 0.035f), Size(charH * 0.085f, charH * 0.04f), CornerRadius(6f))
        drawRoundRect(Color(0xFF3E2723), Offset(cx + charH * 0.01f, feetY - charH * 0.035f), Size(charH * 0.085f, charH * 0.04f), CornerRadius(6f))
    }

    // Torso
    val torsoW = charH * 0.25f
    val torsoH = charH * 0.31f
    drawRoundRect(
        look.topColor,
        Offset(cx - torsoW / 2f + bowOffset * 0.5f, torsoTopY),
        Size(torsoW, torsoH),
        CornerRadius(14f)
    )
    drawRoundRect(
        outline,
        Offset(cx - torsoW / 2f + bowOffset * 0.5f, torsoTopY),
        Size(torsoW, torsoH),
        CornerRadius(14f),
        style = Stroke(2.2f)
    )

    // Tie / Apron / Doctor Stethoscope
    if (look.hasTie) {
        val tiePath = Path().apply {
            moveTo(cx + bowOffset * 0.5f, torsoTopY + 4f)
            lineTo(cx - charH * 0.025f + bowOffset * 0.5f, torsoTopY + torsoH * 0.52f)
            lineTo(cx + bowOffset * 0.5f, torsoTopY + torsoH * 0.68f)
            lineTo(cx + charH * 0.025f + bowOffset * 0.5f, torsoTopY + torsoH * 0.52f)
            close()
        }
        drawPath(tiePath, look.accent)
    }
    if (look.hasApron) {
        drawRoundRect(
            Color(0xFFFFFBF4),
            Offset(cx - torsoW * 0.34f, torsoTopY + torsoH * 0.28f),
            Size(torsoW * 0.68f, torsoH * 0.72f),
            CornerRadius(8f)
        )
    }
    if (look.isDoctor) {
        drawArc(
            Color(0xFF263238),
            startAngle = 20f,
            sweepAngle = 140f,
            useCenter = false,
            topLeft = Offset(cx - torsoW * 0.32f, torsoTopY - 4f),
            size = Size(torsoW * 0.64f, torsoH * 0.55f),
            style = Stroke(4f)
        )
    }

    // Pose-aware arm & hand
    val shoulder = Offset(cx + dir * torsoW * 0.36f + bowOffset * 0.4f, torsoTopY + torsoH * 0.18f)
    val handEnd = when (actor.pose) {
        CharacterPose.HANDING_ITEM, CharacterPose.POINTING -> Offset(cx + dir * torsoW * 1.05f, torsoTopY + torsoH * 0.34f)
        CharacterPose.PHONE_CALL -> Offset(headCenter.x + dir * headR * 0.88f, headCenter.y + headR * 0.1f)
        CharacterPose.HOLDING_THROAT -> Offset(headCenter.x + dir * headR * 0.2f, headCenter.y + headR * 1.08f)
        CharacterPose.TOASTING -> Offset(cx + dir * torsoW * 0.82f, torsoTopY - torsoH * 0.18f)
        CharacterPose.EXAMINING -> Offset(cx + dir * torsoW * 1.15f, torsoTopY + torsoH * 0.28f)
        CharacterPose.APPLAUSE -> Offset(cx + dir * torsoW * 0.62f, torsoTopY + torsoH * 0.05f)
        else -> Offset(cx + dir * torsoW * 0.55f, torsoTopY + torsoH * 0.62f)
    }
    drawLine(look.topColor, shoulder, handEnd, strokeWidth = charH * 0.068f, cap = StrokeCap.Round)
    drawCircle(look.skin, charH * 0.036f, handEnd)

    if (actor.pose == CharacterPose.PHONE_CALL) {
        drawRoundRect(
            Color(0xFF263238),
            Offset(handEnd.x - 4f, handEnd.y - 12f),
            Size(8f, 18f),
            CornerRadius(3f)
        )
    }

    // Head
    drawCircle(look.skin, headR, headCenter)
    drawCircle(outline, headR, headCenter, style = Stroke(2.2f))

    // Hair top
    drawArc(
        color = look.hair,
        startAngle = 185f,
        sweepAngle = 170f,
        useCenter = true,
        topLeft = Offset(headCenter.x - headR * 1.05f, headCenter.y - headR * 1.08f),
        size = Size(headR * 2.1f, headR * 1.45f)
    )

    if (look.hasCap) {
        drawRoundRect(
            Color(0xFF1A237E),
            Offset(headCenter.x - headR * 1.05f, headCenter.y - headR * 1.18f),
            Size(headR * 2.1f, headR * 0.58f),
            CornerRadius(8f)
        )
        drawRect(
            Color(0xFF1A237E),
            Offset(headCenter.x + (if (dir > 0) 0f else -headR * 1.35f), headCenter.y - headR * 0.72f),
            Size(headR * 1.35f, headR * 0.18f)
        )
    }

    // Eyes & expression
    val eyeY = headCenter.y - headR * 0.05f
    val eyeSpacing = headR * 0.34f
    val eyeCenterX = headCenter.x + dir * headR * 0.14f
    drawCircle(outline, headR * 0.09f, Offset(eyeCenterX - eyeSpacing, eyeY))
    drawCircle(outline, headR * 0.09f, Offset(eyeCenterX + eyeSpacing, eyeY))
    // Cheeks
    drawCircle(Color(0xFFFF8A80).copy(alpha = 0.38f), headR * 0.15f, Offset(eyeCenterX - eyeSpacing * 1.25f, eyeY + headR * 0.28f))
    drawCircle(Color(0xFFFF8A80).copy(alpha = 0.38f), headR * 0.15f, Offset(eyeCenterX + eyeSpacing * 1.25f, eyeY + headR * 0.28f))

    if (look.hasGlasses) {
        val gR = headR * 0.22f
        drawCircle(outline, gR, Offset(eyeCenterX - eyeSpacing, eyeY), style = Stroke(2f))
        drawCircle(outline, gR, Offset(eyeCenterX + eyeSpacing, eyeY), style = Stroke(2f))
        drawLine(outline, Offset(eyeCenterX - eyeSpacing + gR, eyeY), Offset(eyeCenterX + eyeSpacing - gR, eyeY), 2f)
    }

    // Mouth (happy vs worried)
    val mouthRect = Offset(eyeCenterX - headR * 0.18f, headCenter.y + headR * 0.30f)
    if (actor.pose == CharacterPose.HOLDING_THROAT) {
        drawArc(outline, 195f, 150f, false, mouthRect, Size(headR * 0.36f, headR * 0.22f), style = Stroke(2.2f))
    } else {
        drawArc(outline, 15f, 150f, false, mouthRect, Size(headR * 0.36f, headR * 0.24f), style = Stroke(2.2f))
    }

    // Name pill below character
    val nameMeasured = textMeasurer.measure(
        text = actor.id.labelJp,
        style = TextStyle(fontSize = 10.sp, fontWeight = FontWeight.Bold, color = Color.White)
    )
    val pillW = nameMeasured.size.width + 14f
    val pillH = nameMeasured.size.height + 6f
    val pillX = (cx - pillW / 2f).coerceIn(6f, w - pillW - 6f)
    val pillY = (feetY + 4f).coerceAtMost(h - pillH - 4f)
    drawRoundRect(
        color = Color(0xFF263238).copy(alpha = 0.86f),
        topLeft = Offset(pillX, pillY),
        size = Size(pillW, pillH),
        cornerRadius = CornerRadius(8f, 8f)
    )
    drawText(nameMeasured, topLeft = Offset(pillX + 7f, pillY + 3f))

    // Optional dialogue bubble above actor
    actor.speechBubble?.let { bubble ->
        val bMeasured = textMeasurer.measure(
            text = bubble,
            style = TextStyle(fontSize = 10.sp, fontWeight = FontWeight.SemiBold, color = Color(0xFF1F2937))
        )
        val bw = bMeasured.size.width + 14f
        val bh = bMeasured.size.height + 8f
        val bx = (cx - bw / 2f).coerceIn(6f, w - bw - 6f)
        val by = (headCenter.y - headR - bh - 10f).coerceAtLeast(h * 0.16f)
        drawRoundRect(
            color = Color.White.copy(alpha = 0.95f),
            topLeft = Offset(bx, by),
            size = Size(bw, bh),
            cornerRadius = CornerRadius(10f, 10f)
        )
        drawRoundRect(
            color = accentColor.copy(alpha = 0.75f),
            topLeft = Offset(bx, by),
            size = Size(bw, bh),
            cornerRadius = CornerRadius(10f, 10f),
            style = Stroke(2f)
        )
        drawText(bMeasured, topLeft = Offset(bx + 7f, by + 4f))
    }
}
