package com.example.ui.components

import android.content.Context
import androidx.annotation.DrawableRes
import androidx.compose.foundation.Image
import androidx.compose.foundation.background
import androidx.compose.foundation.layout.Arrangement
import androidx.compose.foundation.layout.Column
import androidx.compose.foundation.layout.Row
import androidx.compose.foundation.layout.Spacer
import androidx.compose.foundation.layout.aspectRatio
import androidx.compose.foundation.layout.fillMaxWidth
import androidx.compose.foundation.layout.height
import androidx.compose.foundation.layout.padding
import androidx.compose.foundation.shape.RoundedCornerShape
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
import androidx.compose.ui.res.painterResource
import androidx.compose.ui.text.font.FontWeight
import androidx.compose.ui.unit.dp
import androidx.compose.ui.unit.sp
import com.example.R
import com.example.model.MediaSlot
import com.example.ui.theme.JapaneseFontFamily
import com.example.ui.theme.MyanmarFontFamily

private enum class SceneStoryType {
    GREETING_BOW,
    CAFE_SHOPPING,
    STATION_TRAVEL,
    DESK_OFFICE,
    HOME_NEIGHBORHOOD,
    OUTDOORS_SEASON,
    CLINIC_CARE,
    COMMUNITY_CLASS
}

private fun sceneForChapter(chapterNumber: Int): SceneStoryType = when (chapterNumber) {
    1, 9, 20, 49, 50 -> SceneStoryType.GREETING_BOW
    2, 3, 6, 8, 11, 28 -> SceneStoryType.CAFE_SHOPPING
    4, 5, 13, 18, 23, 35, 42 -> SceneStoryType.STATION_TRAVEL
    7, 14, 15, 16, 21, 26, 29, 46, 48 -> SceneStoryType.DESK_OFFICE
    10, 22, 24, 30, 31, 40, 41 -> SceneStoryType.HOME_NEIGHBORHOOD
    12, 19, 25, 36, 43, 44, 47 -> SceneStoryType.OUTDOORS_SEASON
    17, 32, 34, 45 -> SceneStoryType.CLINIC_CARE
    else -> SceneStoryType.COMMUNITY_CLASS
}

private fun sceneDrawableName(scene: SceneStoryType): String = when (scene) {
    SceneStoryType.GREETING_BOW -> "img_scene_greeting_1797491469176"
    SceneStoryType.CAFE_SHOPPING -> "img_scene_cafe_shop_1797493416189"
    SceneStoryType.STATION_TRAVEL -> "img_scene_station_travel_1797493417027"
    SceneStoryType.DESK_OFFICE -> "img_scene_office_desk_1797493417238"
    SceneStoryType.HOME_NEIGHBORHOOD -> "img_scene_home_gift_1797493416295"
    SceneStoryType.OUTDOORS_SEASON -> "img_scene_outdoors_season_1797493454252"
    SceneStoryType.CLINIC_CARE -> "img_scene_clinic_care_1797493453545"
    SceneStoryType.COMMUNITY_CLASS -> "img_scene_classroom_study_1797493454944"
}

@DrawableRes
private fun resolveSceneDrawableRes(context: Context, scene: SceneStoryType): Int {
    val primaryId = context.resources.getIdentifier(
        sceneDrawableName(scene),
        "drawable",
        context.packageName
    )
    if (primaryId != 0) return primaryId
    val communityId = context.resources.getIdentifier(
        "img_scene_classroom_study_1797493454944",
        "drawable",
        context.packageName
    )
    return if (communityId != 0) communityId else R.drawable.img_hero_study
}

@Composable
fun ChapterVisualDiagram(
    chapterNumber: Int,
    slot: MediaSlot,
    modifier: Modifier = Modifier
) {
    val context = LocalContext.current
    val primary = MaterialTheme.colorScheme.primary
    val surfaceContainer = MaterialTheme.colorScheme.primaryContainer.copy(alpha = 0.30f)
    val onSurface = MaterialTheme.colorScheme.onSurface
    val scene = sceneForChapter(chapterNumber)
    val drawableId = remember(scene) { resolveSceneDrawableRes(context, scene) }

    Column(
        modifier = modifier
            .fillMaxWidth()
            .clip(RoundedCornerShape(14.dp))
            .background(surfaceContainer)
            .padding(12.dp)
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
                    text = "第${chapterNumber}課 シーン",
                    fontFamily = JapaneseFontFamily,
                    style = MaterialTheme.typography.labelSmall,
                    color = MaterialTheme.colorScheme.onPrimary,
                    modifier = Modifier.padding(horizontal = 8.dp, vertical = 3.dp)
                )
            }
            Spacer(modifier = Modifier.weight(0.05f))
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

        Image(
            painter = painterResource(id = drawableId),
            contentDescription = slot.titleMm,
            contentScale = ContentScale.Crop,
            modifier = Modifier
                .fillMaxWidth()
                .aspectRatio(16f / 9f)
                .clip(RoundedCornerShape(12.dp))
        )

        Spacer(modifier = Modifier.height(10.dp))

        Text(
            text = slot.titleMm,
            fontFamily = MyanmarFontFamily,
            style = MaterialTheme.typography.titleMedium,
            fontWeight = FontWeight.Bold,
            color = onSurface
        )
        Spacer(modifier = Modifier.height(2.dp))
        Text(
            text = sceneContextMm(chapterNumber, scene),
            fontFamily = MyanmarFontFamily,
            style = MaterialTheme.typography.bodyMedium,
            fontSize = 13.sp,
            color = MaterialTheme.colorScheme.onSurfaceVariant
        )
    }
}

private fun sceneContextMm(chapterNumber: Int, scene: SceneStoryType): String = when (scene) {
    SceneStoryType.GREETING_BOW -> "အခန်း $chapterNumber • တွေ့ဆုံနှုတ်ဆက်ခြင်း၊ မိတ်ဆက်စကားနှင့် ယဉ်ကျေးသော အပြုအမူ မြင်ကွင်း"
    SceneStoryType.CAFE_SHOPPING -> "အခန်း $chapterNumber • ဆိုင်/စားသောက်ဆိုင်တွင် မှာယူဝယ်ယူခြင်းနှင့် စကားပြောမြင်ကွင်း"
    SceneStoryType.STATION_TRAVEL -> "အခန်း $chapterNumber • ဘူတာရုံ၊ ရထားစီးသွားလာခြင်းနှင့် လမ်းညွှန်မေးမြန်းခြင်း မြင်ကွင်း"
    SceneStoryType.DESK_OFFICE -> "အခန်း $chapterNumber • ရုံးခန်း၊ စာကြည့်စားပွဲနှင့် နေ့စဉ်လုပ်ငန်းခွင် စကားပြောမြင်ကွင်း"
    SceneStoryType.HOME_NEIGHBORHOOD -> "အခန်း $chapterNumber • အိမ်ပတ်ဝန်းကျင်၊ လက်ဆောင်ပေးခြင်းနှင့် အိမ်နီးချင်း တွေ့ဆုံမြင်ကွင်း"
    SceneStoryType.OUTDOORS_SEASON -> "အခန်း $chapterNumber • ပြင်ပရာသီဥတု၊ သဘာဝရှုခင်းနှင့် အတွေ့အကြုံ မျှဝေခြင်း မြင်ကွင်း"
    SceneStoryType.CLINIC_CARE -> "အခန်း $chapterNumber • ဆေးခန်း၊ ကျန်းမာရေးအခြေအနေနှင့် အကြံပြုပြောဆိုခြင်း မြင်ကွင်း"
    SceneStoryType.COMMUNITY_CLASS -> "အခန်း $chapterNumber • စာသင်ခန်း၊ ရှင်းပြခြင်းနှင့် ဆွေးနွေးမေးမြန်းခြင်း မြင်ကွင်း"
}
