package com.sqlingo.domain.model

data class UserProgress(
    val lessonId: Int,
    val isCompleted: Boolean,
    val score: Int,
    val completedAt: Long?
)
