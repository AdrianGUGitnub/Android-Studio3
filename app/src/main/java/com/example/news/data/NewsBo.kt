package com.example.news.data

import android.os.Parcelable
import kotlinx.parcelize.Parcelize

@Parcelize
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
) : Parcelable