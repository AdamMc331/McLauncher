package com.adammcneilly.mclauncher.models

import android.content.pm.LauncherUserInfo
import android.os.UserManager

enum class UserProfileType {
    Personal,
    Work,
    Private,
    Clone,
    ;

    companion object {
        fun fromLauncherUserInfo(
            info: LauncherUserInfo?,
        ): UserProfileType {
            return when (info?.userType) {
                UserManager.USER_TYPE_PROFILE_MANAGED -> Work
                UserManager.USER_TYPE_PROFILE_CLONE -> Clone
                UserManager.USER_TYPE_PROFILE_PRIVATE -> Private
                else -> Personal
            }
        }
    }
}
