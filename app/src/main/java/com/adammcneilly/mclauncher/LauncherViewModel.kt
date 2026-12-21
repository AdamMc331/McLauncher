package com.adammcneilly.mclauncher

import androidx.lifecycle.ViewModel
import com.adammcneilly.mclauncher.datetime.DateTimeProvider
import com.adammcneilly.mclauncher.models.App
import com.adammcneilly.mclauncher.models.Profile
import com.adammcneilly.mclauncher.usecases.GetInstalledAppsUseCase
import com.adammcneilly.mclauncher.usecases.LaunchAppUseCase
import dagger.hilt.android.lifecycle.HiltViewModel
import kotlinx.coroutines.flow.Flow
import kotlinx.coroutines.flow.map
import java.time.LocalDateTime
import javax.inject.Inject

/**
 * This is the main state management container for the launcher.
 *
 * All injected use cases will be used to fetch or launch applications on device,
 * exposing public functions that our [MainActivity] will facilitate.
 */
@HiltViewModel
class LauncherViewModel
    @Inject
    constructor(
        private val getInstalledAppsUseCase: GetInstalledAppsUseCase,
        private val launchAppUseCase: LaunchAppUseCase,
        private val dateTimeProvider: DateTimeProvider,
        private val profileManager: ProfileManager,
    ) : ViewModel() {
        val appsByProfile: Flow<Map<Profile, List<App>>> = profileManager.profiles.map { profiles ->
            profiles.associateWith { profile -> getInstalledAppsUseCase.invoke(profile) }
        }

        fun launchApp(
            app: App,
        ) {
            launchAppUseCase.invoke(app)
        }

        fun getCurrentTime(): LocalDateTime {
            return dateTimeProvider.now()
        }
    }
