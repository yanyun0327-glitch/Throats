package com.example.threadssim

import kotlinx.coroutines.flow.MutableStateFlow
import kotlinx.coroutines.flow.StateFlow
import kotlinx.coroutines.flow.asStateFlow
import java.util.UUID

object PostRepository {
    private val _posts = MutableStateFlow<List<Post>>(listOf(
        Post(UUID.randomUUID().toString(), "Welcome to the Throats Simulation!", "throat"),
        Post(UUID.randomUUID().toString(), "This is a clone designed for mobile automation testing. You can create posts and repost content.", "admin"),
        Post(UUID.randomUUID().toString(), "Tap the heart to like or the refresh icon to repost!", "system")
    ))
    val posts: StateFlow<List<Post>> = _posts.asStateFlow()

    fun createPost(content: String, author: String): Post {
        val newPost = Post(
            id = UUID.randomUUID().toString(),
            content = content,
            author = author
        )
        _posts.value = _posts.value + newPost
        return newPost
    }

    fun repost(originalPostId: String, author: String): Post? {
        val originalPost = _posts.value.find { it.id == originalPostId } ?: return null
        val repost = Post(
            id = UUID.randomUUID().toString(),
            content = originalPost.content,
            author = author,
            originalPostId = originalPostId
        )
        _posts.value = _posts.value + repost
        return repost
    }

    fun toggleLike(postId: String) {
        _posts.value = _posts.value.map { post ->
            if (post.id == postId) {
                val newIsLiked = !post.isLiked
                post.copy(
                    isLiked = newIsLiked,
                    likesCount = if (newIsLiked) post.likesCount + 1 else post.likesCount - 1
                )
            } else {
                post
            }
        }
    }
}
