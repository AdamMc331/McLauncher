package com.adammcneilly.mclauncher

import androidx.lifecycle.ViewModel
import com.adammcneilly.mclauncher.datetime.DateTimeProvider
import com.adammcneilly.mclauncher.displaymodels.AppDisplayModel
import com.adammcneilly.mclauncher.displaymodels.ProfileDisplayModel
import com.adammcneilly.mclauncher.repositories.AppsRepository
import com.adammcneilly.mclauncher.repositories.ProfileRepository
import com.adammcneilly.mclauncher.usecases.LaunchAppUseCase
import dagger.hilt.android.lifecycle.HiltViewModel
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
        private val profileRepository: ProfileRepository,
        private val launchAppUseCase: LaunchAppUseCase,
        private val dateTimeProvider: DateTimeProvider,
        appsRepository: AppsRepository,
    ) : ViewModel() {
        val apps = appsRepository.apps.map { apps ->
            apps.map(::AppDisplayModel)
        }

        fun launchApp(
            app: AppDisplayModel,
        ) {
            launchAppUseCase.invoke(app.packageName)
        }

        fun pauseProfile(
            profile: ProfileDisplayModel,
            paused: Boolean,
        ) {
            profileRepository.pauseProfile(
                serialNumber = profile.serialNumber,
                pause = paused,
            )
        }

        fun getCurrentTime(): LocalDateTime {
            return dateTimeProvider.now()
        }
    }
