package com.example.ui.components

import androidx.compose.ui.geometry.CornerRadius
import androidx.compose.ui.geometry.Offset
import androidx.compose.ui.geometry.Size
import androidx.compose.ui.graphics.Brush
import androidx.compose.ui.graphics.Color
import androidx.compose.ui.graphics.Path
import androidx.compose.ui.graphics.drawscope.DrawScope
import androidx.compose.ui.graphics.drawscope.Stroke
import androidx.compose.ui.text.TextMeasurer
import androidx.compose.ui.text.TextStyle
import androidx.compose.ui.text.drawText
import androidx.compose.ui.text.font.FontWeight
import androidx.compose.ui.unit.sp

internal fun DrawScope.drawSceneBackdrop(
    backdrop: SceneBackdrop,
    textMeasurer: TextMeasurer
) {
    val w = size.width
    val h = size.height

    when (backdrop) {
        SceneBackdrop.COMPANY_LOBBY_SAKURA -> {
            drawRoomBase(Color(0xFFF6F2E9), Color(0xFFDCC7A6), 0.68f)
            // Glass entrance showing sakura trees outside
            drawRect(Color(0xFFCDE9F9), Offset(w * 0.14f, h * 0.10f), Size(w * 0.72f, h * 0.50f))
            drawCircle(Color(0xFFFFB7C5), w * 0.09f, Offset(w * 0.25f, h * 0.24f))
            drawCircle(Color(0xFFFFC8D6), w * 0.11f, Offset(w * 0.76f, h * 0.22f))
            drawRect(Color(0xFF795548), Offset(w * 0.45f, h * 0.20f), Size(w * 0.10f, h * 0.36f))
            drawSignBanner(textMeasurer, "IMC", Offset(w * 0.44f, h * 0.11f), Color(0xFF283593), Color.White)
            drawWindowFrame(Offset(w * 0.14f, h * 0.10f), Size(w * 0.72f, h * 0.50f), Color(0xFF8D6E63))
        }

        SceneBackdrop.APARTMENT_DOORWAY -> {
            drawRoomBase(Color(0xFFF4EDE1), Color(0xFFD4C4B0), 0.72f)
            // Apartment door with room plate 408
            drawRoundRect(Color(0xFF5D7A8C), Offset(w * 0.08f, h * 0.10f), Size(w * 0.28f, h * 0.62f), CornerRadius(6f))
            drawCircle(Color(0xFFFFD54F), w * 0.015f, Offset(w * 0.31f, h * 0.44f))
            drawSignBanner(textMeasurer, "408 山田", Offset(w * 0.13f, h * 0.16f), Color(0xFFFFF8E1), Color(0xFF3E2723))
            drawPottedPlant(Offset(w * 0.87f, h * 0.72f), h * 0.24f)
        }

        SceneBackdrop.DEPARTMENT_STORE_WINE -> {
            drawRoomBase(Color(0xFFFAF3EE), Color(0xFFE7D3C5), 0.66f)
            drawSignBanner(textMeasurer, "B1F ワイン売り場", Offset(w * 0.34f, h * 0.08f), Color(0xFF6A1B4D), Color.White)
            // Wine display rack
            drawRoundRect(Color(0xFF6D4C41), Offset(w * 0.08f, h * 0.18f), Size(w * 0.22f, h * 0.48f), CornerRadius(6f))
            for (r in 0..2) {
                val ry = h * (0.24f + r * 0.13f)
                drawLine(Color(0xFF4E342E), Offset(w * 0.09f, ry + h * 0.08f), Offset(w * 0.29f, ry + h * 0.08f), 4f)
                for (c in 0..3) {
                    drawRoundRect(
                        Color(if (c % 2 == 0) 0xFF33691E else 0xFF7B1FA2),
                        Offset(w * (0.11f + c * 0.045f), ry),
                        Size(w * 0.024f, h * 0.075f),
                        CornerRadius(4f)
                    )
                }
            }
            // Counter desk
            drawRect(Color(0xFF8D6E63), Offset(w * 0.36f, h * 0.56f), Size(w * 0.56f, h * 0.14f))
        }

        SceneBackdrop.MUSEUM_PHONE_SPLIT -> {
            // Left: Karina's room | Right: Museum desk
            drawSplitScene(Color(0xFFFFF8EE), Color(0xFFE8F1F5), Color(0xFFCFD8DC))
            // Right wall framed paintings & museum sign
            drawSignBanner(textMeasurer, "あすか美術館 10:00〜4:00", Offset(w * 0.55f, h * 0.08f), Color(0xFF00695C), Color.White)
            drawFramedArt(Offset(w * 0.80f, h * 0.20f), Size(w * 0.13f, h * 0.18f), Color(0xFFFFAB91))
            drawWallClock(Offset(w * 0.63f, h * 0.28f), w * 0.045f, 10, 0)
        }

        SceneBackdrop.TRAIN_PLATFORM_TICKET -> {
            drawSkyAndFloor(Color(0xFFD7EEFA), Color(0xFFDCD6CC), 0.66f)
            // Train car silhouette in background
            drawRoundRect(Color(0xFF1E88E5), Offset(w * 0.04f, h * 0.28f), Size(w * 0.44f, h * 0.36f), CornerRadius(10f))
            drawRect(Color(0xFFBBDEFB), Offset(w * 0.08f, h * 0.34f), Size(w * 0.10f, h * 0.12f))
            drawRect(Color(0xFFBBDEFB), Offset(w * 0.22f, h * 0.34f), Size(w * 0.10f, h * 0.12f))
            drawRect(Color(0xFFBBDEFB), Offset(w * 0.36f, h * 0.34f), Size(w * 0.08f, h * 0.12f))
            // Station board
            drawSignBanner(textMeasurer, "普通 → 甲子園 (350円)", Offset(w * 0.52f, h * 0.10f), Color(0xFF1565C0), Color.White)
            // Yellow tactile line
            drawRect(Color(0xFFFBC02D), Offset(0f, h * 0.68f), Size(w, h * 0.03f))
        }

        SceneBackdrop.OFFICE_HANAMI_POSTER -> {
            drawRoomBase(Color(0xFFF8F4ED), Color(0xFFDED2C1), 0.68f)
            // Large Osaka Castle Hanami poster on wall
            drawRoundRect(Color(0xFFFFF0F5), Offset(w * 0.34f, h * 0.10f), Size(w * 0.34f, h * 0.38f), CornerRadius(8f))
            drawCircle(Color(0xFFFFB7C5), w * 0.07f, Offset(w * 0.42f, h * 0.24f))
            drawCircle(Color(0xFFFFC1D3), w * 0.06f, Offset(w * 0.60f, h * 0.25f))
            // Castle roof silhouette
            drawRect(Color(0xFFECEFF1), Offset(w * 0.46f, h * 0.24f), Size(w * 0.10f, h * 0.16f))
            drawTriangle(Offset(w * 0.51f, h * 0.17f), w * 0.14f, h * 0.08f, Color(0xFF2E7D32))
            drawSignBanner(textMeasurer, "お花見・大阪城", Offset(w * 0.38f, h * 0.42f), Color(0xFFC2185B), Color.White)
        }

        SceneBackdrop.LIVING_ROOM_TEA_TABLE -> {
            drawRoomBase(Color(0xFFFFF6EB), Color(0xFFDFC7A9), 0.64f)
            // Shoji screen window
            drawShojiWindow(Offset(w * 0.08f, h * 0.10f), Size(w * 0.26f, h * 0.44f))
            // Hospitality low dining table
            drawRoundRect(Color(0xFF8D6E63), Offset(w * 0.26f, h * 0.58f), Size(w * 0.48f, h * 0.14f), CornerRadius(10f))
            drawPottedPlant(Offset(w * 0.88f, h * 0.64f), h * 0.26f)
        }

        SceneBackdrop.EVENING_LIVING_ROOM -> {
            drawRoomBase(Color(0xFFFBE9D7), Color(0xFFC9AC8D), 0.64f)
            // Window with warm orange twilight sky
            drawRect(
                Brush.verticalGradient(listOf(Color(0xFFFF8A65), Color(0xFFFFCC80))),
                Offset(w * 0.08f, h * 0.10f),
                Size(w * 0.24f, h * 0.34f)
            )
            drawWindowFrame(Offset(w * 0.08f, h * 0.10f), Size(w * 0.24f, h * 0.34f), Color(0xFF5D4037))
            drawWallClock(Offset(w * 0.50f, h * 0.18f), w * 0.048f, 6, 0)
            drawRoundRect(Color(0xFF795548), Offset(w * 0.22f, h * 0.58f), Size(w * 0.56f, h * 0.12f), CornerRadius(10f))
        }

        SceneBackdrop.HALLWAY_CONCERT_POSTER -> {
            drawRoomBase(Color(0xFFF2EFF7), Color(0xFFD5CEE0), 0.68f)
            drawRoundRect(Color(0xFF311B92), Offset(w * 0.37f, h * 0.10f), Size(w * 0.26f, h * 0.38f), CornerRadius(8f))
            drawSignBanner(textMeasurer, "♪ コンサート", Offset(w * 0.40f, h * 0.14f), Color(0xFFFFD54F), Color(0xFF311B92))
            drawCircle(Color(0xFFFFF176), w * 0.04f, Offset(w * 0.50f, h * 0.34f))
        }

        SceneBackdrop.SUPERMARKET_AISLE -> {
            drawRoomBase(Color(0xFFFFFBF4), Color(0xFFE0E0E0), 0.68f)
            drawSignBanner(textMeasurer, "アジアの食べ物 棚", Offset(w * 0.36f, h * 0.07f), Color(0xFFD84315), Color.White)
            // Right-side tall grocery shelf
            drawRoundRect(Color(0xFF8D6E63), Offset(w * 0.72f, h * 0.16f), Size(w * 0.23f, h * 0.52f), CornerRadius(6f))
            for (s in 0..2) {
                val sy = h * (0.27f + s * 0.14f)
                drawLine(Color(0xFF4E342E), Offset(w * 0.73f, sy), Offset(w * 0.94f, sy), 4f)
            }
        }

        SceneBackdrop.POST_OFFICE_COUNTER -> {
            drawRoomBase(Color(0xFFFFF5F5), Color(0xFFE5D4D4), 0.66f)
            drawSignBanner(textMeasurer, "〒 郵便局 • 航空便/船便", Offset(w * 0.32f, h * 0.08f), Color(0xFFC62828), Color.White)
            drawRect(Color(0xFFD7CCC8), Offset(w * 0.12f, h * 0.56f), Size(w * 0.76f, h * 0.16f))
            drawRect(Color(0xFFB71C1C), Offset(w * 0.12f, h * 0.56f), Size(w * 0.76f, h * 0.03f))
        }

        SceneBackdrop.APARTMENT_LOBBY_FESTIVAL -> {
            drawRoomBase(Color(0xFFF6EFE6), Color(0xFFD7C2AC), 0.68f)
            // Thought bubble of Kyoto Gion Festival float
            drawRoundRect(Color(0xFFFFF8E1), Offset(w * 0.36f, h * 0.09f), Size(w * 0.28f, h * 0.34f), CornerRadius(18f))
            drawRect(Color(0xFFB71C1C), Offset(w * 0.45f, h * 0.19f), Size(w * 0.10f, h * 0.15f))
            drawTriangle(Offset(w * 0.50f, h * 0.12f), w * 0.13f, h * 0.08f, Color(0xFF5D4037))
            drawSignBanner(textMeasurer, "祇園祭", Offset(w * 0.45f, h * 0.36f), Color(0xFFC62828), Color.White)
        }

        SceneBackdrop.RESTAURANT_CASH_REGISTER -> {
            drawRoomBase(Color(0xFFFFF3E0), Color(0xFFD7B899), 0.66f)
            // Warm restaurant menu board & payment counter
            drawRoundRect(Color(0xFF4E342E), Offset(w * 0.10f, h * 0.10f), Size(w * 0.38f, h * 0.24f), CornerRadius(8f))
            drawSignBanner(textMeasurer, "定食 850円 • 牛どん 400円", Offset(w * 0.12f, h * 0.16f), Color(0xFF6D4C41), Color(0xFFFFF8E1))
            // Payment counter on right
            drawRect(Color(0xFF8D6E63), Offset(w * 0.54f, h * 0.54f), Size(w * 0.38f, h * 0.18f))
            drawSignBanner(textMeasurer, "お会計 レジ", Offset(w * 0.66f, h * 0.42f), Color(0xFFE65100), Color.White)
        }

        SceneBackdrop.TAXI_INTERIOR_STREET -> {
            // Street view outside taxi windshield + taxi cabin frame
            drawSkyAndFloor(Color(0xFFCBE7F7), Color(0xFF90A4AE), 0.56f)
            // Flower shop building outside on right
            drawRoundRect(Color(0xFFFFF3E0), Offset(w * 0.68f, h * 0.22f), Size(w * 0.24f, h * 0.34f), CornerRadius(6f))
            drawRect(Color(0xFFE91E63), Offset(w * 0.66f, h * 0.20f), Size(w * 0.28f, h * 0.06f))
            drawSignBanner(textMeasurer, "花屋", Offset(w * 0.75f, h * 0.14f), Color(0xFFAD1457), Color.White)
            // Traffic light outside left
            drawRect(Color(0xFF37474F), Offset(w * 0.18f, h * 0.12f), Size(w * 0.15f, h * 0.08f))
            drawCircle(Color(0xFF4CAF50), w * 0.016f, Offset(w * 0.21f, h * 0.16f))
            drawCircle(Color(0xFFFFC107), w * 0.016f, Offset(w * 0.255f, h * 0.16f))
            drawCircle(Color(0xFFE53935), w * 0.016f, Offset(w * 0.30f, h * 0.16f))
            // Taxi interior frame & backseat
            drawRect(Color(0xFF263238), Offset(0f, h * 0.56f), Size(w, h * 0.44f))
            drawRoundRect(Color(0xFF37474F), Offset(w * 0.46f, h * 0.58f), Size(w * 0.48f, h * 0.36f), CornerRadius(14f))
            drawSignBanner(textMeasurer, "TAXI みどり町", Offset(w * 0.40f, h * 0.06f), Color(0xFF2E7D32), Color.White)
        }

        SceneBackdrop.MOVIE_THEATER_LOBBY -> {
            drawRoomBase(Color(0xFFEDE7F6), Color(0xFFD1C4E9), 0.68f)
            // Cinema marquee + movie poster
            drawSignBanner(textMeasurer, "映画館 • CINEMA", Offset(w * 0.35f, h * 0.08f), Color(0xFF4A148C), Color(0xFFFFD54F))
            drawRoundRect(Color(0xFF311B92), Offset(w * 0.08f, h * 0.18f), Size(w * 0.20f, h * 0.34f), CornerRadius(6f))
            drawCircle(Color(0xFFFFB74D), w * 0.04f, Offset(w * 0.18f, h * 0.31f))
            // Velvet rope & family conversation bubble
            drawRoundRect(Color(0xFFFFFDE7), Offset(w * 0.72f, h * 0.16f), Size(w * 0.22f, h * 0.22f), CornerRadius(12f))
            drawSignBanner(textMeasurer, "NY・ロンドン", Offset(w * 0.74f, h * 0.23f), Color(0xFF6A1B9A), Color.White)
        }

        SceneBackdrop.BANK_ATM_CORNER -> {
            drawRoomBase(Color(0xFFE8F5F3), Color(0xFFCFE0DC), 0.68f)
            drawSignBanner(textMeasurer, "BANK • ATM キャッシュコーナー", Offset(w * 0.28f, h * 0.08f), Color(0xFF00695C), Color.White)
            // ATM kiosk on left/center
            drawRoundRect(Color(0xFF00897B), Offset(w * 0.07f, h * 0.18f), Size(w * 0.22f, h * 0.56f), CornerRadius(10f))
            drawRoundRect(Color(0xFFE0F7FA), Offset(w * 0.095f, h * 0.23f), Size(w * 0.17f, h * 0.18f), CornerRadius(6f))
            drawRect(Color(0xFF263238), Offset(w * 0.11f, h * 0.45f), Size(w * 0.14f, h * 0.04f))
        }

        SceneBackdrop.CLINIC_EXAM_ROOM -> {
            drawRoomBase(Color(0xFFF3FAFC), Color(0xFFD5E6EC), 0.68f)
            drawSignBanner(textMeasurer, "診察室 • クリニック", Offset(w * 0.34f, h * 0.07f), Color(0xFF0277BD), Color.White)
            // Window with greenery
            drawRect(Color(0xFFC8E6C9), Offset(w * 0.06f, h * 0.12f), Size(w * 0.20f, h * 0.34f))
            drawWindowFrame(Offset(w * 0.06f, h * 0.12f), Size(w * 0.20f, h * 0.34f), Color(0xFF8D6E63))
            // Clinic desk & Tokyo business trip calendar
            drawRoundRect(Color(0xFFFFFFFF), Offset(w * 0.78f, h * 0.14f), Size(w * 0.16f, h * 0.24f), CornerRadius(6f))
            drawRect(Color(0xFFD32F2F), Offset(w * 0.78f, h * 0.14f), Size(w * 0.16f, h * 0.05f))
            drawSignBanner(textMeasurer, "東京出張", Offset(w * 0.79f, h * 0.25f), Color(0xFFE3F2FD), Color(0xFF0D47A1))
            drawRect(Color(0xFFBCAAA4), Offset(w * 0.42f, h * 0.56f), Size(w * 0.46f, h * 0.14f))
        }

        SceneBackdrop.LUNCH_BREAK_TABLE -> {
            drawRoomBase(Color(0xFFF6F8F2), Color(0xFFDCE4D5), 0.64f)
            drawSignBanner(textMeasurer, "昼休み • 趣味の話", Offset(w * 0.36f, h * 0.07f), Color(0xFF2E7D32), Color.White)
            // Breakroom window & long lunch table
            drawRect(Color(0xFFDDF3FF), Offset(w * 0.08f, h * 0.12f), Size(w * 0.22f, h * 0.32f))
            drawWindowFrame(Offset(w * 0.08f, h * 0.12f), Size(w * 0.22f, h * 0.32f), Color(0xFF90A4AE))
            drawRoundRect(Color(0xFFBCAAA4), Offset(w * 0.12f, h * 0.58f), Size(w * 0.76f, h * 0.14f), CornerRadius(10f))
        }

        SceneBackdrop.DINING_PARTY_CAKE -> {
            drawRoomBase(Color(0xFFFFF3EE), Color(0xFFE8CEBE), 0.62f)
            // Warm pendant lamp above dining table
            drawLine(Color(0xFF5D4037), Offset(w * 0.50f, 0f), Offset(w * 0.50f, h * 0.12f), 4f)
            drawTriangle(Offset(w * 0.50f, h * 0.09f), w * 0.14f, h * 0.08f, Color(0xFFFFB74D))
            // Festive tablecloth over dining table
            drawRoundRect(Color(0xFFFFF8E1), Offset(w * 0.14f, h * 0.56f), Size(w * 0.72f, h * 0.18f), CornerRadius(12f))
            drawRect(Color(0xFFF48FB1), Offset(w * 0.14f, h * 0.56f), Size(w * 0.72f, h * 0.04f))
        }

        SceneBackdrop.CAMPUS_MT_FUJI_DREAM -> {
            drawSkyAndFloor(Color(0xFFDCEEFB), Color(0xFFC8E6C9), 0.68f)
            // University building & courtyard bench
            drawRect(Color(0xFFEFEBE9), Offset(w * 0.06f, h * 0.20f), Size(w * 0.26f, h * 0.44f))
            drawRoundRect(Color(0xFF8D6E63), Offset(w * 0.20f, h * 0.62f), Size(w * 0.60f, h * 0.10f), CornerRadius(6f))
            // Dream cloud of Mt. Fuji
            drawRoundRect(Color.White, Offset(w * 0.34f, h * 0.07f), Size(w * 0.32f, h * 0.32f), CornerRadius(24f))
            drawTriangle(Offset(w * 0.50f, h * 0.12f), w * 0.22f, h * 0.20f, Color(0xFF3949AB))
            drawTriangle(Offset(w * 0.50f, h * 0.12f), w * 0.08f, h * 0.07f, Color.White)
            drawSignBanner(textMeasurer, "夏休み・富士山", Offset(w * 0.39f, h * 0.32f), Color(0xFF1565C0), Color.White)
        }

        SceneBackdrop.SOCCER_TV_LOUNGE -> {
            drawRoomBase(Color(0xFFF1F8E9), Color(0xFFD7E5CE), 0.66f)
            // Wide TV showing green soccer pitch
            drawRoundRect(Color(0xFF263238), Offset(w * 0.34f, h * 0.10f), Size(w * 0.32f, h * 0.32f), CornerRadius(8f))
            drawRect(Color(0xFF43A047), Offset(w * 0.36f, h * 0.13f), Size(w * 0.28f, h * 0.24f))
            drawCircle(Color.White, w * 0.02f, Offset(w * 0.50f, h * 0.25f), style = Stroke(2f))
            drawSignBanner(textMeasurer, "ワールドカップ", Offset(w * 0.38f, h * 0.38f), Color(0xFF1B5E20), Color.White)
        }

        SceneBackdrop.APARTMENT_INSPECTION -> {
            drawRoomBase(Color(0xFFF5F7F2), Color(0xFFDCE775).copy(alpha = 0.45f), 0.68f)
            // Tatami mat lines
            drawLine(Color(0xFF9E9D24), Offset(w * 0.10f, h * 0.78f), Offset(w * 0.90f, h * 0.78f), 3f)
            // Wide Oshiire closet on right
            drawRoundRect(Color(0xFFEFEBE9), Offset(w * 0.72f, h * 0.14f), Size(w * 0.22f, h * 0.52f), CornerRadius(4f))
            drawLine(Color(0xFF8D6E63), Offset(w * 0.83f, h * 0.14f), Offset(w * 0.83f, h * 0.66f), 4f)
            drawSignBanner(textMeasurer, "和室・押し入れ (5万円)", Offset(w * 0.32f, h * 0.08f), Color(0xFF00796B), Color.White)
        }

        SceneBackdrop.LIBRARY_PHONE_SPLIT -> {
            drawSplitScene(Color(0xFFFFF8E8), Color(0xFFE3F2FD), Color(0xFFBBDEFB))
            drawSignBanner(textMeasurer, "みどり図書館 • 12番バス", Offset(w * 0.55f, h * 0.08f), Color(0xFF0288D1), Color.White)
            // Bookshelf in library right side
            drawRect(Color(0xFF8D6E63), Offset(w * 0.80f, h * 0.20f), Size(w * 0.14f, h * 0.44f))
        }

        SceneBackdrop.MOVING_BOXES_ROOM -> {
            drawRoomBase(Color(0xFFFFF8EF), Color(0xFFE2C9A8), 0.68f)
            drawSignBanner(textMeasurer, "引っ越し準備", Offset(w * 0.40f, h * 0.08f), Color(0xFFEF6C00), Color.White)
            // Window
            drawRect(Color(0xFFD7EEFA), Offset(w * 0.08f, h * 0.14f), Size(w * 0.22f, h * 0.32f))
            drawWindowFrame(Offset(w * 0.08f, h * 0.14f), Size(w * 0.22f, h * 0.32f), Color(0xFF8D6E63))
        }

        SceneBackdrop.FAREWELL_IZAKAYA_PARTY -> {
            drawRoomBase(Color(0xFFFFF2EA), Color(0xFFD7B194), 0.62f)
            // Festive lantern & 送別会 banner
            drawSignBanner(textMeasurer, "祝 送別会 • グプタさん お元気で！", Offset(w * 0.22f, h * 0.07f), Color(0xFFC2185B), Color.White)
            drawCircle(Color(0xFFFF7043), w * 0.045f, Offset(w * 0.12f, h * 0.16f))
            drawCircle(Color(0xFFFFCA28), w * 0.045f, Offset(w * 0.88f, h * 0.16f))
            // Party banquet table
            drawRoundRect(Color(0xFF6D4C41), Offset(w * 0.12f, h * 0.56f), Size(w * 0.76f, h * 0.16f), CornerRadius(10f))
        }

        SceneBackdrop.TRASH_SORTING_AREA -> {
            drawSkyAndFloor(Color(0xFFE8F5E9), Color(0xFFCFD8DC), 0.68f)
            drawSignBanner(textMeasurer, "ごみ置き場 (燃える・瓶・缶)", Offset(w * 0.30f, h * 0.08f), Color(0xFF2E7D32), Color.White)
        }

        SceneBackdrop.CARPENTRY_BOOKSHELF_ROOM -> {
            drawRoomBase(Color(0xFFFFF5EB), Color(0xFFD7B89C), 0.68f)
            drawSignBanner(textMeasurer, "日曜大工 • 手作り本棚", Offset(w * 0.34f, h * 0.08f), Color(0xFF6D4C41), Color.White)
        }

        SceneBackdrop.SPORTS_CLUB_ENTRANCE -> {
            drawSkyAndFloor(Color(0xFFE0F7FA), Color(0xFFB2DFDB), 0.68f)
            drawSignBanner(textMeasurer, "スポーツクラブ・水泳", Offset(w * 0.34f, h * 0.08f), Color(0xFF00838F), Color.White)
        }

        SceneBackdrop.STATION_LOST_FOUND -> {
            drawRoomBase(Color(0xFFECEFF1), Color(0xFFCFD8DC), 0.66f)
            drawSignBanner(textMeasurer, "駅 忘れ物センター", Offset(w * 0.36f, h * 0.08f), Color(0xFF37474F), Color.White)
            drawRect(Color(0xFF90A4AE), Offset(w * 0.14f, h * 0.56f), Size(w * 0.72f, h * 0.14f))
        }

        SceneBackdrop.ENTRYWAY_QUAKE_PREP -> {
            drawRoomBase(Color(0xFFFFF3E0), Color(0xFFD7CCC8), 0.68f)
            drawSignBanner(textMeasurer, "地震のとき・非常袋", Offset(w * 0.36f, h * 0.08f), Color(0xFFC62828), Color.White)
        }

        SceneBackdrop.PC_INTERNET_LOUNGE -> {
            drawRoomBase(Color(0xFFEFF4FA), Color(0xFFD3DCE6), 0.66f)
            drawSignBanner(textMeasurer, "インターネット・家族写真", Offset(w * 0.32f, h * 0.08f), Color(0xFF1565C0), Color.White)
            drawRect(Color(0xFFBCAAA4), Offset(w * 0.18f, h * 0.56f), Size(w * 0.64f, h * 0.14f))
        }

        SceneBackdrop.PET_CARE_ROOM -> {
            drawRoomBase(Color(0xFFFFF9EE), Color(0xFFE5D2B5), 0.68f)
            drawSignBanner(textMeasurer, "愛犬ジョン・動物病院", Offset(w * 0.35f, h * 0.08f), Color(0xFFEF6C00), Color.White)
        }

        SceneBackdrop.STREET_BICYCLE_SIGN -> {
            drawSkyAndFloor(Color(0xFFE3F2FD), Color(0xFFB0BEC5), 0.68f)
            drawSignBanner(textMeasurer, "駐輪禁止", Offset(w * 0.43f, h * 0.10f), Color(0xFFC62828), Color.White)
        }

        SceneBackdrop.TEA_CEREMONY_TATAMI -> {
            drawRoomBase(Color(0xFFF6F4E8), Color(0xFFDCE775).copy(alpha = 0.5f), 0.68f)
            drawShojiWindow(Offset(w * 0.08f, h * 0.12f), Size(w * 0.24f, h * 0.42f))
            drawSignBanner(textMeasurer, "茶道 • お抹茶", Offset(w * 0.40f, h * 0.08f), Color(0xFF33691E), Color.White)
        }

        SceneBackdrop.LATE_OFFICE_DESK -> {
            drawRoomBase(Color(0xFFECEFF4), Color(0xFFC5CDD8), 0.66f)
            drawWallClock(Offset(w * 0.50f, h * 0.20f), w * 0.045f, 7, 30)
            drawRect(Color(0xFFA1887F), Offset(w * 0.18f, h * 0.56f), Size(w * 0.64f, h * 0.14f))
        }

        SceneBackdrop.PARK_INTERVIEW_WALK -> {
            drawSkyAndFloor(Color(0xFFD8F0FF), Color(0xFFA5D6A7), 0.66f)
            drawCircle(Color(0xFF66BB6A), w * 0.10f, Offset(w * 0.14f, h * 0.34f))
            drawCircle(Color(0xFF81C784), w * 0.09f, Offset(w * 0.86f, h * 0.34f))
            drawSignBanner(textMeasurer, "朝の散歩・健康習慣", Offset(w * 0.35f, h * 0.08f), Color(0xFF2E7D32), Color.White)
        }

        SceneBackdrop.KANSAI_AIRPORT_DECK -> {
            drawSkyAndFloor(Color(0xFFBBDEFB), Color(0xFF81D4FA), 0.58f)
            // Sea island & runway
            drawRoundRect(Color(0xFF90A4AE), Offset(w * 0.16f, h * 0.48f), Size(w * 0.68f, h * 0.12f), CornerRadius(12f))
            drawSignBanner(textMeasurer, "関西国際空港", Offset(w * 0.39f, h * 0.08f), Color(0xFF01579B), Color.White)
        }

        SceneBackdrop.TIDY_VS_MESSY_DESK -> {
            drawRoomBase(Color(0xFFF3F6F9), Color(0xFFD0D8E0), 0.66f)
            drawSignBanner(textMeasurer, "机の整理・片づけ", Offset(w * 0.36f, h * 0.08f), Color(0xFF00695C), Color.White)
            drawRect(Color(0xFFBCAAA4), Offset(w * 0.12f, h * 0.56f), Size(w * 0.76f, h * 0.14f))
        }

        SceneBackdrop.CLASSROOM_DOOR_DELAY -> {
            drawRoomBase(Color(0xFFFFF8EE), Color(0xFFD7C2A8), 0.68f)
            drawRect(Color(0xFF2E7D32), Offset(w * 0.54f, h * 0.14f), Size(w * 0.36f, h * 0.28f))
            drawSignBanner(textMeasurer, "遅れてすみません", Offset(w * 0.16f, h * 0.08f), Color(0xFF5D4037), Color.White)
        }

        SceneBackdrop.SCHOOL_SPORTS_DAY_VIEW -> {
            drawSkyAndFloor(Color(0xFFD6EEFF), Color(0xFFE6CEAC), 0.64f)
            drawSignBanner(textMeasurer, "学校の運動会", Offset(w * 0.39f, h * 0.08f), Color(0xFFE64A19), Color.White)
        }

        SceneBackdrop.CARETAKER_PARCEL_DESK -> {
            drawRoomBase(Color(0xFFF6EFE7), Color(0xFFD6C2B0), 0.66f)
            drawSignBanner(textMeasurer, "管理人室・荷物預かり", Offset(w * 0.33f, h * 0.08f), Color(0xFF6D4C41), Color.White)
            drawRect(Color(0xFF8D6E63), Offset(w * 0.16f, h * 0.56f), Size(w * 0.68f, h * 0.14f))
        }

        SceneBackdrop.HOUSE_SAVINGS_LOUNGE -> {
            drawRoomBase(Color(0xFFF5FAF8), Color(0xFFCDE0DA), 0.66f)
            drawSignBanner(textMeasurer, "将来の自分の家・貯金", Offset(w * 0.33f, h * 0.08f), Color(0xFF00796B), Color.White)
            drawRect(Color(0xFFBCAAA4), Offset(w * 0.18f, h * 0.56f), Size(w * 0.64f, h * 0.14f))
        }

        SceneBackdrop.MAGAZINE_TEACHER_TABLE -> {
            drawRoomBase(Color(0xFFFAF4FC), Color(0xFFE2D0E8), 0.66f)
            drawSignBanner(textMeasurer, "優しそうな先生", Offset(w * 0.38f, h * 0.08f), Color(0xFF7B1FA2), Color.White)
            drawRect(Color(0xFFBCAAA4), Offset(w * 0.20f, h * 0.56f), Size(w * 0.60f, h * 0.14f))
        }

        SceneBackdrop.HAIR_SALON_MIRROR -> {
            drawRoomBase(Color(0xFFFFF5F8), Color(0xFFE8D0D8), 0.68f)
            drawSignBanner(textMeasurer, "美容院 • カット", Offset(w * 0.38f, h * 0.08f), Color(0xFFAD1457), Color.White)
            drawRoundRect(Color(0xFFE1F5FE), Offset(w * 0.36f, h * 0.18f), Size(w * 0.28f, h * 0.36f), CornerRadius(12f))
        }

        SceneBackdrop.SPORTS_STADIUM_BENCH -> {
            drawSkyAndFloor(Color(0xFFE1F5FE), Color(0xFFEF9A9A), 0.66f)
            drawSignBanner(textMeasurer, "大会会場・ベンチ", Offset(w * 0.37f, h * 0.08f), Color(0xFFC62828), Color.White)
        }

        SceneBackdrop.KITCHEN_GAS_PHONE -> {
            drawSplitScene(Color(0xFFFFF8F2), Color(0xFFE8F4F8), Color(0xFFCFD8DC))
            drawSignBanner(textMeasurer, "修理サービスセンター", Offset(w * 0.56f, h * 0.08f), Color(0xFF00838F), Color.White)
        }

        SceneBackdrop.CAFE_ENGAGEMENT_CHAT -> {
            drawRoomBase(Color(0xFFFFF2F6), Color(0xFFE5C9D2), 0.64f)
            drawSignBanner(textMeasurer, "喫茶店・うれしいニュース", Offset(w * 0.32f, h * 0.08f), Color(0xFFD81B60), Color.White)
            drawRoundRect(Color(0xFF8D6E63), Offset(w * 0.22f, h * 0.58f), Size(w * 0.56f, h * 0.12f), CornerRadius(10f))
        }

        SceneBackdrop.MANAGER_OFFICE_LEAVE -> {
            drawRoomBase(Color(0xFFECEFF1), Color(0xFFCFD8DC), 0.66f)
            drawSignBanner(textMeasurer, "課長のデスク・休暇願い", Offset(w * 0.32f, h * 0.08f), Color(0xFF37474F), Color.White)
            drawRect(Color(0xFF8D6E63), Offset(w * 0.44f, h * 0.56f), Size(w * 0.44f, h * 0.14f))
        }

        SceneBackdrop.HOME_CALL_STUDY_HALL -> {
            drawSplitScene(Color(0xFFF3F2FA), Color(0xFFFFF7ED), Color(0xFFD7CCC8))
            drawSignBanner(textMeasurer, "先生のお宅へお電話", Offset(w * 0.56f, h * 0.08f), Color(0xFF4527A0), Color.White)
        }

        SceneBackdrop.AWARD_CEREMONY_STAGE -> {
            drawRoomBase(Color(0xFFFFF8E1), Color(0xFFD7B176), 0.72f)
            // Stage red curtains & banner
            drawRect(Color(0xFFB71C1C), Offset(0f, 0f), Size(w * 0.09f, h * 0.72f))
            drawRect(Color(0xFFB71C1C), Offset(w * 0.91f, 0f), Size(w * 0.09f, h * 0.72f))
            drawSignBanner(textMeasurer, "祝 優勝表彰式 • 感謝のスピーチ", Offset(w * 0.24f, h * 0.07f), Color(0xFFE65100), Color.White)
        }
    }
}

private fun DrawScope.drawRoomBase(wall: Color, floor: Color, horizon: Float) {
    drawRect(wall, Offset.Zero, Size(size.width, size.height * horizon))
    drawRect(floor, Offset(0f, size.height * horizon), Size(size.width, size.height * (1f - horizon)))
    drawLine(
        color = Color(0xFF8D6E63).copy(alpha = 0.45f),
        start = Offset(0f, size.height * horizon),
        end = Offset(size.width, size.height * horizon),
        strokeWidth = 3f
    )
}

private fun DrawScope.drawSkyAndFloor(sky: Color, ground: Color, horizon: Float) {
    drawRect(sky, Offset.Zero, Size(size.width, size.height * horizon))
    drawRect(ground, Offset(0f, size.height * horizon), Size(size.width, size.height * (1f - horizon)))
}

private fun DrawScope.drawSplitScene(leftBg: Color, rightBg: Color, floor: Color) {
    val w = size.width
    val h = size.height
    drawRect(leftBg, Offset.Zero, Size(w * 0.49f, h * 0.68f))
    drawRect(rightBg, Offset(w * 0.51f, 0f), Size(w * 0.49f, h * 0.68f))
    drawRect(floor, Offset(0f, h * 0.68f), Size(w, h * 0.32f))
    drawRect(Color(0xFF546E7A), Offset(w * 0.49f, 0f), Size(w * 0.02f, h))
}

internal fun DrawScope.drawSignBanner(
    textMeasurer: TextMeasurer,
    text: String,
    topLeft: Offset,
    bgColor: Color,
    fgColor: Color
) {
    val measured = textMeasurer.measure(
        text = text,
        style = TextStyle(fontSize = 11.sp, fontWeight = FontWeight.Bold, color = fgColor)
    )
    val padH = 10f
    val padV = 5f
    drawRoundRect(
        color = bgColor,
        topLeft = topLeft,
        size = Size(measured.size.width + padH * 2f, measured.size.height + padV * 2f),
        cornerRadius = CornerRadius(10f, 10f)
    )
    drawText(measured, topLeft = Offset(topLeft.x + padH, topLeft.y + padV))
}

private fun DrawScope.drawWindowFrame(topLeft: Offset, winSize: Size, frame: Color) {
    drawRect(frame, topLeft, winSize, style = Stroke(4f))
    drawLine(frame, Offset(topLeft.x + winSize.width / 2f, topLeft.y), Offset(topLeft.x + winSize.width / 2f, topLeft.y + winSize.height), 3f)
    drawLine(frame, Offset(topLeft.x, topLeft.y + winSize.height / 2f), Offset(topLeft.x + winSize.width, topLeft.y + winSize.height / 2f), 3f)
}

private fun DrawScope.drawShojiWindow(topLeft: Offset, winSize: Size) {
    drawRect(Color(0xFFFFFDF7), topLeft, winSize)
    drawRect(Color(0xFF8D6E63), topLeft, winSize, style = Stroke(4f))
    for (i in 1..2) {
        val x = topLeft.x + winSize.width * i / 3f
        drawLine(Color(0xFFBCAAA4), Offset(x, topLeft.y), Offset(x, topLeft.y + winSize.height), 2f)
    }
    for (j in 1..3) {
        val y = topLeft.y + winSize.height * j / 4f
        drawLine(Color(0xFFBCAAA4), Offset(topLeft.x, y), Offset(topLeft.x + winSize.width, y), 2f)
    }
}

private fun DrawScope.drawFramedArt(topLeft: Offset, artSize: Size, fill: Color) {
    drawRect(Color(0xFF6D4C41), topLeft, artSize)
    drawRect(fill, Offset(topLeft.x + 6f, topLeft.y + 6f), Size(artSize.width - 12f, artSize.height - 12f))
}

private fun DrawScope.drawWallClock(center: Offset, radius: Float, hour: Int, minute: Int) {
    drawCircle(Color.White, radius, center)
    drawCircle(Color(0xFF455A64), radius, center, style = Stroke(3f))
    val minAngle = Math.toRadians((minute * 6 - 90).toDouble())
    val hrAngle = Math.toRadians((((hour % 12) * 30 + minute * 0.5) - 90))
    drawLine(
        Color(0xFF263238),
        center,
        Offset(center.x + (radius * 0.52f * kotlin.math.cos(hrAngle)).toFloat(), center.y + (radius * 0.52f * kotlin.math.sin(hrAngle)).toFloat()),
        3f
    )
    drawLine(
        Color(0xFFD32F2F),
        center,
        Offset(center.x + (radius * 0.72f * kotlin.math.cos(minAngle)).toFloat(), center.y + (radius * 0.72f * kotlin.math.sin(minAngle)).toFloat()),
        2f
    )
}

private fun DrawScope.drawPottedPlant(baseCenter: Offset, height: Float) {
    drawRoundRect(
        Color(0xFFD87A4A),
        Offset(baseCenter.x - height * 0.16f, baseCenter.y - height * 0.34f),
        Size(height * 0.32f, height * 0.34f),
        CornerRadius(6f)
    )
    drawCircle(Color(0xFF43A047), height * 0.22f, Offset(baseCenter.x, baseCenter.y - height * 0.58f))
    drawCircle(Color(0xFF66BB6A), height * 0.16f, Offset(baseCenter.x - height * 0.14f, baseCenter.y - height * 0.48f))
    drawCircle(Color(0xFF66BB6A), height * 0.16f, Offset(baseCenter.x + height * 0.14f, baseCenter.y - height * 0.48f))
}

internal fun DrawScope.drawTriangle(peak: Offset, width: Float, height: Float, color: Color) {
    val path = Path().apply {
        moveTo(peak.x, peak.y)
        lineTo(peak.x - width / 2f, peak.y + height)
        lineTo(peak.x + width / 2f, peak.y + height)
        close()
    }
    drawPath(path, color)
}
