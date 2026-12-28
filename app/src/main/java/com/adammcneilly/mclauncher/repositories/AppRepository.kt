package com.adammcneilly.mclauncher.repositories

import android.content.Context
import android.content.pm.LauncherApps
import androidx.core.content.getSystemService
import com.adammcneilly.mclauncher.models.App
import dagger.hilt.android.qualifiers.ApplicationContext
import kotlinx.coroutines.flow.Flow
import kotlinx.coroutines.flow.MutableStateFlow
import kotlinx.coroutines.flow.StateFlow
import kotlinx.coroutines.flow.asStateFlow
import kotlinx.coroutines.flow.filter
import kotlinx.coroutines.flow.flowOf
import kotlinx.coroutines.flow.map
import kotlinx.coroutines.flow.update
import javax.inject.Inject

interface AppRepository {
    val apps: StateFlow<List<App>>

    fun launchApp(
        app: App,
    )

    fun filterApps(
        nameQuery: String,
    ): Flow<List<App>>
}

class AppRepositoryImpl @Inject constructor(
    @ApplicationContext context: Context,
    private val profileRepository: ProfileRepository,
) : AppRepository {
    private val selfPackageName = context.packageName
    private val launcherApps = requireNotNull(context.getSystemService<LauncherApps>())

    private val mutableApps = MutableStateFlow<List<App>>(emptyList())
    override val apps = mutableApps.asStateFlow()

    init {
        fetchApps()
    }

    private fun fetchApps() {
        val apps = profileRepository.profiles.value.map { profile ->
            launcherApps
                .getActivityList(
                    // packageName =
                    null,
                    // user =
                    profile.userHandle,
                ).asSequence()
                .filter { launcherActivityInfo ->
                    launcherActivityInfo.activityInfo.packageName != selfPackageName
                }.map { installedApp ->
                    App(installedApp)
                }.sortedBy { app ->
                    app.label
                }.toList()
        }

        mutableApps.update {
            apps.flatten()
        }
    }

    override fun launchApp(
        app: App,
    ) {
        launcherApps.startMainActivity(
            app.componentName,
            app.user,
            null,
            null,
        )
    }

    override fun filterApps(
        nameQuery: String,
    ): Flow<List<App>> {
        return if (nameQuery.isBlank()) {
            flowOf(emptyList())
        } else {
            apps.map { apps ->
                apps.filter { app ->
                    app.label.contains(nameQuery, ignoreCase = true)
                }
            }
        }
    }
}
