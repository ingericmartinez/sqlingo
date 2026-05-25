package com.sqlingo.domain.model

data class DailyChallenge(
    val question: String,
    val sqlTemplate: String,
    val options: List<String>,
    val correctIndex: Int,
    val coinReward: Int = 50
)
