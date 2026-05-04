package com.example.threadssim

data class Post(
    val id: String,
    val content: String,
    val author: String,
    val timestamp: Long = System.currentTimeMillis(),
    val originalPostId: String? = null,
    val likesCount: Int = 0,
    val isLiked: Boolean = false
)
