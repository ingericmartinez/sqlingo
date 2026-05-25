package com.sqlingo.data.repository

import com.sqlingo.data.local.dao.ExerciseDao
import com.sqlingo.data.local.dao.LessonDao
import com.sqlingo.data.local.dao.UserProgressDao
import com.sqlingo.data.local.dao.WorldDao
import com.sqlingo.data.local.entity.ExerciseEntity
import com.sqlingo.data.local.entity.LessonEntity
import com.sqlingo.data.local.entity.UserProgressEntity
import com.sqlingo.domain.model.ContentStatus
import com.sqlingo.domain.model.Exercise
import com.sqlingo.domain.model.ExerciseType
import com.sqlingo.domain.model.Lesson
import com.sqlingo.domain.model.World
import com.sqlingo.domain.repository.LessonRepository
import kotlinx.coroutines.flow.Flow
import kotlinx.coroutines.flow.map
import javax.inject.Inject

class LessonRepositoryImpl @Inject constructor(
    private val worldDao: WorldDao,
    private val lessonDao: LessonDao,
    private val exerciseDao: ExerciseDao,
    private val userProgressDao: UserProgressDao
) : LessonRepository {

    override fun getWorlds(): Flow<List<World>> =
        worldDao.getWorldsWithLessons().map { list ->
            list.map { wl ->
                World(
                    id = wl.world.id,
                    num = wl.world.num,
                    title = wl.world.title,
                    subtitle = wl.world.subtitle,
                    emoji = wl.world.emoji,
                    why = wl.world.why,
                    lessons = wl.lessons.sortedBy { it.order }.map { it.toDomain() }
                )
            }
        }

    override fun getCurrentLesson(): Flow<Lesson?> =
        lessonDao.getCurrentLesson().map { it?.toDomain() }

    override fun getExercisesByLessonId(lessonId: Int): Flow<List<Exercise>> =
        exerciseDao.getExercisesByLessonId(lessonId).map { it.map(ExerciseEntity::toDomain) }

    override suspend fun markLessonCompleted(lessonId: Int) {
        lessonDao.markCompleted(lessonId)
        userProgressDao.upsert(
            UserProgressEntity(
                lessonId = lessonId,
                isCompleted = true,
                score = 100,
                completedAt = System.currentTimeMillis()
            )
        )
    }
}

private fun LessonEntity.toDomain() = Lesson(
    id = id,
    worldId = worldId,
    title = title,
    description = description,
    status = ContentStatus.valueOf(status),
    stars = stars,
    isProject = isProject,
    progressPct = progressPct,
    order = order,
    xpReward = xpReward
)

private fun ExerciseEntity.toDomain() = Exercise(
    id = id,
    lessonId = lessonId,
    question = question,
    hint = hint,
    expectedQuery = expectedQuery,
    schemaContext = schemaContext,
    order = order,
    exerciseType = ExerciseType.valueOf(exerciseType)
)
