package com.example.data.curriculum

import com.example.data.curriculum.chapters.*
import com.example.model.ChapterData

object ChapterRegistry {
    val providers: List<ChapterProvider> by lazy {
        listOf(
            Chapter01Provider, Chapter02Provider, Chapter03Provider, Chapter04Provider, Chapter05Provider,
            Chapter06Provider, Chapter07Provider, Chapter08Provider, Chapter09Provider, Chapter10Provider,
            Chapter11Provider, Chapter12Provider, Chapter13Provider, Chapter14Provider, Chapter15Provider,
            Chapter16Provider, Chapter17Provider, Chapter18Provider, Chapter19Provider, Chapter20Provider,
            Chapter21Provider, Chapter22Provider, Chapter23Provider, Chapter24Provider, Chapter25Provider,
            Chapter26Provider, Chapter27Provider, Chapter28Provider, Chapter29Provider, Chapter30Provider,
            Chapter31Provider, Chapter32Provider, Chapter33Provider, Chapter34Provider, Chapter35Provider,
            Chapter36Provider, Chapter37Provider, Chapter38Provider, Chapter39Provider, Chapter40Provider,
            Chapter41Provider, Chapter42Provider, Chapter43Provider, Chapter44Provider, Chapter45Provider,
            Chapter46Provider, Chapter47Provider, Chapter48Provider, Chapter49Provider, Chapter50Provider
        )
    }

    fun getBundledChapter(chapterNumber: Int): ChapterData? {
        return providers.firstOrNull { it.chapterNumber == chapterNumber }?.getChapter()
    }

    fun getAllBundledChapters(): List<ChapterData> {
        return providers.sortedBy { it.chapterNumber }.map { it.getChapter() }
    }
}
