package com.sqlingo.data.repository

import com.sqlingo.data.local.dao.TrophyDao
import com.sqlingo.data.local.dao.UserProfileDao
import com.sqlingo.data.local.entity.TrophyEntity
import com.sqlingo.data.local.entity.UserProfileEntity
import com.sqlingo.domain.model.Trophy
import com.sqlingo.domain.model.UserProfile
import com.sqlingo.domain.repository.UserProfileRepository
import kotlinx.coroutines.flow.Flow
import kotlinx.coroutines.flow.map
import javax.inject.Inject

class UserProfileRepositoryImpl @Inject constructor(
    private val userProfileDao: UserProfileDao,
    private val trophyDao: TrophyDao
) : UserProfileRepository {

    override fun getUserProfile(): Flow<UserProfile> =
        userProfileDao.getUserProfile().map { it?.toDomain() ?: UserProfile.default() }

    override fun getTrophies(): Flow<List<Trophy>> =
        trophyDao.getAllTrophies().map { it.map(TrophyEntity::toDomain) }

    override suspend fun addXp(amount: Int) = userProfileDao.addXp(amount)

    override suspend fun addCoins(amount: Int) = userProfileDao.addCoins(amount)

    override suspend fun updateDisplayName(name: String) = userProfileDao.updateDisplayName(name)
}

private fun UserProfileEntity.toDomain() = UserProfile(
    displayName = displayName,
    level = level,
    xp = xp,
    xpToNextLevel = xpToNextLevel,
    streak = streak,
    coins = coins,
    hearts = hearts,
    exercisesSolved = exercisesSolved,
    worldsCompleted = worldsCompleted
)

private fun TrophyEntity.toDomain() = Trophy(
    id = id,
    worldNum = worldNum,
    emoji = emoji,
    label = label,
    isUnlocked = isUnlocked
)
