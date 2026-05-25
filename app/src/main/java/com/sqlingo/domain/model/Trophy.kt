package com.sqlingo.domain.model

data class Trophy(
    val id: Int,
    val worldNum: Int,
    val emoji: String,
    val label: String,
    val isUnlocked: Boolean
)
