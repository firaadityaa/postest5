package com.fira.postest5

data class Post(
    val profileImageResId: Int,
    val username: String,
    val imageResId: Int = 0,
    val caption: String,
    val imageUri: String? = null
)
