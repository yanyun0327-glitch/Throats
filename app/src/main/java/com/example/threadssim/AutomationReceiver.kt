package com.example.threadssim

import android.content.BroadcastReceiver
import android.content.Context
import android.content.Intent
import android.util.Log

class AutomationReceiver : BroadcastReceiver() {
    companion object {
        const val ACTION_CREATE_POST = "com.example.threadssim.ACTION_CREATE_POST"
        const val ACTION_REPOST = "com.example.threadssim.ACTION_REPOST"
        
        const val EXTRA_CONTENT = "content"
        const val EXTRA_AUTHOR = "author"
        const val EXTRA_POST_ID = "post_id"
    }

    override fun onReceive(context: Context, intent: Intent) {
        when (intent.action) {
            ACTION_CREATE_POST -> {
                val content = intent.getStringExtra(EXTRA_CONTENT) ?: return
                val author = intent.getStringExtra(EXTRA_AUTHOR) ?: "AutomationUser"
                PostRepository.createPost(content, author)
                Log.d("AutomationReceiver", "Created post: $content by $author")
            }
            ACTION_REPOST -> {
                val postId = intent.getStringExtra(EXTRA_POST_ID) ?: return
                val author = intent.getStringExtra(EXTRA_AUTHOR) ?: "AutomationUser"
                val repost = PostRepository.repost(postId, author)
                if (repost != null) {
                    Log.d("AutomationReceiver", "Reposted: $postId by $author")
                } else {
                    Log.e("AutomationReceiver", "Failed to repost: $postId not found")
                }
            }
        }
    }
}
