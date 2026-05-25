package com.sqlingo.domain.model

data class World(
    val id: Int,
    val num: Int,
    val title: String,
    val subtitle: String,
    val emoji: String,
    val why: String,
    val lessons: List<Lesson> = emptyList()
) {
    val status: ContentStatus
        get() = when {
            lessons.isEmpty() -> ContentStatus.LOCKED
            lessons.all { it.status == ContentStatus.DONE } -> ContentStatus.DONE
            lessons.any { it.status == ContentStatus.ACTIVE || it.status == ContentStatus.DONE } -> ContentStatus.ACTIVE
            else -> ContentStatus.LOCKED
        }

    val completedCount: Int get() = lessons.count { it.status == ContentStatus.DONE }
    val progressPct: Int get() = if (lessons.isEmpty()) 0 else completedCount * 100 / lessons.size
}
