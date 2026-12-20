package com.adammcneilly.mclauncher.usecases

import android.content.Context
import android.content.pm.LauncherApps
import android.os.UserHandle
import com.adammcneilly.mclauncher.models.App
import com.adammcneilly.mclauncher.models.UserProfileType
import dagger.hilt.android.qualifiers.ApplicationContext
import javax.inject.Inject

/**
 * Get a map of [App] entities to a [UserProfileType] that are installed on the app.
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
            getAppsForUserHandle(userHandle)
        }
    }

    private fun getAppsForUserHandle(
        userHandle: UserHandle,
    ): Pair<UserProfileType, List<App>> {
        val userInfo = launcherApps.getLauncherUserInfo(userHandle)
        val profileType = UserProfileType.fromLauncherUserInfo(userInfo)

        return profileType to launcherApps
            .getActivityList(
                null,
                userHandle,
            ).asSequence()
            .filter { launcherActivityInfo ->
                launcherActivityInfo.activityInfo.packageName != selfPackageName
            }.map { installedApp ->
                App(
                    profileType = profileType,
                    launcherApp = installedApp,
                )
            }.sortedBy { app ->
                app.name
            }.toList()
    }
}
