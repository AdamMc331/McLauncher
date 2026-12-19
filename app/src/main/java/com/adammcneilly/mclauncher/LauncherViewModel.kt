package com.adammcneilly.mclauncher

import androidx.lifecycle.ViewModel
import androidx.lifecycle.viewModelScope
import com.adammcneilly.mclauncher.datetime.DateTimeProvider
import com.adammcneilly.mclauncher.models.App
import com.adammcneilly.mclauncher.models.UserProfileType
import com.adammcneilly.mclauncher.usecases.GetInstalledAppsUseCase
import com.adammcneilly.mclauncher.usecases.LaunchAppUseCase
import dagger.hilt.android.lifecycle.HiltViewModel
import kotlinx.coroutines.Dispatchers
import kotlinx.coroutines.flow.MutableStateFlow
import kotlinx.coroutines.flow.StateFlow
import kotlinx.coroutines.flow.asStateFlow
import kotlinx.coroutines.launch
import kotlinx.coroutines.withContext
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
    ) : ViewModel() {
        private val mutableApps = MutableStateFlow<Map<UserProfileType, List<App>>>(emptyMap())
        val apps: StateFlow<Map<UserProfileType, List<App>>> = mutableApps.asStateFlow()

        init {
            refreshApps()
        }

        fun refreshApps() {
            viewModelScope.launch {
                withContext(Dispatchers.IO) {
                    mutableApps.value = getInstalledAppsUseCase.invoke()
                }
            }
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
