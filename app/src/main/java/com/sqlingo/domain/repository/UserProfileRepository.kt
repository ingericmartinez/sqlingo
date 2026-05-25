package com.sqlingo.domain.repository

import com.sqlingo.domain.model.Trophy
import com.sqlingo.domain.model.UserProfile
import kotlinx.coroutines.flow.Flow

interface UserProfileRepository {
    fun getUserProfile(): Flow<UserProfile>
    fun getTrophies(): Flow<List<Trophy>>
    suspend fun addXp(amount: Int)
    suspend fun addCoins(amount: Int)
    suspend fun updateDisplayName(name: String)
}
