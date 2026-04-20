package com.example.news.data

data class NewsBo(
    val id: Int,
    val title: String,
    val header: String,
    val imageResId: Int,
    val date: String,
    val readingTime: String,
    val author: AuthorBo,
    val blog: BlogBo,
    val categoryId: Int
)