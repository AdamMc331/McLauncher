package com.adammcneilly.mclauncher.models

import android.content.pm.LauncherActivityInfo

data class LauncherApp(
    private val launcherActivityInfo: LauncherActivityInfo,
) {
    val label = launcherActivityInfo.label.toString()

    val icon = launcherActivityInfo.getIcon(0)

    val user = launcherActivityInfo.user

    val componentName = launcherActivityInfo.componentName
}
