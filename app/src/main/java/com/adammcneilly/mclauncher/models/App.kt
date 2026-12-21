package com.adammcneilly.mclauncher.models

import android.content.pm.LauncherActivityInfo
import android.graphics.drawable.Drawable
import androidx.compose.material.icons.Icons
import androidx.compose.material.icons.filled.Lock
import androidx.compose.material.icons.filled.Work
import androidx.compose.ui.graphics.vector.ImageVector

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
    val profileType: Profile.Type,
) {
    constructor(
        profileType: Profile.Type,
        launcherApp: LauncherActivityInfo,
    ) : this(
        name = launcherApp.label.toString(),
        icon = launcherApp.getIcon(0),
        packageName = launcherApp.activityInfo.packageName,
        profileType = profileType,
    )

    val profileTypeIcon: ImageVector? = when (profileType) {
        Profile.Type.Personal -> null
        Profile.Type.Work -> Icons.Default.Work
        Profile.Type.Private -> Icons.Default.Lock
        Profile.Type.Clone -> null
    }
}
