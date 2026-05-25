package com.sqlingo.domain.usecase

import com.sqlingo.domain.model.World
import com.sqlingo.domain.repository.LessonRepository
import kotlinx.coroutines.flow.Flow
import javax.inject.Inject

class GetLessonsUseCase @Inject constructor(
    private val repository: LessonRepository
) {
    operator fun invoke(): Flow<List<World>> = repository.getWorlds()
}
