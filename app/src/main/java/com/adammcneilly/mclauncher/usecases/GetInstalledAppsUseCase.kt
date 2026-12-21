package com.adammcneilly.mclauncher.usecases

import android.content.Context
import android.content.pm.LauncherApps
import com.adammcneilly.mclauncher.models.App
import com.adammcneilly.mclauncher.models.Profile
import dagger.hilt.android.qualifiers.ApplicationContext
import javax.inject.Inject

interface GetInstalledAppsUseCase {
    suspend operator fun invoke(
        profile: Profile,
    ): List<App>
}

class GetInstalledAppsUseCaseImpl @Inject constructor(
    @ApplicationContext context: Context,
) : GetInstalledAppsUseCase {
    private val selfPackageName = context.packageName
    private val launcherApps = context.getSystemService(Context.LAUNCHER_APPS_SERVICE) as LauncherApps

    override suspend operator fun invoke(
        profile: Profile,
    ): List<App> {
        return launcherApps
            .getActivityList(
                null,
                profile.userHandle,
            ).asSequence()
            .filter { launcherActivityInfo ->
                launcherActivityInfo.activityInfo.packageName != selfPackageName
            }.map { installedApp ->
                App(
                    profileType = profile.type,
                    launcherApp = installedApp,
                )
            }.sortedBy { app ->
                app.name
            }.toList()
    }
}
