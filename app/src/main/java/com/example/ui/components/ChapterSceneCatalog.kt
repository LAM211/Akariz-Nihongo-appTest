package com.example.ui.components

import androidx.compose.ui.graphics.Color

enum class SceneBackdrop {
    COMPANY_LOBBY_SAKURA,
    APARTMENT_DOORWAY,
    DEPARTMENT_STORE_WINE,
    MUSEUM_PHONE_SPLIT,
    TRAIN_PLATFORM_TICKET,
    OFFICE_HANAMI_POSTER,
    LIVING_ROOM_TEA_TABLE,
    EVENING_LIVING_ROOM,
    HALLWAY_CONCERT_POSTER,
    SUPERMARKET_AISLE,
    POST_OFFICE_COUNTER,
    APARTMENT_LOBBY_FESTIVAL,
    RESTAURANT_CASH_REGISTER,
    TAXI_INTERIOR_STREET,
    MOVIE_THEATER_LOBBY,
    BANK_ATM_CORNER,
    CLINIC_EXAM_ROOM,
    LUNCH_BREAK_TABLE,
    DINING_PARTY_CAKE,
    CAMPUS_MT_FUJI_DREAM,
    SOCCER_TV_LOUNGE,
    APARTMENT_INSPECTION,
    LIBRARY_PHONE_SPLIT,
    MOVING_BOXES_ROOM,
    FAREWELL_IZAKAYA_PARTY,
    TRASH_SORTING_AREA,
    CARPENTRY_BOOKSHELF_ROOM,
    SPORTS_CLUB_ENTRANCE,
    STATION_LOST_FOUND,
    ENTRYWAY_QUAKE_PREP,
    PC_INTERNET_LOUNGE,
    PET_CARE_ROOM,
    STREET_BICYCLE_SIGN,
    TEA_CEREMONY_TATAMI,
    LATE_OFFICE_DESK,
    PARK_INTERVIEW_WALK,
    KANSAI_AIRPORT_DECK,
    TIDY_VS_MESSY_DESK,
    CLASSROOM_DOOR_DELAY,
    SCHOOL_SPORTS_DAY_VIEW,
    CARETAKER_PARCEL_DESK,
    HOUSE_SAVINGS_LOUNGE,
    MAGAZINE_TEACHER_TABLE,
    HAIR_SALON_MIRROR,
    SPORTS_STADIUM_BENCH,
    KITCHEN_GAS_PHONE,
    CAFE_ENGAGEMENT_CHAT,
    MANAGER_OFFICE_LEAVE,
    HOME_CALL_STUDY_HALL,
    AWARD_CEREMONY_STAGE
}

enum class StoryCharacterId(val labelJp: String) {
    MILLER("ミラー"),
    YAMADA("山田"),
    TOMOKO("友子"),
    SATO("佐藤"),
    CARINA("カリナ"),
    MARIA("マリア"),
    SANTOS("サントス"),
    GUPTA("グプタ"),
    WAN("ワン"),
    KIMURA("木村"),
    MATSUMOTO("松本"),
    RYOKO("良子"),
    TAWAPON("タワポン"),
    KOBAYASHI("小林"),
    SUZUKI("鈴木"),
    LEE("リー"),
    JOSE("ホセ"),
    DOCTOR("医者"),
    CLERK("店員"),
    STATION_STAFF("駅員"),
    TAXI_DRIVER("運転手"),
    BANK_STAFF("銀行員"),
    REAL_ESTATE("不動産屋"),
    LIBRARY_STAFF("図書館"),
    CARETAKER("管理人"),
    TEACHER("先生"),
    STYLIST("美容師"),
    BOSS("課長"),
    EMCEE("司会"),
    ANNOUNCER("司会者"),
    PROF_WIFE("奥様"),
    WOMAN("女の人"),
    MAN("男の人")
}

enum class CharacterPose {
    STANDING,
    BOWING,
    TALKING,
    HANDING_ITEM,
    PHONE_CALL,
    POINTING,
    EATING_DRINKING,
    TOASTING,
    HOLDING_THROAT,
    EXAMINING,
    APPLAUSE,
    SITTING
}

enum class SceneProp {
    COFFEE_AND_SPOON,
    GIFT_COFFEE_BOX,
    WINE_BOTTLE_2500,
    CLOCK_10_4_MON,
    TRAIN_SIGN_FUTSU,
    OSAKA_CASTLE_POSTER,
    EVENING_LAMP_6PM,
    CONCERT_POSTER,
    CHILI_SAUCE_SHELF,
    PARCEL_AIRMAIL_PLANE,
    GION_FESTIVAL_FLOAT,
    CASH_REGISTER_RECEIPT,
    TAXI_WHEEL_SIGNAL_FLOWERS,
    CINEMA_TICKETS_POSTER,
    ATM_MACHINE_CARD,
    STETHOSCOPE_TOKYO_CALENDAR,
    BENTO_HORSE_PHOTO,
    CAKE_PLATES_UTENSILS,
    MT_FUJI_AUGUST_BUBBLE,
    SOCCER_TV_SCREEN,
    FLOORPLAN_TATAMI_CLOSET,
    BUS_12_LIBRARY_MAP,
    MOVING_BOXES_TAPE,
    SOBETSUKAI_BANNER_GLASSES,
    SORTED_TRASH_BINS,
    HANDMADE_BOOKSHELF_TOOLS,
    SWIM_BAG_POOL_SIGN,
    LOST_BLACK_BAG_SHELF,
    QUAKE_NOTICE_EMERGENCY_BAG,
    LAPTOP_FAMILY_PHOTO,
    DOG_JOHN_FOOD_BOWL,
    CHURIN_KINSHI_SIGN,
    MATCHA_BOWL_SWEETS,
    OFFICE_DOCUMENTS_TEA,
    MIC_WALKING_SHOES,
    KANSAI_AIRPORT_ISLAND_PLANE,
    CLEAN_DESK_FOLDERS,
    STOPPED_TRAIN_BUBBLE,
    UNDOKAI_FLAGS,
    WRAPPED_PARCEL_KEYS,
    PIGGY_BANK_HOUSE_BUBBLE,
    MAGAZINE_PORTRAIT,
    SALON_SCISSORS_MIRROR_PHOTO,
    STADIUM_TRACK_HOLD_STOMACH,
    GAS_STOVE_REPAIR_VAN,
    ENGAGEMENT_RING_BUBBLE,
    AIRPORT_PARENTS_BUBBLE,
    TRIP_SUITCASE_CALL,
    TROPHY_PODIUM_CONFETTI
}

data class StoryActor(
    val id: StoryCharacterId,
    val pose: CharacterPose,
    val xFraction: Float,
    val facingRight: Boolean = true,
    val speechBubble: String? = null
)

data class ChapterStorySceneSpec(
    val chapterNumber: Int,
    val badgeJp: String,
    val titleMm: String,
    val captionMm: String,
    val backdrop: SceneBackdrop,
    val actors: List<StoryActor>,
    val prop: SceneProp,
    val accentColorHex: Long
)

object ChapterSceneCatalog {

    private val specs: Map<Int, ChapterStorySceneSpec> = listOf(
        // Minna I: Chapters 1–12
        ChapterStorySceneSpec(
            chapterNumber = 1,
            badgeJp = "第1課 会話 • はじめまして",
            titleMm = "အခန်း ၁ မိတ်ဆက်နှုတ်ဆက်ခန်း — ဆာတိုး၊ ယာမာဒနှင့် မီလာ",
            captionMm = "ယာမာဒက မိုက်ခ်မီလာကို ဆာတိုးနှင့် မိတ်ဆက်ပေးနေပြီး အားလုံး ယဉ်ကျေးစွာ ဦးညွှတ်နှုတ်ဆက်နေကြပုံ",
            backdrop = SceneBackdrop.COMPANY_LOBBY_SAKURA,
            actors = listOf(
                StoryActor(StoryCharacterId.SATO, CharacterPose.BOWING, 0.24f, true),
                StoryActor(StoryCharacterId.YAMADA, CharacterPose.TALKING, 0.48f, true, "こちらは ミラーさんです"),
                StoryActor(StoryCharacterId.MILLER, CharacterPose.BOWING, 0.74f, false, "はじめまして！")
            ),
            prop = SceneProp.GIFT_COFFEE_BOX,
            accentColorHex = 0xFF3F51B5
        ),
        ChapterStorySceneSpec(
            chapterNumber = 2,
            badgeJp = "第2課 会話 • ほんの気持ちです",
            titleMm = "အခန်း ၂ အိမ်နီးချင်း နှုတ်ဆက်လက်ဆောင်",
            captionMm = "အခန်း ၄၀၈ မှ မီလာက အိမ်နီးချင်း ယာမာဒစံထံ ကော်ဖီလက်ဆောင်ဘူးလေး ပေး၍ နှုတ်ဆက်နေပုံ",
            backdrop = SceneBackdrop.APARTMENT_DOORWAY,
            actors = listOf(
                StoryActor(StoryCharacterId.MILLER, CharacterPose.HANDING_ITEM, 0.34f, true, "ほんの気持ちです"),
                StoryActor(StoryCharacterId.YAMADA, CharacterPose.BOWING, 0.67f, false, "どうも ありがとう")
            ),
            prop = SceneProp.GIFT_COFFEE_BOX,
            accentColorHex = 0xFF795548
        ),
        ChapterStorySceneSpec(
            chapterNumber = 3,
            badgeJp = "第3課 会話 • これは どこの ワインですか",
            titleMm = "အခန်း ၃ ကုန်တိုက် ဝိုင်အရောင်းကောင်တာ",
            captionMm = "မာရီယာက ကုန်တိုက်မြေအောက် ၁ ထပ်တွင် ဂျပန်ဝိုင် (၂,၅၀၀ ယန်း) ကို မေးမြန်းဝယ်ယူနေပုံ",
            backdrop = SceneBackdrop.DEPARTMENT_STORE_WINE,
            actors = listOf(
                StoryActor(StoryCharacterId.MARIA, CharacterPose.POINTING, 0.30f, true, "いくらですか"),
                StoryActor(StoryCharacterId.CLERK, CharacterPose.HANDING_ITEM, 0.68f, false, "2,500円です")
            ),
            prop = SceneProp.WINE_BOTTLE_2500,
            accentColorHex = 0xFF8E24AA
        ),
        ChapterStorySceneSpec(
            chapterNumber = 4,
            badgeJp = "第4課 会話 • そちらは 何時からですか",
            titleMm = "အခန်း ၄ ပန်းချီပြတိုက် ဖွင့်ချိန် ဖုန်းဆက်မေးခြင်း",
            captionMm = "ကာရီနာက အဆုကာပန်းချီပြတိုက်သို့ ဖုန်းဆက်၍ ဖွင့်ချိန် (၁၀:၀၀–၄:၀၀) နှင့် ပိတ်ရက် (တနင်္လာ) မေးနေပုံ",
            backdrop = SceneBackdrop.MUSEUM_PHONE_SPLIT,
            actors = listOf(
                StoryActor(StoryCharacterId.CARINA, CharacterPose.PHONE_CALL, 0.25f, true, "何時からですか"),
                StoryActor(StoryCharacterId.CLERK, CharacterPose.PHONE_CALL, 0.74f, false, "10時〜4時です")
            ),
            prop = SceneProp.CLOCK_10_4_MON,
            accentColorHex = 0xFF00897B
        ),
        ChapterStorySceneSpec(
            chapterNumber = 5,
            badgeJp = "第5課 会話 • 甲子園へ 行きますか",
            titleMm = "အခန်း ၅ ဘူတာရုံနှင့် ကိုးရှိအင်းသွား ရထား",
            captionMm = "ဆန်းတို့စ်က ဘူတာရုံတွင် ၃၅၀ ယန်း လက်မှတ်မေးပြီး နောက်လာမည့် 普通 ရထားစီးရန် လမ်းညွှန်ခံနေရပုံ",
            backdrop = SceneBackdrop.TRAIN_PLATFORM_TICKET,
            actors = listOf(
                StoryActor(StoryCharacterId.SANTOS, CharacterPose.TALKING, 0.27f, true, "甲子園へ 行きますか"),
                StoryActor(StoryCharacterId.WOMAN, CharacterPose.STANDING, 0.50f, false),
                StoryActor(StoryCharacterId.MAN, CharacterPose.POINTING, 0.74f, false, "次の「普通」ですよ")
            ),
            prop = SceneProp.TRAIN_SIGN_FUTSU,
            accentColorHex = 0xFF1E88E5
        ),
        ChapterStorySceneSpec(
            chapterNumber = 6,
            badgeJp = "第6課 会話 • いっしょに 行きませんか",
            titleMm = "အခန်း ၆ အိုဆာကာရဲတိုက် ချယ်ရီပန်းကြည့်ပွဲ ချိန်းဆိုခြင်း",
            captionMm = "ဆာတိုးက မီလာ့ကို မနက်ဖြန် ၁၀ နာရီ အိုဆာကာရဲတိုက်ပန်းခြံ၌ ချယ်ရီပန်းအတူကြည့်ရန် ဖိတ်ခေါ်နေပုံ",
            backdrop = SceneBackdrop.OFFICE_HANAMI_POSTER,
            actors = listOf(
                StoryActor(StoryCharacterId.SATO, CharacterPose.TALKING, 0.33f, true, "お花見に 行きませんか"),
                StoryActor(StoryCharacterId.MILLER, CharacterPose.TALKING, 0.68f, false, "10時に 会いましょう")
            ),
            prop = SceneProp.OSAKA_CASTLE_POSTER,
            accentColorHex = 0xFFE91E63
        ),
        ChapterStorySceneSpec(
            chapterNumber = 7,
            badgeJp = "第7課 会話 • この スプーン、すてきですね",
            titleMm = "အခန်း ၇ ယာမာဒအိမ် ဧည့်ခံစားပွဲနှင့် ဇွန်းလက်ဆောင်",
            captionMm = "ယာမာဒ တိုမိုကိုက မီလာ့အား ကော်ဖီခွက်နှင့် ဇွန်းလှလှလေးဖြင့် ဧည့်ခံစဉ် မီလာက ဇွန်းကို ချီးကျူးနေပုံ",
            backdrop = SceneBackdrop.LIVING_ROOM_TEA_TABLE,
            actors = listOf(
                StoryActor(StoryCharacterId.MILLER, CharacterPose.EATING_DRINKING, 0.32f, true, "この スプーン、すてき！"),
                StoryActor(StoryCharacterId.TOMOKO, CharacterPose.HANDING_ITEM, 0.68f, false, "会社の人にもらいました")
            ),
            prop = SceneProp.COFFEE_AND_SPOON,
            accentColorHex = 0xFF6D4C41
        ),
        ChapterStorySceneSpec(
            chapterNumber = 8,
            badgeJp = "第8課 会話 • そろそろ 失礼します",
            titleMm = "အခန်း ၈ ညနေ ၆ နာရီ ဧည့်ခန်းနှုတ်ဆက်ချိန်",
            captionMm = "ယာမာဒမိသားစုနှင့် မာရီယာ၊ ဆန်းတို့စ်တို့ ကော်ဖီသောက်စကားပြောပြီးနောက် ညနေ ၆ နာရီတွင် ပြန်ခွင့်တောင်းနေပုံ",
            backdrop = SceneBackdrop.EVENING_LIVING_ROOM,
            actors = listOf(
                StoryActor(StoryCharacterId.YAMADA, CharacterPose.TALKING, 0.22f, true),
                StoryActor(StoryCharacterId.TOMOKO, CharacterPose.HANDING_ITEM, 0.42f, true),
                StoryActor(StoryCharacterId.MARIA, CharacterPose.SITTING, 0.60f, false),
                StoryActor(StoryCharacterId.SANTOS, CharacterPose.BOWING, 0.80f, false, "そろそろ 失礼します")
            ),
            prop = SceneProp.EVENING_LAMP_6PM,
            accentColorHex = 0xFFEF6C00
        ),
        ChapterStorySceneSpec(
            chapterNumber = 9,
            badgeJp = "第9課 会話 • 残念ですが…",
            titleMm = "အခန်း ၉ ဂီတဖျော်ဖြေပွဲ ဖိတ်ခေါ်မှုနှင့် ငြင်းပယ်ခြင်း",
            captionMm = "ခိမုရက ဂီတပွဲအတူသွားရန် ဖိတ်သော်လည်း မီလာက သူငယ်ချင်းနှင့် ချိန်းထား၍ ယဉ်ကျေးစွာ တောင်းပန်နေပုံ",
            backdrop = SceneBackdrop.HALLWAY_CONCERT_POSTER,
            actors = listOf(
                StoryActor(StoryCharacterId.KIMURA, CharacterPose.POINTING, 0.32f, true, "コンサート いかがですか"),
                StoryActor(StoryCharacterId.MILLER, CharacterPose.TALKING, 0.68f, false, "約束が ありますから…")
            ),
            prop = SceneProp.CONCERT_POSTER,
            accentColorHex = 0xFF5E35B1
        ),
        ChapterStorySceneSpec(
            chapterNumber = 10,
            badgeJp = "第10課 会話 • チリソースは どこに ありますか",
            titleMm = "အခန်း ၁၀ စူပါမားကတ် စင်ပေါ်မှ ငရုတ်ဆီ",
            captionMm = "မီလာက ယူညူးယစတိုး စင်ညာဘက်အပေါ်ဆုံးအထပ်ရှိ ငရုတ်ဆီ (チリソース) ကို ဝန်ထမ်းမေး၍ ရှာတွေ့ပုံ",
            backdrop = SceneBackdrop.SUPERMARKET_AISLE,
            actors = listOf(
                StoryActor(StoryCharacterId.MILLER, CharacterPose.POINTING, 0.30f, true, "ありました！"),
                StoryActor(StoryCharacterId.CLERK, CharacterPose.POINTING, 0.66f, false, "棚の 一番上です")
            ),
            prop = SceneProp.CHILI_SAUCE_SHELF,
            accentColorHex = 0xFFD84315
        ),
        ChapterStorySceneSpec(
            chapterNumber = 11,
            badgeJp = "第11課 会話 • これ、お願いします",
            titleMm = "အခန်း ၁၁ စာတိုက်တွင် သြစတြေးလျသို့ ပါဆယ်ပို့ခြင်း",
            captionMm = "ဝမ်က စာတိုက်ဝန်ထမ်းထံ သြစတြေးလျသို့ လေကြောင်းချောစာ (၃,၀၀၀ ယန်း၊ ၇ ရက်) ဖြင့် ပါဆယ်ပို့နေပုံ",
            backdrop = SceneBackdrop.POST_OFFICE_COUNTER,
            actors = listOf(
                StoryActor(StoryCharacterId.WAN, CharacterPose.HANDING_ITEM, 0.32f, true, "航空便で お願いします"),
                StoryActor(StoryCharacterId.CLERK, CharacterPose.TALKING, 0.68f, false, "7日ぐらいです")
            ),
            prop = SceneProp.PARCEL_AIRMAIL_PLANE,
            accentColorHex = 0xFFC62828
        ),
        ChapterStorySceneSpec(
            chapterNumber = 12,
            badgeJp = "第12課 会話 • 祇園祭は どうでしたか",
            titleMm = "အခန်း ၁၂ ကျိုတို ဂီအွန်းပွဲတော်မှ ပြန်အရောက်",
            captionMm = "ကင်မရာဖြင့် ပုံ ၁၀၀ ရိုက်ပြီး ဂီအွန်းပွဲတော်မှ ပြန်လာသော မီလာကို အဆောင်မှူးက ကြိုဆိုမေးမြန်းနေပုံ",
            backdrop = SceneBackdrop.APARTMENT_LOBBY_FESTIVAL,
            actors = listOf(
                StoryActor(StoryCharacterId.MILLER, CharacterPose.TALKING, 0.32f, true, "100枚 撮りました"),
                StoryActor(StoryCharacterId.CARETAKER, CharacterPose.TALKING, 0.68f, false, "祇園祭は どうでしたか")
            ),
            prop = SceneProp.GION_FESTIVAL_FLOAT,
            accentColorHex = 0xFFB71C1C
        ),

        // Minna I: Chapters 13–25 (Confirmed Strict Overrides!)
        ChapterStorySceneSpec(
            chapterNumber = 13,
            badgeJp = "第13課 会話 • 別々に お願いします",
            titleMm = "အခန်း ၁၃ စားသောက်ဆိုင် ငွေရှင်းကောင်တာ",
            captionMm = "မီလာနှင့် ယာမာဒတို့ နေ့လယ်စာစားပြီးနောက် စားသောက်ဆိုင် ငွေရှင်းကောင်တာတွင် သီးခြားစီ ငွေရှင်းနေပုံ (定食 850円・牛どん 400円)",
            backdrop = SceneBackdrop.RESTAURANT_CASH_REGISTER,
            actors = listOf(
                StoryActor(StoryCharacterId.MILLER, CharacterPose.HANDING_ITEM, 0.25f, true, "別々に お願いします"),
                StoryActor(StoryCharacterId.YAMADA, CharacterPose.TALKING, 0.48f, true),
                StoryActor(StoryCharacterId.CLERK, CharacterPose.TALKING, 0.74f, false, "850円と 400円です")
            ),
            prop = SceneProp.CASH_REGISTER_RECEIPT,
            accentColorHex = 0xFFE65100
        ),
        ChapterStorySceneSpec(
            chapterNumber = 14,
            badgeJp = "第14課 会話 • みどり町まで お願いします",
            titleMm = "အခန်း ၁၄ တက္ကစီအတွင်း လမ်းညွှန်ပြောဆိုခြင်း",
            captionMm = "ကာရီနာက တက္ကစီနောက်ခန်းမှ စီးနင်းလိုက်ပါရင်း မီးပွိုင့်တွင် ညာကွေ့၍ ပန်းဆိုင်ရှေ့ရပ်ပေးရန် ယာဉ်မောင်းကို လမ်းညွှန်နေပုံ",
            backdrop = SceneBackdrop.TAXI_INTERIOR_STREET,
            actors = listOf(
                StoryActor(StoryCharacterId.TAXI_DRIVER, CharacterPose.SITTING, 0.30f, true, "1,800円です"),
                StoryActor(StoryCharacterId.CARINA, CharacterPose.POINTING, 0.68f, false, "あの花屋の前で 止めて！")
            ),
            prop = SceneProp.TAXI_WHEEL_SIGNAL_FLOWERS,
            accentColorHex = 0xFF2E7D32
        ),
        ChapterStorySceneSpec(
            chapterNumber = 15,
            badgeJp = "第15課 会話 • ご家族は？",
            titleMm = "အခန်း ၁၅ ရုပ်ရှင်ရုံအပြင်ဘက် မိသားစုအကြောင်း စကားဝိုင်း",
            captionMm = "ခိမုရနှင့် မီလာတို့ ရုပ်ရှင်ရုံတွင် ရုပ်ရှင်ကြည့်ပြီးနောက် လက်မှတ်ကိုင်လျက် မိသားစုအကြောင်း ပြောဆိုနေပုံ",
            backdrop = SceneBackdrop.MOVIE_THEATER_LOBBY,
            actors = listOf(
                StoryActor(StoryCharacterId.KIMURA, CharacterPose.TALKING, 0.33f, true, "いい映画でしたね。ご家族は？"),
                StoryActor(StoryCharacterId.MILLER, CharacterPose.TALKING, 0.68f, false, "両親は ニューヨークです")
            ),
            prop = SceneProp.CINEMA_TICKETS_POSTER,
            accentColorHex = 0xFF6A1B9A
        ),
        ChapterStorySceneSpec(
            chapterNumber = 16,
            badgeJp = "第16課 会話 • 使い方を 教えてください",
            titleMm = "အခန်း ၁၆ ဘဏ် ATM စက်ရှေ့ ငွေထုတ်နည်း မေးမြန်းခန်း",
            captionMm = "မာရီယာက ဘဏ် ATM စက်ဘေးတွင် ရပ်၍ ငွေထုတ်နည်း (ကတ်ထည့်ခြင်း၊ PIN နှိပ်ခြင်း) ကို ဘဏ်ဝန်ထမ်းထံ မေးမြန်းနေပုံ",
            backdrop = SceneBackdrop.BANK_ATM_CORNER,
            actors = listOf(
                StoryActor(StoryCharacterId.MARIA, CharacterPose.HANDING_ITEM, 0.28f, true, "使い方を 教えてください"),
                StoryActor(StoryCharacterId.BANK_STAFF, CharacterPose.POINTING, 0.66f, false, "カードを入れて 暗証番号を")
            ),
            prop = SceneProp.ATM_MACHINE_CARD,
            accentColorHex = 0xFF00695C
        ),
        ChapterStorySceneSpec(
            chapterNumber = 17,
            badgeJp = "第17課 会話 • どう しましたか",
            titleMm = "အခန်း ၁၇ ဆေးခန်းစစ်ဆေးခန်း — ရုံးဝန်ထမ်း မဆွတ်မိုတို",
            captionMm = "တိုကျိုအလုပ်ခရီး (出張) သွားရမည့် လူလတ်ပိုင်းရုံးဝန်ထမ်း မဆွတ်မိုတို လည်ချောင်းနာဖျားနေ၍ ဆရာဝန်နှင့် စစ်ဆေးကုသနေပုံ",
            backdrop = SceneBackdrop.CLINIC_EXAM_ROOM,
            actors = listOf(
                StoryActor(StoryCharacterId.MATSUMOTO, CharacterPose.HOLDING_THROAT, 0.34f, true, "東京へ 出張なんです…"),
                StoryActor(StoryCharacterId.DOCTOR, CharacterPose.EXAMINING, 0.68f, false, "ゆっくり 休んでください")
            ),
            prop = SceneProp.STETHOSCOPE_TOKYO_CALENDAR,
            accentColorHex = 0xFF0277BD
        ),
        ChapterStorySceneSpec(
            chapterNumber = 18,
            badgeJp = "第18課 会話 • 趣味は 何ですか",
            titleMm = "အခန်း ၁၈ နေ့လယ်နားချိန် ဝါသနာအကြောင်း ၃ ဦး စကားဝိုင်း",
            captionMm = "ဆန်းတို့စ်၊ ယာမာဒနှင့် မီလာတို့ ၃ ဦး နေ့လယ်နားချိန်၌ ထမင်းဘူးများဖြင့် မြင်းပုံဓာတ်ပုံရိုက်ခြင်း ဝါသနာအကြောင်း ပျော်ရွှင်စွာ ပြောဆိုနေပုံ",
            backdrop = SceneBackdrop.LUNCH_BREAK_TABLE,
            actors = listOf(
                StoryActor(StoryCharacterId.YAMADA, CharacterPose.TALKING, 0.22f, true, "趣味は 何ですか"),
                StoryActor(StoryCharacterId.SANTOS, CharacterPose.HANDING_ITEM, 0.50f, true, "特に馬が好きです"),
                StoryActor(StoryCharacterId.MILLER, CharacterPose.EATING_DRINKING, 0.78f, false, "馬に乗りましたか")
            ),
            prop = SceneProp.BENTO_HORSE_PHOTO,
            accentColorHex = 0xFF2E7D32
        ),
        ChapterStorySceneSpec(
            chapterNumber = 19,
            badgeJp = "第19課 会話 • ダイエットは 明日から します",
            titleMm = "အခန်း ၁၉ မဆွတ်မိုတိုမိသားစုနှင့် မီလာတို့ ကိတ်မုန့်စားသောက်ပွဲ",
            captionMm = "ဪ ဒီကိတ်မုန့်လေး အရသာရှိမယ့်ပုံပဲ။ ဝိတ်ချတာတော့ မနက်ဖြန်မှပဲ စတော့မယ်! — မဆွတ်မိုတိုမိသားစုနှင့် မီလာတို့ ထမင်းစားပွဲမြင်ကွင်း",
            backdrop = SceneBackdrop.DINING_PARTY_CAKE,
            actors = listOf(
                StoryActor(StoryCharacterId.MATSUMOTO, CharacterPose.SITTING, 0.22f, true),
                StoryActor(StoryCharacterId.RYOKO, CharacterPose.TALKING, 0.46f, true, "父はケーキが好きで…"),
                StoryActor(StoryCharacterId.MILLER, CharacterPose.EATING_DRINKING, 0.76f, false, "ダイエットは 明日から！")
            ),
            prop = SceneProp.CAKE_PLATES_UTENSILS,
            accentColorHex = 0xFFD81B60
        ),
        ChapterStorySceneSpec(
            chapterNumber = 20,
            badgeJp = "第20課 会話 • 夏休みは どう するの？",
            titleMm = "အခန်း ၂၀ တက္ကသိုလ်သူငယ်ချင်းများ ဖူဂျီတောင်တက်ရန် တိုင်ပင်ခြင်း",
            captionMm = "တက္ကသိုလ်ကျောင်းသားသူငယ်ချင်း တာဝါဖွန်နှင့် ကိုဘာယာရှီတို့ နွေရာသီပိတ်ရက် သြဂုတ်လတွင် ဖူဂျီတောင်တက်ရန် တိုင်ပင်နေကြပုံ",
            backdrop = SceneBackdrop.CAMPUS_MT_FUJI_DREAM,
            actors = listOf(
                StoryActor(StoryCharacterId.KOBAYASHI, CharacterPose.TALKING, 0.32f, true, "富士山に 登らない？"),
                StoryActor(StoryCharacterId.TAWAPON, CharacterPose.APPLAUSE, 0.68f, false, "いいね！みんなで 行こう")
            ),
            prop = SceneProp.MT_FUJI_AUGUST_BUBBLE,
            accentColorHex = 0xFF1565C0
        ),
        ChapterStorySceneSpec(
            chapterNumber = 21,
            badgeJp = "第21課 会話 • 私[わたし]も そう 思[おも]います",
            titleMm = "အခန်း ၂၁ ကမ္ဘာ့ဖလား ဘောလုံးပွဲကြည့်ရင်း ထင်မြင်ချက်ဖလှယ်ခြင်း",
            captionMm = "ဆန်းတို့စ်နှင့် မီလာတို့ တီဗီမှ ကမ္ဘာ့ဖလားဘောလုံးပွဲကြည့်ရင်း ဘရာဇီးနိုင်မည်ဟု ထင်မြင်ချက်ဖလှယ်နေပုံ",
            backdrop = SceneBackdrop.SOCCER_TV_LOUNGE,
            actors = listOf(
                StoryActor(StoryCharacterId.SANTOS, CharacterPose.POINTING, 0.30f, true, "ブラジルが 勝つと思います"),
                StoryActor(StoryCharacterId.MILLER, CharacterPose.TALKING, 0.68f, false, "私も そう思います")
            ),
            prop = SceneProp.SOCCER_TV_SCREEN,
            accentColorHex = 0xFF2E7D32
        ),
        ChapterStorySceneSpec(
            chapterNumber = 22,
            badgeJp = "第22課 会話 • どんな アパートが いいですか",
            titleMm = "အခန်း ၂၂ ဝမ်နှင့် အိမ်ခြံမြေဝန်ထမ်း တိုက်ခန်းကြည့်ရှုခြင်း",
            captionMm = "ဝမ်က အိမ်ခြံမြေဝန်ထမ်းနှင့်အတူ တစ်လ ၅၀,၀၀၀ ယန်းတန် တိုက်ခန်း (和室 နှင့် 押し入れ ဗီရို) ကို ဝင်ရောက်ကြည့်ရှုနေပုံ",
            backdrop = SceneBackdrop.APARTMENT_INSPECTION,
            actors = listOf(
                StoryActor(StoryCharacterId.REAL_ESTATE, CharacterPose.POINTING, 0.30f, true, "押し入れも 広いですよ"),
                StoryActor(StoryCharacterId.WAN, CharacterPose.TALKING, 0.68f, false, "見ても いいですか")
            ),
            prop = SceneProp.FLOORPLAN_TATAMI_CLOSET,
            accentColorHex = 0xFF00796B
        ),
        ChapterStorySceneSpec(
            chapterNumber = 23,
            badgeJp = "第23課 会話 • どうやって 行きますか",
            titleMm = "အခန်း ၂၃ ကာရီနာနှင့် စာကြည့်တိုက်ဝန်ထမ်း ဖုန်းဖြင့် လမ်းညွှန်မေးခြင်း",
            captionMm = "ကာရီနာက မိဒိုရိစာကြည့်တိုက် (みどり図書館) သို့ ဘတ်စ်နံပါတ် ၁၂ စီး၍ သွားရမည့်လမ်းကြောင်းကို စာကြည့်တိုက်ဝန်ထမ်းထံ ဖုန်းဆက်မေးနေပုံ",
            backdrop = SceneBackdrop.LIBRARY_PHONE_SPLIT,
            actors = listOf(
                StoryActor(StoryCharacterId.CARINA, CharacterPose.PHONE_CALL, 0.25f, true, "どうやって 行きますか"),
                StoryActor(StoryCharacterId.LIBRARY_STAFF, CharacterPose.PHONE_CALL, 0.74f, false, "12番の バスで…")
            ),
            prop = SceneProp.BUS_12_LIBRARY_MAP,
            accentColorHex = 0xFF0288D1
        ),
        ChapterStorySceneSpec(
            chapterNumber = 24,
            badgeJp = "第24課 会話 • 手伝って くれますか",
            titleMm = "အခန်း ၂၄ ဝမ် အိမ်ပြောင်းရန် ပစ္စည်းထုပ်ပိုးခြင်းနှင့် မီလာတို့ ကူညီခြင်း",
            captionMm = "ဝမ် အိမ်ပြောင်းရန် စက္ကူပုံးများ ထုပ်ပိုးနေစဉ် မီလာနှင့် ကာရီနာတို့က လာရောက်ကူညီပေးမည်ဟု ပြောဆိုနေပုံ",
            backdrop = SceneBackdrop.MOVING_BOXES_ROOM,
            actors = listOf(
                StoryActor(StoryCharacterId.WAN, CharacterPose.TALKING, 0.30f, true, "一人では できません…"),
                StoryActor(StoryCharacterId.MILLER, CharacterPose.HANDING_ITEM, 0.68f, false, "手伝いに 行きましょうか")
            ),
            prop = SceneProp.MOVING_BOXES_TAPE,
            accentColorHex = 0xFFEF6C00
        ),
        ChapterStorySceneSpec(
            chapterNumber = 25,
            badgeJp = "第25課 会話 • いろいろ お世話に なりました",
            titleMm = "အခန်း ၂၅ ဂူပုတ (グプタさん) ၏ တိုကျိုပြောင်းရွှေ့ နှုတ်ဆက်ပါတီပွဲ",
            captionMm = "တိုကျိုသို့ အလုပ်ပြောင်းရွှေ့ရမည့် ဂူပုတစံအတွက် ယာမာဒ၊ မီလာနှင့် လုပ်ဖော်ကိုင်ဖက်များက နှုတ်ဆက်ပွဲ (送別会) ကျင်းပ၍ 乾杯! ပြုလုပ်နေပုံ",
            backdrop = SceneBackdrop.FAREWELL_IZAKAYA_PARTY,
            actors = listOf(
                StoryActor(StoryCharacterId.YAMADA, CharacterPose.TOASTING, 0.22f, true),
                StoryActor(StoryCharacterId.GUPTA, CharacterPose.TOASTING, 0.50f, true, "お世話になりました！"),
                StoryActor(StoryCharacterId.MILLER, CharacterPose.TOASTING, 0.78f, false, "乾杯！お元気で！")
            ),
            prop = SceneProp.SOBETSUKAI_BANNER_GLASSES,
            accentColorHex = 0xFFC2185B
        ),

        // Minna II: Chapters 26–50
        ChapterStorySceneSpec(
            chapterNumber = 26,
            badgeJp = "第26課 会話 • ごみの 出し方",
            titleMm = "အခန်း ၂၆ တိုက်ခန်းအမှိုက်ခွဲပစ်နည်း မေးမြန်းခြင်း",
            captionMm = "မီလာက အမှိုက်ထုတ်ပစ်မည့်နေရာနှင့် မီးရှို့အမှိုက် / ပုလင်းသံဘူး ခွဲပစ်ရမည့်နေ့များကို အဆောင်မှူးထံ မေးမြန်းနေပုံ",
            backdrop = SceneBackdrop.TRASH_SORTING_AREA,
            actors = listOf(
                StoryActor(StoryCharacterId.MILLER, CharacterPose.HANDING_ITEM, 0.30f, true, "どこに 出したらいい？"),
                StoryActor(StoryCharacterId.CARETAKER, CharacterPose.POINTING, 0.68f, false, "燃えるごみは 月・木です")
            ),
            prop = SceneProp.SORTED_TRASH_BINS,
            accentColorHex = 0xFF388E3C
        ),
        ChapterStorySceneSpec(
            chapterNumber = 27,
            badgeJp = "第27課 会話 • 自分で 作ったんですよ",
            titleMm = "အခန်း ၂၇ ယာမာဒကိုယ်တိုင်လုပ်ထားသော စာအုပ်စင်",
            captionMm = "ယာမာဒက မိမိ၏ လက်သမားဝါသနာ (日曜大工) ဖြင့် ကိုယ်တိုင်ဆောက်လုပ်ထားသော စာအုပ်စင်ကို မီလာက အံ့ဩချီးကျူးနေပုံ",
            backdrop = SceneBackdrop.CARPENTRY_BOOKSHELF_ROOM,
            actors = listOf(
                StoryActor(StoryCharacterId.MILLER, CharacterPose.POINTING, 0.32f, true, "えっ、作れるんですか"),
                StoryActor(StoryCharacterId.YAMADA, CharacterPose.TALKING, 0.68f, false, "自分で 作ったんです")
            ),
            prop = SceneProp.HANDMADE_BOOKSHELF_TOOLS,
            accentColorHex = 0xFF795548
        ),
        ChapterStorySceneSpec(
            chapterNumber = 28,
            badgeJp = "第28課 会話 • スポーツクラブへ 泳ぎに 行くんです",
            titleMm = "အခန်း ၂၈ အားကစားကလပ် ရေကူးအလေ့အကျင့် စကားဝိုင်း",
            captionMm = "မီလာက ဈေးသက်သာပြီး အိမ်နှင့်နီးသည့် အားကစားကလပ်သို့ တစ်ပတ် ၂ ကြိမ် ရေကူးသွားလေ့ရှိကြောင်း အိုဂါဝါအား ပြောပြနေပုံ",
            backdrop = SceneBackdrop.SPORTS_CLUB_ENTRANCE,
            actors = listOf(
                StoryActor(StoryCharacterId.MAN, CharacterPose.TALKING, 0.32f, true, "毎日 泳いでいるんですか"),
                StoryActor(StoryCharacterId.MILLER, CharacterPose.HANDING_ITEM, 0.68f, false, "週に 2回ぐらいです")
            ),
            prop = SceneProp.SWIM_BAG_POOL_SIGN,
            accentColorHex = 0xFF0097A7
        ),
        ChapterStorySceneSpec(
            chapterNumber = 29,
            badgeJp = "第29課 会話 • 忘れ物を して しまったんですが…",
            titleMm = "အခန်း ၂၉ ဘူတာရုံ ပစ္စည်းပျောက်ဌာန — အိတ်အမည်းရှာပုံ",
            captionMm = "ရထားအပေါ်စင်ပေါ် မေ့ကျန်ခဲ့သော စာအုပ်နှင့်စာရွက်စာတမ်းပါ အိတ်အမည်းအကြောင်း မီလာက ဘူတာဝန်ထမ်းထံ တိုင်ကြားနေပုံ",
            backdrop = SceneBackdrop.STATION_LOST_FOUND,
            actors = listOf(
                StoryActor(StoryCharacterId.MILLER, CharacterPose.TALKING, 0.32f, true, "黒い かばんです…"),
                StoryActor(StoryCharacterId.STATION_STAFF, CharacterPose.TALKING, 0.68f, false, "今 調べますから")
            ),
            prop = SceneProp.LOST_BLACK_BAG_SHELF,
            accentColorHex = 0xFF455A64
        ),
        ChapterStorySceneSpec(
            chapterNumber = 30,
            badgeJp = "第30課 会話 • 非常袋は もう 準備して ありますか",
            titleMm = "အခန်း ၃၀ ငလျင်အရေးပေါ်အိတ်နှင့် သတိပေးစာ ကြိုတင်ပြင်ဆင်မှု",
            captionMm = "အိမ်ဝင်ပေါက်တွင် ရေနှင့်ဓာတ်မီးထည့်ထားသော အရေးပေါ်အိတ် (非常袋) ကြိုတင်ထားရှိကြောင်း မီလာက အဆောင်မှူးအား ပြသနေပုံ",
            backdrop = SceneBackdrop.ENTRYWAY_QUAKE_PREP,
            actors = listOf(
                StoryActor(StoryCharacterId.CARETAKER, CharacterPose.POINTING, 0.32f, true, "非常袋は 準備してありますか"),
                StoryActor(StoryCharacterId.MILLER, CharacterPose.HANDING_ITEM, 0.68f, false, "玄関に 置いてあります")
            ),
            prop = SceneProp.QUAKE_NOTICE_EMERGENCY_BAG,
            accentColorHex = 0xFFD32F2F
        ),
        ChapterStorySceneSpec(
            chapterNumber = 31,
            badgeJp = "第31課 会話 • インターネットを 始めようと 思っています",
            titleMm = "အခန်း ၃၁ ပိတ်ရက်ရှည် အင်တာနက်စသုံးရန် အစီအစဉ်",
            captionMm = "မီလာက မိသားစုထံ ဓာတ်ပုံပို့ရန်နှင့် သတင်းကြည့်ရန် အိမ်၌ အင်တာနက်စသုံးမည်ဟု ယာမာဒအား ပြောပြနေပုံ",
            backdrop = SceneBackdrop.PC_INTERNET_LOUNGE,
            actors = listOf(
                StoryActor(StoryCharacterId.YAMADA, CharacterPose.TALKING, 0.30f, true, "連休は どうしますか"),
                StoryActor(StoryCharacterId.MILLER, CharacterPose.SITTING, 0.68f, false, "家族に写真を送るつもりです")
            ),
            prop = SceneProp.LAPTOP_FAMILY_PHOTO,
            accentColorHex = 0xFF1976D2
        ),
        ChapterStorySceneSpec(
            chapterNumber = 32,
            badgeJp = "第32課 会話 • 動物病院へ 連れて 行った ほうが…",
            titleMm = "အခန်း ၃၂ ခွေးလေး ဂျွန် အစာမစား၍ တိရစ္ဆာန်ဆေးခန်းအကြံပေးခြင်း",
            captionMm = "ခွေးလေးဂျွန် မနက်ကတည်းက အစာမစားဘဲ ငြိမ်နေ၍ ဟိုဆေးနှင့် မာရီယာတို့ တိရစ္ဆာန်ဆေးခန်းခေါ်သွားရန် တိုင်ပင်နေပုံ",
            backdrop = SceneBackdrop.PET_CARE_ROOM,
            actors = listOf(
                StoryActor(StoryCharacterId.JOSE, CharacterPose.POINTING, 0.32f, true, "何も 食べないんです"),
                StoryActor(StoryCharacterId.MARIA, CharacterPose.TALKING, 0.68f, false, "動物病院へ 行ったほうが…")
            ),
            prop = SceneProp.DOG_JOHN_FOOD_BOWL,
            accentColorHex = 0xFFF57C00
        ),
        ChapterStorySceneSpec(
            chapterNumber = 33,
            badgeJp = "第33課 会話 • これは 何と 読むんですか",
            titleMm = "အခန်း ၃၃ လမ်းဘေး 駐輪禁止 (စက်ဘီးမရပ်ရ) ဆိုင်းဘုတ်",
            captionMm = "မီလာက လမ်းဘေးရှိ 「駐輪禁止」 ဆိုင်းဘုတ်၏ ဖတ်နည်းနှင့် အဓိပ္ပာယ်ကို ဝန်ထမ်းထံ မေးမြန်းသင်ယူနေပုံ",
            backdrop = SceneBackdrop.STREET_BICYCLE_SIGN,
            actors = listOf(
                StoryActor(StoryCharacterId.MILLER, CharacterPose.POINTING, 0.32f, true, "何と 読むんですか"),
                StoryActor(StoryCharacterId.CLERK, CharacterPose.TALKING, 0.68f, false, "自転車を 止めるなです")
            ),
            prop = SceneProp.CHURIN_KINSHI_SIGN,
            accentColorHex = 0xFFE53935
        ),
        ChapterStorySceneSpec(
            chapterNumber = 34,
            badgeJp = "第34課 会話 • する とおりに して ください",
            titleMm = "အခန်း ၃၄ ဂျပန်ရိုးရာ မတ်ချာလက်ဖက်ရည်ဖျော်ပွဲ (茶道)",
            captionMm = "ဆရာမပြုလုပ်ပြသည့်အတိုင်း လီက မုန့်အရင်စားပြီး လက်ဖက်ရည်ပန်းကန်လုံးကို ၂ ခါလှည့်၍ သောက်ပုံ လိုက်လံသင်ယူနေပုံ",
            backdrop = SceneBackdrop.TEA_CEREMONY_TATAMI,
            actors = listOf(
                StoryActor(StoryCharacterId.TEACHER, CharacterPose.HANDING_ITEM, 0.32f, true, "するとおりに してください"),
                StoryActor(StoryCharacterId.LEE, CharacterPose.EATING_DRINKING, 0.68f, false, "難しいですが おもしろい！")
            ),
            prop = SceneProp.MATCHA_BOWL_SWEETS,
            accentColorHex = 0xFF558B2F
        ),
        ChapterStorySceneSpec(
            chapterNumber = 35,
            badgeJp = "第35課 会話 • 早く うちへ 帰れば いいのに",
            titleMm = "အခန်း ၃၅ ခေါင်းကိုက်နေသော်လည်း အလုပ်ဆက်လုပ်နေသော ဆာတိုး",
            captionMm = "ဆာတိုး ခေါင်းကိုက်ပြီး အားမရှိဖြစ်နေသဖြင့် မီလာက စောစောအိမ်ပြန်နားရန် ဂရုတစိုက် အကြံပေးနေပုံ",
            backdrop = SceneBackdrop.LATE_OFFICE_DESK,
            actors = listOf(
                StoryActor(StoryCharacterId.MILLER, CharacterPose.TALKING, 0.32f, true, "早く 帰ればいいのに"),
                StoryActor(StoryCharacterId.SATO, CharacterPose.HOLDING_THROAT, 0.68f, false, "この仕事を しなければ…")
            ),
            prop = SceneProp.OFFICE_DOCUMENTS_TEA,
            accentColorHex = 0xFF3949AB
        ),
        ChapterStorySceneSpec(
            chapterNumber = 36,
            badgeJp = "第36課 会話 • 頭と 体を 使うように して います",
            titleMm = "အခန်း ၃၆ ကျန်းမာတက်ကြွသော အဘိုး ဆုဇုကီး၏ နေ့စဉ်အလေ့အကျင့်",
            captionMm = "မနက်ပိုင်း ပန်းခြံလမ်းလျှောက်ပြီး နေ့လယ်ပိုင်း ကွန်ပျူတာဖြင့် ဒိုင်ယာရီရေးလေ့ရှိသော အဘိုးဆုဇုကီးအား အင်တာဗျူးမေးမြန်းနေပုံ",
            backdrop = SceneBackdrop.PARK_INTERVIEW_WALK,
            actors = listOf(
                StoryActor(StoryCharacterId.ANNOUNCER, CharacterPose.HANDING_ITEM, 0.32f, true, "お元気ですね！"),
                StoryActor(StoryCharacterId.SUZUKI, CharacterPose.TALKING, 0.68f, false, "頭と体を 使うように…")
            ),
            prop = SceneProp.MIC_WALKING_SHOES,
            accentColorHex = 0xFF2E7D32
        ),
        ChapterStorySceneSpec(
            chapterNumber = 37,
            badgeJp = "第37課 会話 • 関西空港は 海の 上に 造られました",
            titleMm = "အခန်း ၃၇ ပင်လယ်ပေါ်တွင် တည်ဆောက်ထားသော ခန်ဆိုင်းလေဆိပ်",
            captionMm = "မီလာနှင့် မဆွတ်မိုတိုတို့ ပင်လယ်ပေါ်ရှိ မြေဖို့ကျွန်း ခန်ဆိုင်းအပြည်ပြည်ဆိုင်ရာလေဆိပ်နှင့် လေယာဉ်များအကြောင်း စကားပြောနေပုံ",
            backdrop = SceneBackdrop.KANSAI_AIRPORT_DECK,
            actors = listOf(
                StoryActor(StoryCharacterId.MILLER, CharacterPose.POINTING, 0.32f, true, "海の上に 造られたんですね"),
                StoryActor(StoryCharacterId.MATSUMOTO, CharacterPose.TALKING, 0.68f, false, "世界中から 飛行機が…")
            ),
            prop = SceneProp.KANSAI_AIRPORT_ISLAND_PLANE,
            accentColorHex = 0xFF0277BD
        ),
        ChapterStorySceneSpec(
            chapterNumber = 38,
            badgeJp = "第38課 会話 • 片づけるのが 好きなんです",
            titleMm = "အခန်း ၃၈ သပ်ရပ်သန့်ရှင်းသော ယာမာဒ၏ ရုံးစားပွဲ",
            captionMm = "သုံးပြီးသားပစ္စည်းကို ချက်ချင်းနေရာပြန်ထားလေ့ရှိသော ယာမာဒ၏ သပ်ရပ်သောစားပွဲကို မီလာက ချီးကျူးမေးမြန်းနေပုံ",
            backdrop = SceneBackdrop.TIDY_VS_MESSY_DESK,
            actors = listOf(
                StoryActor(StoryCharacterId.MILLER, CharacterPose.POINTING, 0.32f, true, "いつも きれいですね"),
                StoryActor(StoryCharacterId.YAMADA, CharacterPose.TALKING, 0.68f, false, "片づけるのが 好きなんです")
            ),
            prop = SceneProp.CLEAN_DESK_FOLDERS,
            accentColorHex = 0xFF00897B
        ),
        ChapterStorySceneSpec(
            chapterNumber = 39,
            badgeJp = "第39課 会話 • 遅れて すみません",
            titleMm = "အခန်း ၃၉ ရထားရပ်သွား၍ အတန်းနောက်ကျ တောင်းပန်ခန်း",
            captionMm = "လမ်းခုလတ် ယာဉ်တိုက်မှုကြောင့် ရထားရပ်သွားသဖြင့် နောက်ကျရောက်လာသော ဝမ်က ဆရာ့ကို တောင်းပန်နေပုံ",
            backdrop = SceneBackdrop.CLASSROOM_DOOR_DELAY,
            actors = listOf(
                StoryActor(StoryCharacterId.WAN, CharacterPose.BOWING, 0.32f, true, "遅れて すみません！"),
                StoryActor(StoryCharacterId.TEACHER, CharacterPose.TALKING, 0.68f, false, "大変でしたね")
            ),
            prop = SceneProp.STOPPED_TRAIN_BUBBLE,
            accentColorHex = 0xFF5D4037
        ),
        ChapterStorySceneSpec(
            chapterNumber = 40,
            badgeJp = "第40課 会話 • 友達が できたか どうか、心配なんです",
            titleMm = "အခန်း ၄၀ ကလေး၏ ကျောင်းအားကစားပွဲနေ့ စိုးရိမ်စကားဝိုင်း",
            captionMm = "ကလေး၏ ကျောင်းအားကစားပွဲ (運動会) နေ့တွင် သူငယ်ချင်းရမရ စိတ်ပူနေသော တိုမိုကိုအား မီလာက အားပေးစကားပြောနေပုံ",
            backdrop = SceneBackdrop.SCHOOL_SPORTS_DAY_VIEW,
            actors = listOf(
                StoryActor(StoryCharacterId.TOMOKO, CharacterPose.TALKING, 0.32f, true, "できたか どうか 心配…"),
                StoryActor(StoryCharacterId.MILLER, CharacterPose.TALKING, 0.68f, false, "大丈夫ですよ！")
            ),
            prop = SceneProp.UNDOKAI_FLAGS,
            accentColorHex = 0xFFE64A19
        ),
        ChapterStorySceneSpec(
            chapterNumber = 41,
            badgeJp = "第41課 会話 • 荷物、預かりましょうか",
            titleMm = "အခန်း ၄၁ ကျိုတိုသွားခါနီး ပါဆယ်ပစ္စည်း ယဉ်ကျေးစွာ အပ်နှံခြင်း",
            captionMm = "ကာရီနာက ကျိုတိုခရီးမထွက်မီ သူငယ်ချင်းထံ လွှဲပေးရန် ပါဆယ်ထုပ်ကို အဆောင်မှူးထံ ယဉ်ကျေးစွာ အပ်နှံနေပုံ",
            backdrop = SceneBackdrop.CARETAKER_PARCEL_DESK,
            actors = listOf(
                StoryActor(StoryCharacterId.CARETAKER, CharacterPose.HANDING_ITEM, 0.32f, true, "預かりましょうか"),
                StoryActor(StoryCharacterId.CARINA, CharacterPose.BOWING, 0.68f, false, "渡して くださいませんか")
            ),
            prop = SceneProp.WRAPPED_PARCEL_KEYS,
            accentColorHex = 0xFF8D6E63
        ),
        ChapterStorySceneSpec(
            chapterNumber = 42,
            badgeJp = "第42課 会話 • 自分の 家を 建てる ために",
            titleMm = "အခန်း ၄၂ ကိုယ်ပိုင်အိမ်ဆောက်ရန်အတွက် ငွေစုနေသော မီလာ",
            captionMm = "အနာဂတ်တွင် ကိုယ်ပိုင်အိမ်ဆောက်ရန်အတွက် ငွေစုနေကြောင်း မီလာက ကိုဘာယာရှီအား ငွေစုဘူးနှင့် စိတ်ကူးပုံဖြင့် ပြောပြနေပုံ",
            backdrop = SceneBackdrop.HOUSE_SAVINGS_LOUNGE,
            actors = listOf(
                StoryActor(StoryCharacterId.KOBAYASHI, CharacterPose.TALKING, 0.32f, true, "何か買うものが あるの？"),
                StoryActor(StoryCharacterId.MILLER, CharacterPose.TALKING, 0.68f, false, "家を建てるために 貯めてる")
            ),
            prop = SceneProp.PIGGY_BANK_HOUSE_BUBBLE,
            accentColorHex = 0xFF00796B
        ),
        ChapterStorySceneSpec(
            chapterNumber = 43,
            badgeJp = "第43課 会話 • 優しそうな 人ですね",
            titleMm = "အခန်း ၄၃ ဓာတ်ပုံကြည့်၍ ဂျပန်စာဆရာပုံစံ ခန့်မှန်းချီးကျူးခြင်း",
            captionMm = "မာရီယာက ဓာတ်ပုံထဲမှ မီလာ့ဂျပန်စာဆရာကို ကြည့်၍ သဘောကောင်းမည့်ပုံပေါက်ကြောင်း (優しそう) ပြောဆိုနေပုံ",
            backdrop = SceneBackdrop.MAGAZINE_TEACHER_TABLE,
            actors = listOf(
                StoryActor(StoryCharacterId.MARIA, CharacterPose.POINTING, 0.32f, true, "優しそうな 人ですね"),
                StoryActor(StoryCharacterId.MILLER, CharacterPose.TALKING, 0.68f, false, "日本語の 先生ですよ")
            ),
            prop = SceneProp.MAGAZINE_PORTRAIT,
            accentColorHex = 0xFF7B1FA2
        ),
        ChapterStorySceneSpec(
            chapterNumber = 44,
            badgeJp = "第44課 会話 • 3センチぐらい 短く して ください",
            titleMm = "အခန်း ၄၄ ဆံပင်ညှပ်ဆိုင်တွင် ဆံပင်ပုံစံ မှာကြားခြင်း",
            captionMm = "ဆံပင်ညှပ်ဆိုင်မှန်ရှေ့တွင် ဧည့်သည်က ဓာတ်ပုံပြ၍ အနောက်ဘက် ၃ စင်တီမီတာခန့် တိုအောင် ညှပ်ပေးရန် ဆံပင်ညှပ်ဆရာအား ပြောနေပုံ",
            backdrop = SceneBackdrop.HAIR_SALON_MIRROR,
            actors = listOf(
                StoryActor(StoryCharacterId.STYLIST, CharacterPose.HANDING_ITEM, 0.34f, true, "きょうは どうなさいますか"),
                StoryActor(StoryCharacterId.CARINA, CharacterPose.SITTING, 0.66f, false, "3センチ短く してください")
            ),
            prop = SceneProp.SALON_SCISSORS_MIRROR_PHOTO,
            accentColorHex = 0xFFAD1457
        ),
        ChapterStorySceneSpec(
            chapterNumber = 45,
            badgeJp = "第45課 会話 • 一生懸命 練習したのに",
            titleMm = "အခန်း ၄၅ ကြိုးစားလေ့ကျင့်ခဲ့ပါလျက် ပြိုင်ပွဲမတိုင်မီ ဗိုက်အောင့်ခြင်း",
            captionMm = "ပြိုင်ပွဲအတွက် ကြိုးစားလေ့ကျင့်ခဲ့သော်လည်း ပွဲမစမီ ဗိုက်အောင့်၍ ရှုံးနိမ့်ခဲ့ကြောင်း မီလာက ယာမာဒအား ပြောပြနေပုံ",
            backdrop = SceneBackdrop.SPORTS_STADIUM_BENCH,
            actors = listOf(
                StoryActor(StoryCharacterId.YAMADA, CharacterPose.TALKING, 0.32f, true, "きのうの大会 どうでした？"),
                StoryActor(StoryCharacterId.MILLER, CharacterPose.HOLDING_THROAT, 0.68f, false, "練習したのに…")
            ),
            prop = SceneProp.STADIUM_TRACK_HOLD_STOMACH,
            accentColorHex = 0xFFC62828
        ),
        ChapterStorySceneSpec(
            chapterNumber = 46,
            badgeJp = "第46課 会話 • もうすぐ 着く はずです",
            titleMm = "အခန်း ၄၆ ဂတ်စ်မီးဖိုပြင်သူ မကြာခင်ရောက်လာတော့မည့် ဖုန်းစကား",
            captionMm = "မီးဖိုချောင် ဂတ်စ်မီးဖိုပျက်၍ ဝန်ဆောင်မှုစင်တာသို့ မီလာ ဖုန်းဆက်မေးရာ လွန်ခဲ့သော ၁၀ မိနစ်က ထွက်သွားပြီဟု ပြန်ဖြေနေပုံ",
            backdrop = SceneBackdrop.KITCHEN_GAS_PHONE,
            actors = listOf(
                StoryActor(StoryCharacterId.MILLER, CharacterPose.PHONE_CALL, 0.28f, true, "まだ 来ていません"),
                StoryActor(StoryCharacterId.CLERK, CharacterPose.PHONE_CALL, 0.72f, false, "もうすぐ 着くはずです")
            ),
            prop = SceneProp.GAS_STOVE_REPAIR_VAN,
            accentColorHex = 0xFF00838F
        ),
        ChapterStorySceneSpec(
            chapterNumber = 47,
            badgeJp = "第47課 会話 • 婚約した そうですよ",
            titleMm = "အခန်း ၄၇ ကော်ဖီဝိုင်းတွင် ဆန်းတို့စ်ညီမ စေ့စပ်သတင်း ပြောဆိုခြင်း",
            captionMm = "ယာမာဒ တိုမိုကိုနှင့် မာရီယာတို့ ကော်ဖီသောက်ရင်း ဆန်းတို့စ်၏ညီမလေး ဆရာဝန်တစ်ဦးနှင့် စေ့စပ်သတင်း (だそうです) ပြောဆိုနေပုံ",
            backdrop = SceneBackdrop.CAFE_ENGAGEMENT_CHAT,
            actors = listOf(
                StoryActor(StoryCharacterId.TOMOKO, CharacterPose.TALKING, 0.32f, true, "婚約した そうですよ"),
                StoryActor(StoryCharacterId.MARIA, CharacterPose.APPLAUSE, 0.68f, false, "お似合いの 二人ですね")
            ),
            prop = SceneProp.ENGAGEMENT_RING_BUBBLE,
            accentColorHex = 0xFFD81B60
        ),
        ChapterStorySceneSpec(
            chapterNumber = 48,
            badgeJp = "第48課 会話 • 休ませて いただけませんか",
            titleMm = "အခန်း ၄၈ မိဘများ လေဆိပ်သွားကြိုရန် ဌာနမှူးထံ ခွင့်တောင်းခြင်း",
            captionMm = "နိုင်ငံမှ မိဘများ လာမည်ဖြစ်၍ သောကြာနေ့ ခွင့်ယူခွင့်ပြုပါရန် ဆန်းတို့စ်က ဌာနခွဲမှူးထံ ယဉ်ကျေးစွာ ခွင့်တောင်းနေပုံ",
            backdrop = SceneBackdrop.MANAGER_OFFICE_LEAVE,
            actors = listOf(
                StoryActor(StoryCharacterId.SANTOS, CharacterPose.BOWING, 0.32f, true, "休ませて いただけませんか"),
                StoryActor(StoryCharacterId.BOSS, CharacterPose.TALKING, 0.68f, false, "仕事が 終わっていれば いいよ")
            ),
            prop = SceneProp.AIRPORT_PARENTS_BUBBLE,
            accentColorHex = 0xFF37474F
        ),
        ChapterStorySceneSpec(
            chapterNumber = 49,
            badgeJp = "第49課 会話 • よろしく お伝えください",
            titleMm = "အခန်း ၄၉ အလုပ်ခရီးအရေးပေါ်ထွက်ရ၍ ဆရာ့ဇနီးထံ ဂါရဝပြု ဖုန်းဆက်ခြင်း",
            captionMm = "မနက်ဖြန် ရုတ်တရက် ခရီးထွက်ရမည်ဖြစ်၍ တက္ကသိုလ်သွားနေသော ဆရာ့ထံ နှုတ်ဆက်စကားပါးပေးရန် ဆရာ့ဇနီးထံ ဖုန်းဆက်နေပုံ",
            backdrop = SceneBackdrop.HOME_CALL_STUDY_HALL,
            actors = listOf(
                StoryActor(StoryCharacterId.MILLER, CharacterPose.PHONE_CALL, 0.28f, true, "よろしく お伝えください"),
                StoryActor(StoryCharacterId.PROF_WIFE, CharacterPose.PHONE_CALL, 0.72f, false, "主人に 伝えておきます")
            ),
            prop = SceneProp.TRIP_SUITCASE_CALL,
            accentColorHex = 0xFF4527A0
        ),
        ChapterStorySceneSpec(
            chapterNumber = 50,
            badgeJp = "第50課 会話 • 心から 感謝いたします",
            titleMm = "အခန်း ၅၀ ဂျပန်စာပြိုင်ပွဲ ပထမဆုရှင် မီလာ၏ ကျေးဇူးတင်မိန့်ခွန်း",
            captionMm = "ဆုပေးပွဲစင်မြင့်ပေါ်တွင် အစီအစဉ်မှူးက ဂုဏ်ပြုကြေညာစဉ် ဆုဖလားကိုင်လျက် မီလာက ဆရာနှင့်သူငယ်ချင်းများကို ကျေးဇူးတင်စကား ပြောကြားနေပုံ",
            backdrop = SceneBackdrop.AWARD_CEREMONY_STAGE,
            actors = listOf(
                StoryActor(StoryCharacterId.EMCEE, CharacterPose.APPLAUSE, 0.28f, true, "優勝は ミラーさんです！"),
                StoryActor(StoryCharacterId.MILLER, CharacterPose.BOWING, 0.68f, false, "心から 感謝いたします！")
            ),
            prop = SceneProp.TROPHY_PODIUM_CONFETTI,
            accentColorHex = 0xFFFF8F00
        )
    ).associateBy { it.chapterNumber }

    fun getSpec(chapterNumber: Int): ChapterStorySceneSpec {
        return specs[chapterNumber] ?: specs.getValue(1)
    }

    fun getAllSpecs(): List<ChapterStorySceneSpec> = (1..50).map { getSpec(it) }
}
