package com.adammcneilly.mclauncher

import androidx.lifecycle.ViewModel
import androidx.lifecycle.viewModelScope
import com.adammcneilly.mclauncher.datetime.DateTimeProvider
import com.adammcneilly.mclauncher.models.App
import com.adammcneilly.mclauncher.repositories.AppRepository
import com.adammcneilly.mclauncher.repositories.ProfileRepository
import com.adammcneilly.mclauncher.repositories.StatusBarRepository
import dagger.hilt.android.lifecycle.HiltViewModel
import kotlinx.coroutines.flow.MutableStateFlow
import kotlinx.coroutines.flow.asStateFlow
import kotlinx.coroutines.flow.debounce
import kotlinx.coroutines.flow.flatMapLatest
import kotlinx.coroutines.flow.map
import kotlinx.coroutines.flow.update
import kotlinx.coroutines.launch
import java.time.LocalDateTime
import javax.inject.Inject
import kotlin.time.Duration.Companion.milliseconds

data class LauncherUiState(
    val searching: Boolean = false,
    val searchQuery: String = "",
    val apps: List<App> = emptyList(),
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
        private val statusBarRepository: StatusBarRepository,
        profileRepository: ProfileRepository,
    ) : ViewModel() {
        private val mutableState = MutableStateFlow(LauncherUiState())
        val state = mutableState.asStateFlow()
        val profiles = profileRepository.profiles
        val apps = appRepository.apps

        init {
            observeSearchQuery()
        }

        private fun observeSearchQuery() {
            viewModelScope.launch {
                state
                    .map { state ->
                        state.searchQuery
                    }.debounce(300.milliseconds)
                    .flatMapLatest { searchQuery ->
                        appRepository.filterApps(searchQuery)
                    }.collect { apps ->
                        mutableState.update { currentState ->
                            currentState.copy(
                                apps = apps,
                            )
                        }
                    }
            }
        }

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
            if (state.value.searching) {
                mutableState.update { currentState ->
                    currentState.copy(
                        searching = false,
                        searchQuery = "",
                    )
                }
            } else {
                statusBarRepository.openNotificationPanel()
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
