package com.adammcneilly.mclauncher

import androidx.lifecycle.ViewModel
import com.adammcneilly.mclauncher.datetime.DateTimeProvider
import com.adammcneilly.mclauncher.models.LauncherApp
import com.adammcneilly.mclauncher.repositories.AppsRepository
import com.adammcneilly.mclauncher.repositories.ProfileRepository
import com.adammcneilly.mclauncher.usecases.LaunchAppUseCase
import dagger.hilt.android.lifecycle.HiltViewModel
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
        private val launchAppUseCase: LaunchAppUseCase,
        private val dateTimeProvider: DateTimeProvider,
        appsRepository: AppsRepository,
        profileRepository: ProfileRepository,
    ) : ViewModel() {
        val profiles = profileRepository.profiles
        val apps = appsRepository.apps

        fun launchApp(
            app: LauncherApp,
        ) {
            launchAppUseCase.invoke(app)
        }

        fun getCurrentTime(): LocalDateTime {
            return dateTimeProvider.now()
        }
    }
