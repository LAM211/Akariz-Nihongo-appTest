package com.example.model

import com.squareup.moshi.JsonClass

enum class JlptLevel(val label: String) {
    N5("JLPT N5"),
    N4("JLPT N4")
}

enum class BookPart(val titleJp: String, val titleMm: String) {
    MINNA_I("みんなの日本語 初級 I", "မင်နာ့နို နိဟွန်းဂို ပထမတွဲ (အခန်း ၁–၂၅)"),
    MINNA_II("みんなの日本語 初級 II", "မင်နာ့နို နိဟွန်းဂို ဒုတိယတွဲ (အခန်း ၂၆–၅၀)")
}

enum class MediaType {
    ILLUSTRATION,
    AUDIO
}

enum class KanjiGroupType(val titleMm: String, val badgeJp: String) {
    SIMILAR_CATEGORY("မျိုးတူစု (အမျိုးအစားတူ)", "意味グループ"),
    ANTONYM("ဆန့်ကျင်ဘက်စာလုံးများ", "対義語"),
    LOOK_ALIKE("ရေးသားပုံဆင်တူ နီးစပ်တဲ့စာလုံး", "似た漢字")
}

@JsonClass(generateAdapter = true)
data class VocabItem(
    val id: String,
    val kanji: String,
    val kana: String,
    val partOfSpeech: String,
    val meaningMm: String,
    val noteMm: String = ""
)

@JsonClass(generateAdapter = true)
data class SentenceItem(
    val id: String,
    val jpRuby: String,
    val mm: String,
    val noteMm: String = ""
)

@JsonClass(generateAdapter = true)
data class GrammarPoint(
    val id: String,
    val patternJp: String,
    val titleMm: String,
    val explanationMm: String,
    val tipMm: String = "",
    val examples: List<SentenceItem>
)

@JsonClass(generateAdapter = true)
data class ExerciseAItem(
    val id: String,
    val patternJp: String,
    val breakdownMm: String
)

@JsonClass(generateAdapter = true)
data class ExerciseBItem(
    val id: String,
    val promptJp: String,
    val answerJp: String,
    val mm: String
)

@JsonClass(generateAdapter = true)
data class DialogueLine(
    val speakerJp: String,
    val speakerMm: String,
    val jpRuby: String,
    val mm: String
)

@JsonClass(generateAdapter = true)
data class ExerciseCItem(
    val id: String,
    val titleMm: String,
    val dialogue: List<DialogueLine>
)

@JsonClass(generateAdapter = true)
data class KaiwaSection(
    val titleJp: String,
    val titleMm: String,
    val contextMm: String,
    val lines: List<DialogueLine>,
    val audioSlotId: String
)

@JsonClass(generateAdapter = true)
data class ComprehensionQuestion(
    val questionRuby: String,
    val questionMm: String,
    val answerJp: String,
    val answerMm: String
)

@JsonClass(generateAdapter = true)
data class DokkaiSection(
    val titleJp: String,
    val titleMm: String,
    val passageRuby: String,
    val passageMm: String,
    val questions: List<ComprehensionQuestion>
)

@JsonClass(generateAdapter = true)
data class ListeningPrompt(
    val label: String,
    val transcriptRuby: String,
    val answerMm: String
)

@JsonClass(generateAdapter = true)
data class ChoukaiSection(
    val titleMm: String,
    val instructionMm: String,
    val prompts: List<ListeningPrompt>,
    val audioSlotId: String
)

@JsonClass(generateAdapter = true)
data class MediaSlot(
    val id: String,
    val type: MediaType,
    val titleMm: String,
    val captionJp: String,
    val captionMm: String,
    val bundledDrawableName: String? = null,
    val bundledRawName: String? = null,
    val assetStatusNoteMm: String = "မူရင်းစာအုပ်ပုံ/အသံဖိုင် slot (မထည့်သွင်းရသေးပါက ယာယီပုံစံဖြင့် ပြသထားပါသည်)"
)

@JsonClass(generateAdapter = true)
data class ChapterData(
    val chapterNumber: Int,
    val version: String = "1.0.0",
    val book: BookPart,
    val jlptLevel: JlptLevel,
    val titleJp: String,
    val titleMm: String,
    val themeMm: String,
    val teacherIntroMm: String,
    val vocabulary: List<VocabItem>,
    val bunkei: List<SentenceItem>,
    val reibun: List<SentenceItem>,
    val grammarPoints: List<GrammarPoint>,
    val renshuuA: List<ExerciseAItem>,
    val renshuuB: List<ExerciseBItem>,
    val renshuuC: List<ExerciseCItem>,
    val kaiwa: KaiwaSection,
    val dokkai: DokkaiSection? = null,
    val choukai: ChoukaiSection? = null,
    val mediaSlots: List<MediaSlot> = emptyList(),
    val studyTipMm: String = ""
)

data class KanjiGroupItem(
    val kanji: String,
    val kana: String,
    val meaningMm: String,
    val hintMm: String = ""
)

data class KanjiGroupEntry(
    val id: String,
    val category: KanjiGroupType,
    val titleMm: String,
    val descriptionMm: String,
    val items: List<KanjiGroupItem>,
    val relatedChapters: List<Int>
)

data class StudyGuideTip(
    val id: String,
    val titleMm: String,
    val categoryMm: String,
    val bodyMm: String,
    val warningMm: String = ""
)

data class SearchHit(
    val id: String,
    val chapterNumber: Int,
    val sectionType: String,
    val primaryJp: String,
    val secondaryText: String,
    val meaningMm: String
)
