package com.sqlingo.domain.usecase

import com.sqlingo.domain.model.Exercise
import com.sqlingo.domain.repository.LessonRepository
import kotlinx.coroutines.flow.Flow
import javax.inject.Inject

class GetExercisesUseCase @Inject constructor(
    private val repository: LessonRepository
) {
    operator fun invoke(lessonId: Int): Flow<List<Exercise>> =
        repository.getExercisesByLessonId(lessonId)
}
