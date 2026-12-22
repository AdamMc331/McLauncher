package com.adammcneilly.mclauncher.models

import android.content.pm.LauncherUserInfo
import android.os.UserHandle
import android.os.UserManager

data class Profile(
    val userHandle: UserHandle,
    val type: Type,
    val paused: Boolean,
    val serialNumber: Long,
) {
    enum class Type {
        Personal,
        Work,
        Private,
        Clone,
        ;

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
