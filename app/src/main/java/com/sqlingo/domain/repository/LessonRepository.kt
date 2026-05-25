package com.sqlingo.domain.repository

import com.sqlingo.domain.model.Exercise
import com.sqlingo.domain.model.Lesson
import com.sqlingo.domain.model.World
import kotlinx.coroutines.flow.Flow

interface LessonRepository {
    fun getWorlds(): Flow<List<World>>
    fun getCurrentLesson(): Flow<Lesson?>
    fun getExercisesByLessonId(lessonId: Int): Flow<List<Exercise>>
    suspend fun markLessonCompleted(lessonId: Int)
}
