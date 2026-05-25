package com.sqlingo.data.local.dao

import androidx.room.Dao
import androidx.room.Insert
import androidx.room.OnConflictStrategy
import androidx.room.Query
import com.sqlingo.data.local.entity.TrophyEntity
import kotlinx.coroutines.flow.Flow

@Dao
interface TrophyDao {

    @Query("SELECT * FROM trophies ORDER BY worldNum ASC")
    fun getAllTrophies(): Flow<List<TrophyEntity>>

    @Insert(onConflict = OnConflictStrategy.IGNORE)
    suspend fun insertAll(trophies: List<TrophyEntity>)

    @Query("UPDATE trophies SET isUnlocked = 1 WHERE worldNum = :worldNum")
    suspend fun unlockTrophy(worldNum: Int)
}
