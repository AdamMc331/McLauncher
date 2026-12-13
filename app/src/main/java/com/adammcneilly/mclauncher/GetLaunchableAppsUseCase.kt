package com.adammcneilly.mclauncher

/**
 * Get a list of [LaunchableApp] entities that will be rendered somewhere
 * in the launcher application.
 */
interface GetLaunchableAppsUseCase {
    suspend operator fun invoke(): List<LaunchableApp>
}
