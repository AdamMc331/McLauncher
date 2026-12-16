package com.adammcneilly.mclauncher

import android.graphics.drawable.Drawable
import androidx.compose.runtime.Composable
import androidx.compose.runtime.remember
import androidx.compose.ui.graphics.ImageBitmap
import androidx.compose.ui.graphics.asImageBitmap
import androidx.core.graphics.drawable.toBitmap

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
) {
    @Composable
    fun rememberBitmap(
        sizePx: Int,
    ): ImageBitmap =
        remember(packageName) {
            icon
                .toBitmap(
                    width = sizePx,
                    height = sizePx,
                ).asImageBitmap()
        }
}
