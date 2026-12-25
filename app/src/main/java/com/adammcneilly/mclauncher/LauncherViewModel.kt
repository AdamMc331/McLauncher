package com.adammcneilly.mclauncher

import androidx.lifecycle.ViewModel
import com.adammcneilly.mclauncher.datetime.DateTimeProvider
import com.adammcneilly.mclauncher.models.App
import com.adammcneilly.mclauncher.repositories.AppRepository
import com.adammcneilly.mclauncher.repositories.ProfileRepository
import dagger.hilt.android.lifecycle.HiltViewModel
import kotlinx.coroutines.flow.MutableStateFlow
import kotlinx.coroutines.flow.asStateFlow
import kotlinx.coroutines.flow.update
import java.time.LocalDateTime
import javax.inject.Inject

data class LauncherUiState(
    val searching: Boolean = false,
    val searchQuery: String = "",
)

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
        private val dateTimeProvider: DateTimeProvider,
        private val appRepository: AppRepository,
        profileRepository: ProfileRepository,
    ) : ViewModel() {
        private val mutableState = MutableStateFlow(LauncherUiState())
        val state = mutableState.asStateFlow()
        val profiles = profileRepository.profiles
        val apps = appRepository.apps

        fun launchApp(
            app: App,
        ) {
            appRepository.launchApp(app)
        }

        fun getCurrentTime(): LocalDateTime {
            return dateTimeProvider.now()
        }

        fun onSwipeUp() {
            mutableState.update { currentState ->
                currentState.copy(
                    searching = true,
                )
            }
        }

        fun onSwipeDown() {
            mutableState.update { currentState ->
                currentState.copy(
                    searching = false,
                    searchQuery = "",
                )
            }
        }

        fun onSearchQueryChanged(
            query: String,
        ) {
            mutableState.update { currentState ->
                currentState.copy(
                    searchQuery = query,
                )
            }
        }
    }
