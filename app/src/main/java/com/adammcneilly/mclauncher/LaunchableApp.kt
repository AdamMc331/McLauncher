package com.adammcneilly.mclauncher

import android.graphics.drawable.Drawable

/**
 * Defines a user application that can be launched from our launcher application.
 *
 * @property[name] The user friendly display name for the application, like "Messages".
 * @property[packageName] The fully qualified package name of the application, used to launch
 * the app when the user clicks on an app.
 * @property[icon] The [Drawable] entity for the application's visual icon.
 */
data class LaunchableApp(
    val name: String,
    val packageName: String,
    val icon: Drawable,
)
