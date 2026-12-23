package com.adammcneilly.mclauncher.models

import android.content.ComponentName
import android.content.pm.LauncherActivityInfo
import android.graphics.drawable.Drawable
import android.os.UserHandle

data class App(
    val label: String,
    val icon: Drawable,
    val user: UserHandle,
    val componentName: ComponentName,
) {
    constructor(
        launcherActivityInfo: LauncherActivityInfo,
    ) : this(
        label = launcherActivityInfo.label.toString(),
        icon = launcherActivityInfo.getIcon(0),
        user = launcherActivityInfo.user,
        componentName = launcherActivityInfo.componentName,
    )
}
