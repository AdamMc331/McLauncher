package com.adammcneilly.mclauncher.di

import com.adammcneilly.mclauncher.datetime.DateTimeProvider
import com.adammcneilly.mclauncher.usecases.GetInstalledLaunchableAppsUseCase
import com.adammcneilly.mclauncher.usecases.GetLaunchableAppsUseCase
import com.adammcneilly.mclauncher.usecases.LaunchAppUseCase
import com.adammcneilly.mclauncher.usecases.LaunchAppUseCaseImpl
import com.adammcneilly.mclauncher.datetime.SystemDateTimeProvider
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
    abstract fun bindsGetLaunchableAppsUseCase(
        impl: GetInstalledLaunchableAppsUseCase,
    ): GetLaunchableAppsUseCase

    @Singleton
    @Binds
    abstract fun bindsLaunchAppUseCase(
        impl: LaunchAppUseCaseImpl,
    ): LaunchAppUseCase

    @Singleton
    @Binds
    abstract fun bindsDateTimeProvider(
        impl: SystemDateTimeProvider,
    ): DateTimeProvider
}
