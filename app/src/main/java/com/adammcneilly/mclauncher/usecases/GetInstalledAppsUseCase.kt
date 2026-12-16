package com.adammcneilly.mclauncher.usecases

import android.content.Context
import android.content.Intent
import com.adammcneilly.mclauncher.models.App
import dagger.hilt.android.qualifiers.ApplicationContext
import javax.inject.Inject

/**
 * Get a list of [App] entities that will be rendered somewhere
 * in the launcher application.
 */
interface GetInstalledAppsUseCase {
    suspend operator fun invoke(): List<App>
}

class GetInstalledAppsUseCaseImpl @Inject constructor(
    @ApplicationContext context: Context,
) : GetInstalledAppsUseCase {
    private val packageManager = context.packageManager
    private val selfPackageName = context.packageName

    override suspend operator fun invoke(): List<App> {
        val installedApps = packageManager.queryIntentActivities(
            Intent(Intent.ACTION_MAIN, null)
                .addCategory(Intent.CATEGORY_LAUNCHER),
            0,
        )

        return installedApps
            .asSequence()
            .filter { installedApp ->
                installedApp.activityInfo.packageName != selfPackageName
            }.map { installedApp ->
                App(
                    name = installedApp.loadLabel(packageManager).toString(),
                    icon = installedApp.activityInfo.loadIcon(packageManager),
                    packageName = installedApp.activityInfo.packageName,
                )
            }.sortedBy { app ->
                app.name
            }.toList()
    }
}
