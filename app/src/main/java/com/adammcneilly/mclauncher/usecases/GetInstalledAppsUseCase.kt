package com.adammcneilly.mclauncher.usecases

import android.content.Context
import android.content.pm.LauncherApps
import android.os.Build
import android.os.UserHandle
import com.adammcneilly.mclauncher.models.App
import com.adammcneilly.mclauncher.models.UserProfileType
import dagger.hilt.android.qualifiers.ApplicationContext
import javax.inject.Inject

/**
 * Get a list of [App] entities that will be rendered somewhere
 * in the launcher application.
 */
interface GetInstalledAppsUseCase {
    suspend operator fun invoke(): Map<UserProfileType, List<App>>
}

class GetInstalledAppsUseCaseImpl @Inject constructor(
    @ApplicationContext context: Context,
) : GetInstalledAppsUseCase {
    private val selfPackageName = context.packageName
    private val launcherApps = context.getSystemService(Context.LAUNCHER_APPS_SERVICE) as LauncherApps

    override suspend operator fun invoke(): Map<UserProfileType, List<App>> {
        val profiles = launcherApps.profiles

        return profiles.associate { userHandle ->
            val profileType = if (Build.VERSION.SDK_INT >= Build.VERSION_CODES.VANILLA_ICE_CREAM) {
                val userInfo = launcherApps.getLauncherUserInfo(userHandle)
                UserProfileType.fromLauncherUserInfo(userInfo)
            } else {
                UserProfileType.Personal
            }

            profileType to getAppsForUserHandle(userHandle)
        }
    }

    private fun getAppsForUserHandle(
        userHandle: UserHandle,
    ): List<App> {
        return launcherApps
            .getActivityList(
                null,
                userHandle,
            ).asSequence()
            .filter { launcherActivityInfo ->
                launcherActivityInfo.activityInfo.packageName != selfPackageName
            }.map { installedApp ->
                App(installedApp)
            }.sortedBy { app ->
                app.name
            }.toList()
    }
}
