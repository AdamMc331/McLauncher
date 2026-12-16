package com.adammcneilly.mclauncher.usecases

import android.content.Context
import android.content.Intent
import com.adammcneilly.mclauncher.models.App
import dagger.hilt.android.qualifiers.ApplicationContext
import javax.inject.Inject

interface LaunchAppUseCase {
    operator fun invoke(
        app: App,
    )
}

class LaunchAppUseCaseImpl @Inject constructor(
    @ApplicationContext private val context: Context,
) : LaunchAppUseCase {
    private val packageManager = context.packageManager

    override fun invoke(
        app: App,
    ) {
        val launchIntent = packageManager.getLaunchIntentForPackage(app.packageName) ?: return
        launchIntent.addFlags(Intent.FLAG_ACTIVITY_NEW_TASK)
        context.startActivity(launchIntent)
    }
}
