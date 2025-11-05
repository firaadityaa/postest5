package com.fira.postest5

interface PostActionListener {
    fun onEdit(post: Post, position: Int)
    fun onDelete(post: Post, position: Int)
}
