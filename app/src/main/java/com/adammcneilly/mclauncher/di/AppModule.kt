package com.adammcneilly.mclauncher.di

import com.adammcneilly.mclauncher.datetime.DateTimeProvider
import com.adammcneilly.mclauncher.datetime.SystemDateTimeProvider
import com.adammcneilly.mclauncher.repositories.AppRepository
import com.adammcneilly.mclauncher.repositories.AppRepositoryImpl
import com.adammcneilly.mclauncher.repositories.ProfileRepository
import com.adammcneilly.mclauncher.repositories.ProfileRepositoryImpl
import com.adammcneilly.mclauncher.repositories.StatusBarRepository
import com.adammcneilly.mclauncher.repositories.StatusBarRepositoryImpl
import dagger.Binds
import dagger.Module
import dagger.hilt.InstallIn
import dagger.hilt.components.SingletonComponent
import javax.inject.Singleton

/**
 * Defines all of the dependency injection bindings for the launcher application.
 */
@Module
@InstallIn(SingletonComponent::class)
abstract class AppModule {
    @Singleton
    @Binds
    abstract fun bindsDateTimeProvider(
        impl: SystemDateTimeProvider,
    ): DateTimeProvider

    @Singleton
    @Binds
    abstract fun bindsProfileRepository(
        impl: ProfileRepositoryImpl,
    ): ProfileRepository

    @Singleton
    @Binds
    abstract fun bindsAppRepository(
        impl: AppRepositoryImpl,
    ): AppRepository

    @Singleton
    @Binds
    abstract fun bindsStatusBarRepository(
        impl: StatusBarRepositoryImpl,
    ): StatusBarRepository
}
