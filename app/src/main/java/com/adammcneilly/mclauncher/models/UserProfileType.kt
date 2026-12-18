package com.adammcneilly.mclauncher.models

import android.content.pm.LauncherUserInfo
import android.os.Build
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
            if (Build.VERSION.SDK_INT < Build.VERSION_CODES.VANILLA_ICE_CREAM) {
                return Personal
            }

            return when (info?.userType) {
                UserManager.USER_TYPE_PROFILE_MANAGED -> Work
                UserManager.USER_TYPE_PROFILE_CLONE -> Clone
                UserManager.USER_TYPE_PROFILE_PRIVATE -> Private
                else -> Personal
            }
        }
    }
}
