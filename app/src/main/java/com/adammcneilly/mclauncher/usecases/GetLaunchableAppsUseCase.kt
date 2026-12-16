package com.adammcneilly.mclauncher.usecases

import com.adammcneilly.mclauncher.models.App

/**
 * Get a list of [App] entities that will be rendered somewhere
 * in the launcher application.
 */
interface GetLaunchableAppsUseCase {
    suspend operator fun invoke(): List<App>
}
