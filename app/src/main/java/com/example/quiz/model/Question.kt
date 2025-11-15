package com.example.quiz.model

data class Question(
    val id: Int,
    val question: String,
    val clubName: String,
    val firstAnswer: String,
    val secondAnswer: String,
    val thirdAnswer: String,
    val fourthAnswer: String,
    val clubImg: Int,
    val correctAnswer: Int
    )