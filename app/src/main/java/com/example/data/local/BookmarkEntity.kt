package com.example.data.local

import androidx.room.Entity
import androidx.room.PrimaryKey

@Entity(tableName = "bookmarks")
data class BookmarkEntity(
    @PrimaryKey
    val articleId: String,
    val title: String,
    val king: String,
    val gregorianYear: Int,
    val excerpt: String,
    val fullKoreanContent: String,
    val fullHanjaContent: String,
    val url: String,
    val dateDescription: String,
    val savedTimestamp: Long = System.currentTimeMillis()
)
