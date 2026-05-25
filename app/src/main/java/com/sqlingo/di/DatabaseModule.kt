package com.sqlingo.di

import android.content.Context
import androidx.room.Room
import com.sqlingo.data.local.dao.ExerciseDao
import com.sqlingo.data.local.dao.LessonDao
import com.sqlingo.data.local.dao.TrophyDao
import com.sqlingo.data.local.dao.UserProfileDao
import com.sqlingo.data.local.dao.UserProgressDao
import com.sqlingo.data.local.dao.WorldDao
import com.sqlingo.data.local.database.DatabaseCallback
import com.sqlingo.data.local.database.SqlingoDatabase
import dagger.Module
import dagger.Provides
import dagger.hilt.InstallIn
import dagger.hilt.android.qualifiers.ApplicationContext
import dagger.hilt.components.SingletonComponent
import javax.inject.Provider
import javax.inject.Singleton

@Module
@InstallIn(SingletonComponent::class)
object DatabaseModule {

    @Provides
    @Singleton
    fun provideDatabase(
        @ApplicationContext context: Context,
        worldDaoProvider: Provider<WorldDao>,
        lessonDaoProvider: Provider<LessonDao>,
        exerciseDaoProvider: Provider<ExerciseDao>,
        userProfileDaoProvider: Provider<UserProfileDao>,
        trophyDaoProvider: Provider<TrophyDao>
    ): SqlingoDatabase = Room.databaseBuilder(
        context,
        SqlingoDatabase::class.java,
        "sqlingo.db"
    )
        .fallbackToDestructiveMigration()
        .addCallback(
            DatabaseCallback(
                worldDaoProvider,
                lessonDaoProvider,
                exerciseDaoProvider,
                userProfileDaoProvider,
                trophyDaoProvider
            )
        )
        .build()

    @Provides fun provideWorldDao(db: SqlingoDatabase): WorldDao = db.worldDao()
    @Provides fun provideLessonDao(db: SqlingoDatabase): LessonDao = db.lessonDao()
    @Provides fun provideExerciseDao(db: SqlingoDatabase): ExerciseDao = db.exerciseDao()
    @Provides fun provideUserProfileDao(db: SqlingoDatabase): UserProfileDao = db.userProfileDao()
    @Provides fun provideUserProgressDao(db: SqlingoDatabase): UserProgressDao = db.userProgressDao()
    @Provides fun provideTrophyDao(db: SqlingoDatabase): TrophyDao = db.trophyDao()
}
