package com.sqlingo.data.local.entity

import androidx.room.Entity
import androidx.room.PrimaryKey

@Entity(tableName = "trophies")
data class TrophyEntity(
    @PrimaryKey val id: Int,
    val worldNum: Int,
    val emoji: String,
    val label: String,
    val isUnlocked: Boolean = false
)
