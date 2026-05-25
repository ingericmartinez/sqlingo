package com.sqlingo.data.local.entity

import androidx.room.Entity
import androidx.room.PrimaryKey

@Entity(tableName = "user_profile")
data class UserProfileEntity(
    @PrimaryKey val id: Int = 1,
    val displayName: String = "Tu",
    val level: Int = 1,
    val xp: Int = 0,
    val xpToNextLevel: Int = 100,
    val streak: Int = 0,
    val coins: Int = 0,
    val hearts: Int = 5,
    val exercisesSolved: Int = 0,
    val worldsCompleted: Int = 0
)
