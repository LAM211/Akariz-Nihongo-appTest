package com.example.data.curriculum

import com.example.model.ChapterData

interface ChapterProvider {
    val chapterNumber: Int
    fun getChapter(): ChapterData
}
