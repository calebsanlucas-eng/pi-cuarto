package com.example.vocapp.data.model

data class Questionnaire(
    val id: Int,
    val title: String,
    val description: String,
    val questions: List<Question>?
)

