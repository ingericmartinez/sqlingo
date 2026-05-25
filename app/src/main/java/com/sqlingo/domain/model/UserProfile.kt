package com.sqlingo.domain.model

data class UserProfile(
    val displayName: String,
    val level: Int,
    val xp: Int,
    val xpToNextLevel: Int,
    val streak: Int,
    val coins: Int,
    val hearts: Int,
    val exercisesSolved: Int,
    val worldsCompleted: Int
) {
    val levelProgress: Float get() = if (xpToNextLevel == 0) 1f else xp.toFloat() / xpToNextLevel

    companion object {
        fun default() = UserProfile(
            displayName = "Tu",
            level = 1,
            xp = 0,
            xpToNextLevel = 100,
            streak = 0,
            coins = 0,
            hearts = 5,
            exercisesSolved = 0,
            worldsCompleted = 0
        )
    }
}
