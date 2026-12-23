package com.adammcneilly.mclauncher.models

import android.content.pm.LauncherUserInfo
import android.os.UserHandle
import android.os.UserManager
import androidx.compose.material.icons.Icons
import androidx.compose.material.icons.filled.Lock
import androidx.compose.material.icons.filled.Work
import androidx.compose.ui.graphics.vector.ImageVector

data class Profile(
    val userHandle: UserHandle,
    val type: Type,
    val paused: Boolean,
) {
    enum class Type {
        Personal,
        Work,
        Private,
        Clone,
        ;

        val icon: ImageVector?
            get() = when (this) {
                Personal -> null
                Work -> Icons.Default.Work
                Private -> Icons.Default.Lock
                Clone -> null
            }

        companion object {
            fun fromLauncherUserInfo(
                info: LauncherUserInfo?,
            ): Type {
                return when (info?.userType) {
                    UserManager.USER_TYPE_PROFILE_MANAGED -> Work
                    UserManager.USER_TYPE_PROFILE_CLONE -> Clone
                    UserManager.USER_TYPE_PROFILE_PRIVATE -> Private
                    else -> Personal
                }
            }
        }
    }
}
