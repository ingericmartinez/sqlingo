package com.sqlingo.data.local.dao

import androidx.room.Dao
import androidx.room.Insert
import androidx.room.OnConflictStrategy
import androidx.room.Query
import androidx.room.Transaction
import com.sqlingo.data.local.entity.WorldEntity
import com.sqlingo.data.local.relation.WorldWithLessons
import kotlinx.coroutines.flow.Flow

@Dao
interface WorldDao {

    @Transaction
    @Query("SELECT * FROM worlds ORDER BY num ASC")
    fun getWorldsWithLessons(): Flow<List<WorldWithLessons>>

    @Insert(onConflict = OnConflictStrategy.IGNORE)
    suspend fun insertAll(worlds: List<WorldEntity>)
}
