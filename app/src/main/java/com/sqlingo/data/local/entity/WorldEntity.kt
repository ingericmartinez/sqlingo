package com.sqlingo.data.local.entity

import androidx.room.Entity
import androidx.room.PrimaryKey

@Entity(tableName = "worlds")
data class WorldEntity(
    @PrimaryKey val id: Int,
    val num: Int,
    val title: String,
    val subtitle: String,
    val emoji: String,
    val why: String
)
