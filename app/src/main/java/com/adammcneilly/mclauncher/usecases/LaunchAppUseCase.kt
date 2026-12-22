package com.adammcneilly.mclauncher.usecases

import android.content.Context
import android.content.pm.LauncherApps
import androidx.core.content.getSystemService
import com.adammcneilly.mclauncher.models.LauncherApp
import dagger.hilt.android.qualifiers.ApplicationContext
import javax.inject.Inject

interface LaunchAppUseCase {
    operator fun invoke(
        app: LauncherApp,
    )
}

class LaunchAppUseCaseImpl @Inject constructor(
    @ApplicationContext context: Context,
) : LaunchAppUseCase {
    private val launcherApps = requireNotNull(context.getSystemService<LauncherApps>())

    override fun invoke(
        app: LauncherApp,
    ) {
        launcherApps.startMainActivity(
            app.componentName,
            app.user,
            null,
            null,
        )
    }
}
