package com.adammcneilly.mclauncher.usecases

import android.content.Context
import android.content.Intent
import dagger.hilt.android.qualifiers.ApplicationContext
import javax.inject.Inject

interface LaunchAppUseCase {
    operator fun invoke(
        packageName: String,
    )
}

class LaunchAppUseCaseImpl @Inject constructor(
    @ApplicationContext private val context: Context,
) : LaunchAppUseCase {
    private val packageManager = context.packageManager

    override fun invoke(
        packageName: String,
    ) {
        val launchIntent = packageManager.getLaunchIntentForPackage(packageName) ?: return
        launchIntent.addFlags(Intent.FLAG_ACTIVITY_NEW_TASK)
        context.startActivity(launchIntent)
    }
}
