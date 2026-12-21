package com.adammcneilly.mclauncher.displaymodels

import android.graphics.drawable.Drawable
import androidx.compose.material.icons.Icons
import androidx.compose.material.icons.filled.Lock
import androidx.compose.material.icons.filled.Work
import androidx.compose.ui.graphics.vector.ImageVector
import com.adammcneilly.mclauncher.models.App
import com.adammcneilly.mclauncher.models.Profile

data class AppDisplayModel(
    val name: String,
    val packageName: String,
    val icon: Drawable,
    val profileTypeIcon: ImageVector?,
    val profile: ProfileDisplayModel,
) {
    constructor(app: App) : this(
        name = app.name,
        packageName = app.packageName,
        icon = app.icon,
        profileTypeIcon = when (app.profile.type) {
            Profile.Type.Personal -> null
            Profile.Type.Work -> Icons.Default.Work
            Profile.Type.Private -> Icons.Default.Lock
            Profile.Type.Clone -> null
        },
        profile = ProfileDisplayModel(app.profile),
    )
}
