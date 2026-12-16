package com.adammcneilly.mclauncher

import android.content.Context
import android.content.Intent
import com.adammcneilly.mclauncher.models.App
import dagger.hilt.android.qualifiers.ApplicationContext
import javax.inject.Inject

/**
 * This implementation of [GetLaunchableAppsUseCase] pulls all [com.adammcneilly.mclauncher.models.App]
 * entities that are installed on the user's device, queried via the supplied [context].
 */
class GetInstalledLaunchableAppsUseCase
    @Inject
    constructor(
        @ApplicationContext context: Context,
    ) : GetLaunchableAppsUseCase {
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
