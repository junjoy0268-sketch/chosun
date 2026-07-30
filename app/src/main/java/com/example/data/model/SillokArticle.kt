package com.example.data.model

data class SillokArticle(
    val articleId: String,
    val url: String,
    val title: String,
    val king: String,
    val gregorianYear: Int,
    val excerpt: String,
    val koreanContent: String = "",
    val hanjaContent: String = "",
    val dateDescription: String = ""
)
