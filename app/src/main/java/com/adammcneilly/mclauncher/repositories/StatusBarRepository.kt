package com.adammcneilly.mclauncher.repositories

import android.content.Context
import androidx.core.content.getSystemService
import dagger.hilt.android.qualifiers.ApplicationContext
import javax.inject.Inject

interface StatusBarRepository {
    fun openNotificationPanel()
}

class StatusBarRepositoryImpl @Inject constructor(
    @ApplicationContext context: Context,
) : StatusBarRepository {
    private val statusBarService = context.getSystemService("statusbar")
    private val statusBarManager = Class.forName("android.app.StatusBarManager")

    override fun openNotificationPanel() {
        val method = statusBarManager.getMethod("expandNotificationsPanel")
        method.invoke(statusBarService)
    }
}
