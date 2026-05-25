package com.sqlingo.data.local.entity

import androidx.room.Entity
import androidx.room.ForeignKey
import androidx.room.Index
import androidx.room.PrimaryKey

@Entity(
    tableName = "exercises",
    foreignKeys = [
        ForeignKey(
            entity = LessonEntity::class,
            parentColumns = ["id"],
            childColumns = ["lessonId"],
            onDelete = ForeignKey.CASCADE
        )
    ],
    indices = [Index("lessonId")]
)
data class ExerciseEntity(
    @PrimaryKey val id: Int,
    val lessonId: Int,
    val question: String,
    val hint: String?,
    val expectedQuery: String,
    val schemaContext: String,
    val order: Int,
    val exerciseType: String = "FILL_IN"
)
