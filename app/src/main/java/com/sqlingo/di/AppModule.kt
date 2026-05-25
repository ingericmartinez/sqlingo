package com.sqlingo.di

import com.sqlingo.data.repository.LessonRepositoryImpl
import com.sqlingo.data.repository.PlaygroundRepositoryImpl
import com.sqlingo.data.repository.UserProfileRepositoryImpl
import com.sqlingo.domain.repository.LessonRepository
import com.sqlingo.domain.repository.PlaygroundRepository
import com.sqlingo.domain.repository.UserProfileRepository
import dagger.Binds
import dagger.Module
import dagger.hilt.InstallIn
import dagger.hilt.components.SingletonComponent
import javax.inject.Singleton

@Module
@InstallIn(SingletonComponent::class)
abstract class AppModule {

    @Binds @Singleton
    abstract fun bindLessonRepository(impl: LessonRepositoryImpl): LessonRepository

    @Binds @Singleton
    abstract fun bindUserProfileRepository(impl: UserProfileRepositoryImpl): UserProfileRepository

    @Binds @Singleton
    abstract fun bindPlaygroundRepository(impl: PlaygroundRepositoryImpl): PlaygroundRepository
}
