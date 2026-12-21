package com.adammcneilly.mclauncher.models

import android.content.pm.LauncherActivityInfo
import android.graphics.drawable.Drawable

/**
 * Defines a user application that can be launched from our launcher application.
 *
 * @property[name] The user friendly display name for the application, like "Messages".
 * @property[packageName] The fully qualified package name of the application, used to launch
 * the app when the user clicks on an app.
 * @property[icon] The [Drawable] entity for the application's visual icon.
 */
data class App(
    val name: String,
    val packageName: String,
    val icon: Drawable,
    val profile: Profile,
) {
    constructor(
        profile: Profile,
        launcherApp: LauncherActivityInfo,
    ) : this(
        name = launcherApp.label.toString(),
        icon = launcherApp.getIcon(0),
        packageName = launcherApp.activityInfo.packageName,
        profile = profile,
    )
}
