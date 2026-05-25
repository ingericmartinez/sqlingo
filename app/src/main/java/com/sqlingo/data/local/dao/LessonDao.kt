package com.sqlingo.data.local.dao

import androidx.room.Dao
import androidx.room.Insert
import androidx.room.OnConflictStrategy
import androidx.room.Query
import com.sqlingo.data.local.entity.LessonEntity
import kotlinx.coroutines.flow.Flow

@Dao
interface LessonDao {

    @Query("SELECT * FROM lessons WHERE status = 'ACTIVE' ORDER BY worldId ASC, `order` ASC LIMIT 1")
    fun getCurrentLesson(): Flow<LessonEntity?>

    @Insert(onConflict = OnConflictStrategy.IGNORE)
    suspend fun insertAll(lessons: List<LessonEntity>)

    @Query("UPDATE lessons SET status = 'DONE', stars = 3 WHERE id = :lessonId")
    suspend fun markCompleted(lessonId: Int)
}
