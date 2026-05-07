package com.example.news.data

import com.example.news.R

object NewsProvider {
    val newsList = listOf(
        NewsBo(
            id = 1,
            title = "The Future of Android Development with Jetpack Compose",
            header = "Compose is revolutionary for UI",
            imageResId = R.drawable.logo,
            date = "Oct 24",
            readingTime = "5 min read",
            author = AuthorBo("John", "Doe", R.drawable.pfp1),
            blog = BlogBo(
                description = "This will be a deep dive into declarative UI",
                body = "Compose is becoming the standard for mobile development, and it's ..."
            ),
            categoryId = 1
        ),
        NewsBo(
            id = 2,
            title = "Kotlin Multiplatform: Build for every platform",
            header = "Write once, run everywhere",
            imageResId = R.drawable.logo,
            date = "Oct 23",
            readingTime = "8 min read",
            author = AuthorBo("Jane", "Smith", R.drawable.pfp2),
            blog = BlogBo(
                description = "Learn how to share logic between iOS and Android.",
                body = "KMP is becoming the standard for mobile development..."
            ),
            categoryId = 2
        ),
        NewsBo(
            id = 3,
            title = "Modern Android Architecture: A Guide to Clean Code and Scalability",
            header = "Build apps that last",
            imageResId = R.drawable.logo,
            date = "Oct 22",
            readingTime = "12 min read",
            author = AuthorBo("Michael", "Stevens", R.drawable.pfp3),
            blog = BlogBo(
                description = "Architecture is the backbone of any professional application.",
                body = "In this article, we explore MVVM, MVI, and how to structure your data layer..."
            ),
            categoryId = 1
        ),
        NewsBo(
            id = 4,
            title = "Material 3: Design Secrets",
            header = "Beautiful UIs made easy",
            imageResId = R.drawable.logo,
            date = "Oct 21",
            readingTime = "4 min read",
            author = AuthorBo("Sarah", "Connor", R.drawable.pfp4),
            blog = BlogBo(
                description = "The new Material Design system is here to stay.",
                body = "Learn how to use dynamic colors and the new component library..."
            ),
            categoryId = 3
        ),
        NewsBo(
            id = 5,
            title = "The Rise of AI in Mobile Development",
            header = "Copilot and beyond",
            imageResId = R.drawable.logo,
            date = "Oct 20",
            readingTime = "7 min read",
            author = AuthorBo("David", "Lightman", R.drawable.pfp5),
            blog = BlogBo(
                description = "Is AI going to write our code? Let's find out.",
                body = "Large language models are changing how we debug and write boilerplate..."
            ),
            categoryId = 1
        ),
        NewsBo(
            id = 6,
            title = "Optimization Tips for Jetpack Compose Performance",
            header = "Make it buttery smooth",
            imageResId = R.drawable.logo,
            date = "Oct 19",
            readingTime = "10 min read",
            author = AuthorBo("Linus", "Torvalds", R.drawable.pfp6),
            blog = BlogBo(
                description = "Avoid unnecessary recompositions in your UI.",
                body = "Use remember, derivedStateOf, and keys in your LazyColumns..."
            ),
            categoryId = 2
        ),
        NewsBo(
            id = 7,
            title = "Global News: Tech Layoffs and the Future of the Industry",
            header = "Market update 2024",
            imageResId = R.drawable.logo,
            date = "Oct 18",
            readingTime = "6 min read",
            author = AuthorBo("Ada", "Lovelace", R.drawable.pfp7),
            blog = BlogBo(
                description = "An overview of the current state of the tech job market.",
                body = "While some companies shrink, others are growing faster than ever..."
            ),
            categoryId = 3
        )
    )
    fun getInterests(): List<InterestBo> {
        return listOf(
            InterestBo(1, "Technology"),
            InterestBo(2, "Compose"),
            InterestBo(3, "Android")
        )
    }
}