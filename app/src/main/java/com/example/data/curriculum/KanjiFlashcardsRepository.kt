package com.example.data.curriculum

import com.example.model.JlptLevel

enum class KanjiVisualMotif {
    SUN,
    MOON,
    MOUNTAIN,
    WATER,
    TREE,
    FIRE,
    PERSON,
    BOOK,
    TIME,
    TALK,
    HEART,
    HOME,
    GO_PATH,
    EYE_LOOK,
    HAND_HOLD,
    UP_DOWN
}

data class KanjiCompound(
    val word: String,
    val reading: String,
    val meaningMm: String
)

data class KanjiFlashcard(
    val id: String,
    val kanji: String,
    val onyomi: String,
    val kunyomi: String,
    val meaningMm: String,
    val jlptLevel: JlptLevel,
    val relatedChapters: List<Int>,
    val motif: KanjiVisualMotif,
    val compounds: List<KanjiCompound>,
    val antonyms: List<String>,
    val memoryTipMm: String
)

object KanjiFlashcardsRepository {
    val cards: List<KanjiFlashcard> = (
        KanjiFlashcardsN5.cards +
            KanjiFlashcardsN4Part1.cards +
            KanjiFlashcardsN4Part2.cards
        ).distinctBy { it.kanji }
}
