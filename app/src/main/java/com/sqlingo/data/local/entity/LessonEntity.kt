package com.sqlingo.data.local.entity

import androidx.room.Entity
import androidx.room.ForeignKey
import androidx.room.Index
import androidx.room.PrimaryKey

@Entity(
    tableName = "lessons",
    foreignKeys = [
        ForeignKey(
            entity = WorldEntity::class,
            parentColumns = ["id"],
            childColumns = ["worldId"],
            onDelete = ForeignKey.CASCADE
        )
    ],
    indices = [Index("worldId")]
)
data class LessonEntity(
    @PrimaryKey val id: Int,
    val worldId: Int,
    val title: String,
    val description: String,
    val status: String,
    val stars: Int = 0,
    val isProject: Boolean = false,
    val progressPct: Int = 0,
    val order: Int,
    val xpReward: Int = 10
)
