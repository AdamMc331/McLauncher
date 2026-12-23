package com.adammcneilly.mclauncher.previewutils

import android.content.ComponentName
import android.os.UserHandle
import androidx.compose.runtime.Composable
import androidx.compose.ui.platform.LocalContext
import com.adammcneilly.mclauncher.R
import com.adammcneilly.mclauncher.models.App
import com.adammcneilly.mclauncher.models.Profile

object PreviewUtils {
    fun previewUser(): UserHandle {
        return UserHandle.getUserHandleForUid(0)
    }

    fun previewProfile(
        type: Profile.Type = Profile.Type.Personal,
        paused: Boolean = false,
    ): Profile {
        return Profile(
            userHandle = previewUser(),
            type = type,
            paused = paused,
        )
    }

    @Composable
    fun previewApp(
        label: String = "Test App",
        user: UserHandle = previewUser(),
    ): App {
        val icon = LocalContext.current.resources.getDrawable(R.drawable.ic_launcher_background, null)

        return App(
            label = label,
            icon = icon,
            user = user,
            componentName = ComponentName("", ""),
        )
    }
}
