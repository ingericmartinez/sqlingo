package com.sqlingo.data.local.database

import androidx.room.Database
import androidx.room.RoomDatabase
import com.sqlingo.data.local.dao.ExerciseDao
import com.sqlingo.data.local.dao.LessonDao
import com.sqlingo.data.local.dao.TrophyDao
import com.sqlingo.data.local.dao.UserProfileDao
import com.sqlingo.data.local.dao.UserProgressDao
import com.sqlingo.data.local.dao.WorldDao
import com.sqlingo.data.local.entity.ExerciseEntity
import com.sqlingo.data.local.entity.LessonEntity
import com.sqlingo.data.local.entity.TrophyEntity
import com.sqlingo.data.local.entity.UserProfileEntity
import com.sqlingo.data.local.entity.UserProgressEntity
import com.sqlingo.data.local.entity.WorldEntity

@Database(
    entities = [
        WorldEntity::class,
        LessonEntity::class,
        ExerciseEntity::class,
        UserProfileEntity::class,
        UserProgressEntity::class,
        TrophyEntity::class
    ],
    version = 1,
    exportSchema = false
)
abstract class SqlingoDatabase : RoomDatabase() {
    abstract fun worldDao(): WorldDao
    abstract fun lessonDao(): LessonDao
    abstract fun exerciseDao(): ExerciseDao
    abstract fun userProfileDao(): UserProfileDao
    abstract fun userProgressDao(): UserProgressDao
    abstract fun trophyDao(): TrophyDao
}
