package com.sqlingo.data.local.relation

import androidx.room.Embedded
import androidx.room.Relation
import com.sqlingo.data.local.entity.LessonEntity
import com.sqlingo.data.local.entity.WorldEntity

data class WorldWithLessons(
    @Embedded val world: WorldEntity,
    @Relation(parentColumn = "id", entityColumn = "worldId")
    val lessons: List<LessonEntity>
)
