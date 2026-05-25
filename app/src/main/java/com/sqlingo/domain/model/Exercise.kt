package com.sqlingo.domain.model

data class Exercise(
    val id: Int,
    val lessonId: Int,
    val question: String,
    val hint: String?,
    val expectedQuery: String,
    val schemaContext: String,
    val order: Int,
    val exerciseType: ExerciseType = ExerciseType.FILL_IN
)
