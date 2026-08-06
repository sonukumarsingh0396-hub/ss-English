package com.example.sseng

data class Question(
    val question: String,
    val options: List<String>,
    val correctAnswerIndex: Int
)