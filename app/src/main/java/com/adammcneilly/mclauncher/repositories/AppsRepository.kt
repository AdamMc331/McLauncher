package com.adammcneilly.mclauncher.repositories

import android.content.Context
import android.content.pm.LauncherApps
import androidx.core.content.getSystemService
import com.adammcneilly.mclauncher.models.LauncherApp
import dagger.hilt.android.qualifiers.ApplicationContext
import kotlinx.coroutines.flow.MutableStateFlow
import kotlinx.coroutines.flow.StateFlow
import kotlinx.coroutines.flow.asStateFlow
import kotlinx.coroutines.flow.update
import javax.inject.Inject

interface AppsRepository {
    val apps: StateFlow<List<LauncherApp>>

    fun launchApp(
        app: LauncherApp,
    )
}

class AppsRepositoryImpl @Inject constructor(
    @ApplicationContext context: Context,
    private val profileRepository: ProfileRepository,
) : AppsRepository {
    private val selfPackageName = context.packageName
    private val launcherApps = requireNotNull(context.getSystemService<LauncherApps>())

    private val mutableApps = MutableStateFlow<List<LauncherApp>>(emptyList())
    override val apps = mutableApps.asStateFlow()

    init {
        fetchApps()
    }

    private fun fetchApps() {
        val apps = profileRepository.profiles.value.map { profile ->
            launcherApps
                .getActivityList(
                    null,
                    profile.userHandle,
                ).asSequence()
                .filter { launcherActivityInfo ->
                    launcherActivityInfo.activityInfo.packageName != selfPackageName
                }.map { installedApp ->
                    LauncherApp(installedApp)
                }.sortedBy { app ->
                    app.label
                }.toList()
        }

        mutableApps.update {
            apps.flatten()
        }
    }

    override fun launchApp(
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
