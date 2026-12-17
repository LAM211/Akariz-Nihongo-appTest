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

internal fun DrawScope.drawSceneProps(
    prop: SceneProp,
    textMeasurer: TextMeasurer
) {
    val w = size.width
    val h = size.height

    when (prop) {
        SceneProp.COFFEE_AND_SPOON -> {
            // Two coffee cups on saucers + gleaming silver spoon (Ch 7 explicit prop!)
            val tableY = h * 0.56f
            drawCoffeeCupAndSpoon(Offset(w * 0.43f, tableY), w * 0.045f)
            drawCoffeeCupAndSpoon(Offset(w * 0.57f, tableY), w * 0.045f)
        }

        SceneProp.GIFT_COFFEE_BOX -> {
            // Wrapped coffee gift box with red ribbon
            drawRoundRect(Color(0xFFFFE082), Offset(w * 0.45f, h * 0.48f), Size(w * 0.10f, h * 0.11f), CornerRadius(6f))
            drawRect(Color(0xFFD32F2F), Offset(w * 0.495f, h * 0.48f), Size(w * 0.012f, h * 0.11f))
            drawRect(Color(0xFFD32F2F), Offset(w * 0.45f, h * 0.525f), Size(w * 0.10f, h * 0.018f))
            drawSignBanner(textMeasurer, "コーヒー", Offset(w * 0.44f, h * 0.61f), Color(0xFF5D4037), Color.White)
        }

        SceneProp.WINE_BOTTLE_2500 -> {
            drawRoundRect(Color(0xFF33691E), Offset(w * 0.48f, h * 0.42f), Size(w * 0.036f, h * 0.14f), CornerRadius(6f))
            drawRect(Color(0xFF33691E), Offset(w * 0.491f, h * 0.36f), Size(w * 0.014f, h * 0.07f))
            drawRect(Color(0xFFFFF8E1), Offset(w * 0.483f, h * 0.46f), Size(w * 0.030f, h * 0.055f))
            drawSignBanner(textMeasurer, "日本 2,500円", Offset(w * 0.44f, h * 0.58f), Color(0xFF6A1B4D), Color.White)
        }

        SceneProp.CLOCK_10_4_MON -> {
            drawSignBanner(textMeasurer, "休館日: 月曜日", Offset(w * 0.62f, h * 0.38f), Color(0xFFFFEBEE), Color(0xFFC62828))
        }

        SceneProp.TRAIN_SIGN_FUTSU -> {
            drawRoundRect(Color(0xFF263238), Offset(w * 0.56f, h * 0.25f), Size(w * 0.22f, h * 0.09f), CornerRadius(6f))
            drawSignBanner(textMeasurer, "普通 甲子園ゆき", Offset(w * 0.58f, h * 0.265f), Color(0xFF1E88E5), Color.White)
        }

        SceneProp.OSAKA_CASTLE_POSTER -> {
            drawSignBanner(textMeasurer, "10:00 大阪城公園駅", Offset(w * 0.38f, h * 0.54f), Color(0xFFE91E63), Color.White)
        }

        SceneProp.EVENING_LAMP_6PM -> {
            drawCoffeeCupAndSpoon(Offset(w * 0.34f, h * 0.56f), w * 0.035f)
            drawCoffeeCupAndSpoon(Offset(w * 0.52f, h * 0.56f), w * 0.035f)
        }

        SceneProp.CONCERT_POSTER -> {
            drawRoundRect(Color(0xFFFFF8E1), Offset(w * 0.58f, h * 0.46f), Size(w * 0.09f, h * 0.12f), CornerRadius(4f))
            drawSignBanner(textMeasurer, "予定あり", Offset(w * 0.57f, h * 0.50f), Color(0xFF5E35B1), Color.White)
        }

        SceneProp.CHILI_SAUCE_SHELF -> {
            // Chili sauce bottle on top shelf of supermarket rack
            drawRoundRect(Color(0xFFD50000), Offset(w * 0.81f, h * 0.17f), Size(w * 0.036f, h * 0.095f), CornerRadius(6f))
            drawSignBanner(textMeasurer, "チリソース", Offset(w * 0.74f, h * 0.18f), Color(0xFFFFEBEE), Color(0xFFB71C1C))
        }

        SceneProp.PARCEL_AIRMAIL_PLANE -> {
            drawRoundRect(Color(0xFFD7A86E), Offset(w * 0.43f, h * 0.45f), Size(w * 0.14f, h * 0.11f), CornerRadius(4f))
            drawSignBanner(textMeasurer, "✈ 航空便 3,000円", Offset(w * 0.39f, h * 0.36f), Color(0xFF1565C0), Color.White)
        }

        SceneProp.GION_FESTIVAL_FLOAT -> {
            drawRoundRect(Color(0xFF263238), Offset(w * 0.41f, h * 0.50f), Size(w * 0.065f, h * 0.07f), CornerRadius(6f))
            drawCircle(Color(0xFF90CAF9), w * 0.018f, Offset(w * 0.442f, h * 0.535f))
        }

        SceneProp.CASH_REGISTER_RECEIPT -> {
            // Cash register on right counter + itemized receipt & coin tray (Ch 13)
            drawRoundRect(Color(0xFF37474F), Offset(w * 0.62f, h * 0.44f), Size(w * 0.12f, h * 0.11f), CornerRadius(6f))
            drawRect(Color(0xFFA5D6A7), Offset(w * 0.64f, h * 0.46f), Size(w * 0.08f, h * 0.035f))
            drawRect(Color.White, Offset(w * 0.56f, h * 0.49f), Size(w * 0.05f, h * 0.07f))
            drawSignBanner(textMeasurer, "別々会計", Offset(w * 0.54f, h * 0.58f), Color(0xFFE65100), Color.White)
        }

        SceneProp.TAXI_WHEEL_SIGNAL_FLOWERS -> {
            // Taxi steering wheel on left & meter (Ch 14)
            drawCircle(Color(0xFF111827), w * 0.055f, Offset(w * 0.30f, h * 0.68f), style = Stroke(7f))
            drawSignBanner(textMeasurer, "実車 1,800円", Offset(w * 0.39f, h * 0.60f), Color(0xFF2E7D32), Color.White)
        }

        SceneProp.CINEMA_TICKETS_POSTER -> {
            // Two movie tickets in hands (Ch 15)
            drawRoundRect(Color(0xFFFFD54F), Offset(w * 0.46f, h * 0.50f), Size(w * 0.06f, h * 0.045f), CornerRadius(3f))
            drawRoundRect(Color(0xFFFFB74D), Offset(w * 0.49f, h * 0.52f), Size(w * 0.06f, h * 0.045f), CornerRadius(3f))
        }

        SceneProp.ATM_MACHINE_CARD -> {
            // Cash card + keypad highlight on ATM (Ch 16)
            drawRoundRect(Color(0xFF29B6F6), Offset(w * 0.35f, h * 0.47f), Size(w * 0.065f, h * 0.055f), CornerRadius(4f))
            drawSignBanner(textMeasurer, "引き出し・暗証番号", Offset(w * 0.06f, h * 0.49f), Color(0xFF00695C), Color.White)
        }

        SceneProp.STETHOSCOPE_TOKYO_CALENDAR -> {
            // Clinic desk chart, medicine bottle & Tokyo business trip briefcase (Ch 17)
            drawRoundRect(Color.White, Offset(w * 0.48f, h * 0.52f), Size(w * 0.09f, h * 0.05f), CornerRadius(4f))
            drawRoundRect(Color(0xFF0288D1), Offset(w * 0.60f, h * 0.49f), Size(w * 0.035f, h * 0.07f), CornerRadius(4f))
            drawRoundRect(Color(0xFF3E2723), Offset(w * 0.14f, h * 0.68f), Size(w * 0.10f, h * 0.12f), CornerRadius(6f))
        }

        SceneProp.BENTO_HORSE_PHOTO -> {
            // Lunch bento boxes + chopsticks/spoons + horse photo (Ch 18)
            drawRoundRect(Color(0xFFD84315), Offset(w * 0.18f, h * 0.55f), Size(w * 0.08f, h * 0.055f), CornerRadius(4f))
            drawRoundRect(Color(0xFF43A047), Offset(w * 0.72f, h * 0.55f), Size(w * 0.08f, h * 0.055f), CornerRadius(4f))
            // Horse photo card held in middle
            drawRoundRect(Color.White, Offset(w * 0.45f, h * 0.43f), Size(w * 0.11f, h * 0.11f), CornerRadius(4f))
            drawSignBanner(textMeasurer, "馬の写真", Offset(w * 0.455f, h * 0.46f), Color(0xFF6D4C41), Color.White)
        }

        SceneProp.CAKE_PLATES_UTENSILS -> {
            // Whole & sliced strawberry cake + plates + forks/spoons + apples + water (Ch 19)
            drawRoundRect(Color(0xFFFFF8E1), Offset(w * 0.42f, h * 0.48f), Size(w * 0.16f, h * 0.08f), CornerRadius(6f))
            drawRect(Color(0xFFF48FB1), Offset(w * 0.42f, h * 0.51f), Size(w * 0.16f, h * 0.02f))
            // Strawberries on cake
            drawCircle(Color(0xFFD50000), w * 0.012f, Offset(w * 0.45f, h * 0.475f))
            drawCircle(Color(0xFFD50000), w * 0.012f, Offset(w * 0.50f, h * 0.475f))
            drawCircle(Color(0xFFD50000), w * 0.012f, Offset(w * 0.55f, h * 0.475f))
            // Plates + utensils + apple
            drawOval(Color.White, Offset(w * 0.30f, h * 0.53f), Size(w * 0.07f, h * 0.03f))
            drawOval(Color.White, Offset(w * 0.64f, h * 0.53f), Size(w * 0.07f, h * 0.03f))
            drawLine(Color(0xFF90A4AE), Offset(w * 0.72f, h * 0.52f), Offset(w * 0.75f, h * 0.55f), 3f)
            drawCircle(Color(0xFFE53935), w * 0.016f, Offset(w * 0.24f, h * 0.53f))
        }

        SceneProp.MT_FUJI_AUGUST_BUBBLE -> {
            drawSignBanner(textMeasurer, "8月 登山プラン", Offset(w * 0.42f, h * 0.52f), Color(0xFF1565C0), Color.White)
        }

        SceneProp.SOCCER_TV_SCREEN -> {
            drawCircle(Color.White, w * 0.035f, Offset(w * 0.50f, h * 0.64f))
            drawCircle(Color(0xFF263238), w * 0.035f, Offset(w * 0.50f, h * 0.64f), style = Stroke(3f))
        }

        SceneProp.FLOORPLAN_TATAMI_CLOSET -> {
            drawRoundRect(Color.White, Offset(w * 0.40f, h * 0.47f), Size(w * 0.11f, h * 0.10f), CornerRadius(4f))
            drawSignBanner(textMeasurer, "DK・和室 間取り", Offset(w * 0.38f, h * 0.58f), Color(0xFF00796B), Color.White)
        }

        SceneProp.BUS_12_LIBRARY_MAP -> {
            drawRoundRect(Color.White, Offset(w * 0.55f, h * 0.42f), Size(w * 0.18f, h * 0.14f), CornerRadius(6f))
            drawSignBanner(textMeasurer, "12番バス → 公園 → 図書館", Offset(w * 0.53f, h * 0.58f), Color(0xFF0288D1), Color.White)
        }

        SceneProp.MOVING_BOXES_TAPE -> {
            // Stacked cardboard moving boxes + packing tape (Ch 24)
            drawRoundRect(Color(0xFFD7A86E), Offset(w * 0.40f, h * 0.58f), Size(w * 0.16f, h * 0.18f), CornerRadius(4f))
            drawRoundRect(Color(0xFFC8965E), Offset(w * 0.43f, h * 0.43f), Size(w * 0.12f, h * 0.15f), CornerRadius(4f))
            drawRect(Color(0xFF8D6E63), Offset(w * 0.40f, h * 0.65f), Size(w * 0.16f, h * 0.025f))
            drawSignBanner(textMeasurer, "引っ越し荷物", Offset(w * 0.41f, h * 0.78f), Color(0xFFEF6C00), Color.White)
        }

        SceneProp.SOBETSUKAI_BANNER_GLASSES -> {
            // Farewell toast glasses + flower bouquet for Gupta (Ch 25)
            drawRoundRect(Color(0xFFFFD54F), Offset(w * 0.36f, h * 0.49f), Size(w * 0.025f, h * 0.06f), CornerRadius(4f))
            drawRoundRect(Color(0xFFFFD54F), Offset(w * 0.50f, h * 0.47f), Size(w * 0.025f, h * 0.06f), CornerRadius(4f))
            drawRoundRect(Color(0xFFFFD54F), Offset(w * 0.64f, h * 0.49f), Size(w * 0.025f, h * 0.06f), CornerRadius(4f))
            drawCircle(Color(0xFFF06292), w * 0.026f, Offset(w * 0.50f, h * 0.61f))
            drawCircle(Color(0xFFFFB74D), w * 0.020f, Offset(w * 0.47f, h * 0.62f))
        }

        SceneProp.SORTED_TRASH_BINS -> {
            drawRoundRect(Color(0xFFE53935), Offset(w * 0.44f, h * 0.50f), Size(w * 0.07f, h * 0.16f), CornerRadius(6f))
            drawRoundRect(Color(0xFF1E88E5), Offset(w * 0.53f, h * 0.50f), Size(w * 0.07f, h * 0.16f), CornerRadius(6f))
            drawSignBanner(textMeasurer, "燃える・瓶缶", Offset(w * 0.43f, h * 0.68f), Color(0xFF2E7D32), Color.White)
        }

        SceneProp.HANDMADE_BOOKSHELF_TOOLS -> {
            drawRoundRect(Color(0xFF8D6E63), Offset(w * 0.43f, h * 0.34f), Size(w * 0.14f, h * 0.34f), CornerRadius(4f))
            drawRect(Color(0xFF5D4037), Offset(w * 0.45f, h * 0.43f), Size(w * 0.10f, h * 0.02f))
            drawRect(Color(0xFF5D4037), Offset(w * 0.45f, h * 0.55f), Size(w * 0.10f, h * 0.02f))
        }

        SceneProp.SWIM_BAG_POOL_SIGN -> {
            drawRoundRect(Color(0xFF00ACC1), Offset(w * 0.52f, h * 0.54f), Size(w * 0.09f, h * 0.08f), CornerRadius(8f))
            drawSignBanner(textMeasurer, "週2回 水泳", Offset(w * 0.44f, h * 0.65f), Color(0xFF00838F), Color.White)
        }

        SceneProp.LOST_BLACK_BAG_SHELF -> {
            drawRoundRect(Color(0xFF212121), Offset(w * 0.46f, h * 0.46f), Size(w * 0.09f, h * 0.09f), CornerRadius(6f))
            drawSignBanner(textMeasurer, "あみ棚・黒いかばん", Offset(w * 0.40f, h * 0.58f), Color(0xFF37474F), Color.White)
        }

        SceneProp.QUAKE_NOTICE_EMERGENCY_BAG -> {
            drawRoundRect(Color(0xFFD32F2F), Offset(w * 0.46f, h * 0.52f), Size(w * 0.09f, h * 0.13f), CornerRadius(8f))
            drawSignBanner(textMeasurer, "非常袋・懐中電灯", Offset(w * 0.41f, h * 0.68f), Color(0xFFC62828), Color.White)
        }

        SceneProp.LAPTOP_FAMILY_PHOTO -> {
            drawRoundRect(Color(0xFF37474F), Offset(w * 0.44f, h * 0.46f), Size(w * 0.12f, h * 0.09f), CornerRadius(4f))
            drawRect(Color(0xFFE3F2FD), Offset(w * 0.455f, h * 0.475f), Size(w * 0.09f, h * 0.06f))
        }

        SceneProp.DOG_JOHN_FOOD_BOWL -> {
            // Dog silhouette & untouched food bowl
            drawOval(Color(0xFFD7A86E), Offset(w * 0.44f, h * 0.58f), Size(w * 0.10f, h * 0.08f))
            drawCircle(Color(0xFFD7A86E), w * 0.032f, Offset(w * 0.53f, h * 0.56f))
            drawOval(Color(0xFFE53935), Offset(w * 0.48f, h * 0.69f), Size(w * 0.06f, h * 0.03f))
        }

        SceneProp.CHURIN_KINSHI_SIGN -> {
            drawRect(Color(0xFF546E7A), Offset(w * 0.495f, h * 0.25f), Size(w * 0.014f, h * 0.42f))
            drawCircle(Color(0xFFD50000), w * 0.055f, Offset(w * 0.502f, h * 0.30f), style = Stroke(8f))
        }

        SceneProp.MATCHA_BOWL_SWEETS -> {
            drawOval(Color(0xFF2E7D32), Offset(w * 0.45f, h * 0.56f), Size(w * 0.075f, h * 0.05f))
            drawCircle(Color(0xFFF48FB1), w * 0.02f, Offset(w * 0.56f, h * 0.58f))
        }

        SceneProp.OFFICE_DOCUMENTS_TEA -> {
            drawRect(Color.White, Offset(w * 0.44f, h * 0.48f), Size(w * 0.10f, h * 0.07f))
            drawCoffeeCupAndSpoon(Offset(w * 0.58f, h * 0.54f), w * 0.035f)
        }

        SceneProp.MIC_WALKING_SHOES -> {
            drawCircle(Color(0xFF263238), w * 0.018f, Offset(w * 0.48f, h * 0.46f))
            drawLine(Color(0xFF455A64), Offset(w * 0.48f, h * 0.46f), Offset(w * 0.45f, h * 0.55f), 4f)
        }

        SceneProp.KANSAI_AIRPORT_ISLAND_PLANE -> {
            drawRoundRect(Color.White, Offset(w * 0.42f, h * 0.28f), Size(w * 0.14f, h * 0.04f), CornerRadius(8f))
            drawTriangle(Offset(w * 0.50f, h * 0.22f), w * 0.05f, h * 0.07f, Color(0xFF0288D1))
        }

        SceneProp.CLEAN_DESK_FOLDERS -> {
            drawRoundRect(Color(0xFF26A69A), Offset(w * 0.52f, h * 0.46f), Size(w * 0.08f, h * 0.09f), CornerRadius(4f))
            drawRoundRect(Color(0xFF42A5F5), Offset(w * 0.61f, h * 0.46f), Size(w * 0.08f, h * 0.09f), CornerRadius(4f))
        }

        SceneProp.STOPPED_TRAIN_BUBBLE -> {
            drawSignBanner(textMeasurer, "事故・電車ストップ", Offset(w * 0.39f, h * 0.48f), Color(0xFFC62828), Color.White)
        }

        SceneProp.UNDOKAI_FLAGS -> {
            drawTriangle(Offset(w * 0.25f, h * 0.24f), w * 0.05f, h * 0.06f, Color(0xFFE53935))
            drawTriangle(Offset(w * 0.40f, h * 0.24f), w * 0.05f, h * 0.06f, Color(0xFFFFD54F))
            drawTriangle(Offset(w * 0.55f, h * 0.24f), w * 0.05f, h * 0.06f, Color(0xFF43A047))
            drawTriangle(Offset(w * 0.70f, h * 0.24f), w * 0.05f, h * 0.06f, Color(0xFF1E88E5))
        }

        SceneProp.WRAPPED_PARCEL_KEYS -> {
            drawRoundRect(Color(0xFFFFE0B2), Offset(w * 0.45f, h * 0.46f), Size(w * 0.10f, h * 0.09f), CornerRadius(6f))
            drawRect(Color(0xFF8D6E63), Offset(w * 0.495f, h * 0.46f), Size(w * 0.01f, h * 0.09f))
        }

        SceneProp.PIGGY_BANK_HOUSE_BUBBLE -> {
            drawOval(Color(0xFFF48FB1), Offset(w * 0.46f, h * 0.48f), Size(w * 0.09f, h * 0.08f))
            drawSignBanner(textMeasurer, "自分の家", Offset(w * 0.44f, h * 0.34f), Color(0xFF00796B), Color.White)
        }

        SceneProp.MAGAZINE_PORTRAIT -> {
            drawRoundRect(Color.White, Offset(w * 0.43f, h * 0.48f), Size(w * 0.14f, h * 0.08f), CornerRadius(4f))
            drawCircle(Color(0xFFFFE0B2), w * 0.02f, Offset(w * 0.50f, h * 0.515f))
        }

        SceneProp.SALON_SCISSORS_MIRROR_PHOTO -> {
            drawRoundRect(Color(0xFFFFF8E1), Offset(w * 0.48f, h * 0.46f), Size(w * 0.08f, h * 0.07f), CornerRadius(4f))
            drawSignBanner(textMeasurer, "3cm カット", Offset(w * 0.44f, h * 0.58f), Color(0xFFAD1457), Color.White)
        }

        SceneProp.STADIUM_TRACK_HOLD_STOMACH -> {
            drawSignBanner(textMeasurer, "試合前・おなかが…", Offset(w * 0.42f, h * 0.56f), Color(0xFFC62828), Color.White)
        }

        SceneProp.GAS_STOVE_REPAIR_VAN -> {
            drawRoundRect(Color(0xFFCFD8DC), Offset(w * 0.08f, h * 0.48f), Size(w * 0.16f, h * 0.14f), CornerRadius(6f))
            drawSignBanner(textMeasurer, "10分前に出発", Offset(w * 0.40f, h * 0.52f), Color(0xFF00838F), Color.White)
        }

        SceneProp.ENGAGEMENT_RING_BUBBLE -> {
            drawCircle(Color(0xFFFFD54F), w * 0.026f, Offset(w * 0.50f, h * 0.36f), style = Stroke(4f))
            drawCircle(Color(0xFF29B6F6), w * 0.012f, Offset(w * 0.50f, h * 0.33f))
        }

        SceneProp.AIRPORT_PARENTS_BUBBLE -> {
            drawSignBanner(textMeasurer, "✈ 金曜日 空港へ迎え", Offset(w * 0.38f, h * 0.42f), Color(0xFF37474F), Color.White)
        }

        SceneProp.TRIP_SUITCASE_CALL -> {
            drawRoundRect(Color(0xFF4527A0), Offset(w * 0.12f, h * 0.54f), Size(w * 0.09f, h * 0.15f), CornerRadius(6f))
        }

        SceneProp.TROPHY_PODIUM_CONFETTI -> {
            // Gold trophy + celebration confetti
            drawRoundRect(Color(0xFFFFB300), Offset(w * 0.47f, h * 0.42f), Size(w * 0.06f, h * 0.09f), CornerRadius(8f))
            drawRect(Color(0xFF5D4037), Offset(w * 0.46f, h * 0.52f), Size(w * 0.08f, h * 0.03f))
            drawCircle(Color(0xFFE91E63), w * 0.01f, Offset(w * 0.22f, h * 0.28f))
            drawCircle(Color(0xFF4CAF50), w * 0.01f, Offset(w * 0.44f, h * 0.22f))
            drawCircle(Color(0xFF29B6F6), w * 0.01f, Offset(w * 0.78f, h * 0.26f))
        }
    }
}

private fun DrawScope.drawCoffeeCupAndSpoon(center: Offset, r: Float) {
    // Saucer
    drawOval(Color.White, Offset(center.x - r * 1.1f, center.y + r * 0.15f), Size(r * 2.2f, r * 0.55f))
    // Cup
    drawRoundRect(Color(0xFFFFF8E1), Offset(center.x - r * 0.65f, center.y - r * 0.5f), Size(r * 1.3f, r * 0.85f), CornerRadius(6f))
    drawCircle(Color(0xFF6D4C41), r * 0.4f, Offset(center.x, center.y - r * 0.35f))
    // Gleaming silver spoon on saucer
    drawLine(
        Color(0xFFB0BEC5),
        Offset(center.x + r * 0.45f, center.y + r * 0.32f),
        Offset(center.x + r * 1.25f, center.y + r * 0.18f),
        strokeWidth = 3.5f,
        cap = StrokeCap.Round
    )
    drawOval(Color(0xFFCFD8DC), Offset(center.x + r * 1.12f, center.y + r * 0.10f), Size(r * 0.42f, r * 0.24f))
}
