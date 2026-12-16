package com.adammcneilly.mclauncher

import com.adammcneilly.mclauncher.models.App

/**
 * Get a list of [com.adammcneilly.mclauncher.models.App] entities that will be rendered somewhere
 * in the launcher application.
 */
interface GetLaunchableAppsUseCase {
    suspend operator fun invoke(): List<App>
}
