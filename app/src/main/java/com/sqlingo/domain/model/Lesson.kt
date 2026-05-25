package com.sqlingo.domain.model

data class Lesson(
    val id: Int,
    val worldId: Int,
    val title: String,
    val description: String,
    val status: ContentStatus,
    val stars: Int = 0,
    val isProject: Boolean = false,
    val progressPct: Int = 0,
    val order: Int,
    val xpReward: Int = 10
)
