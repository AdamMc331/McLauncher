package com.adammcneilly.mclauncher.components

import androidx.compose.foundation.layout.Column
import androidx.compose.foundation.layout.statusBarsPadding
import androidx.compose.foundation.pager.HorizontalPager
import androidx.compose.foundation.pager.rememberPagerState
import androidx.compose.material.icons.Icons
import androidx.compose.material.icons.filled.Work
import androidx.compose.material3.Surface
import androidx.compose.runtime.Composable
import androidx.compose.runtime.derivedStateOf
import androidx.compose.runtime.remember
import androidx.compose.runtime.rememberCoroutineScope
import androidx.compose.ui.Modifier
import androidx.compose.ui.platform.LocalContext
import androidx.compose.ui.tooling.preview.PreviewLightDark
import com.adammcneilly.mclauncher.R
import com.adammcneilly.mclauncher.displaymodels.AppDisplayModel
import com.adammcneilly.mclauncher.displaymodels.ProfileDisplayModel
import com.adammcneilly.mclauncher.models.Profile
import com.adammcneilly.mclauncher.theme.McLauncherTheme
import kotlinx.coroutines.launch

@Composable
fun AppDrawer(
    apps: List<AppDisplayModel>,
    onAppClick: (AppDisplayModel) -> Unit,
    onPauseChanged: (ProfileDisplayModel, Boolean) -> Unit,
    modifier: Modifier = Modifier,
) {
    val scope = rememberCoroutineScope()

    val profiles = apps.map(AppDisplayModel::profile).distinct()

    val profilePagerState = rememberPagerState {
        profiles.size
    }

    val selectedTabIndex = remember {
        derivedStateOf {
            profilePagerState.currentPage
        }
    }

    Surface(
        modifier = modifier,
    ) {
        Column(
            modifier = Modifier
                .statusBarsPadding(),
        ) {
            if (profiles.size > 1) {
                ProfileTypeTabRow(
                    profiles = profiles,
                    selectedTabIndex = selectedTabIndex.value,
                    onTabClick = { index ->
                        scope.launch {
                            profilePagerState.animateScrollToPage(index)
                        }
                    },
                )
            }

            HorizontalPager(
                state = profilePagerState,
            ) { page ->
                val profile = profiles[page]

                val apps = apps.filter { app ->
                    app.profile == profile
                }

                AppGrid(
                    profile = profile,
                    apps = apps,
                    onAppClick = onAppClick,
                    onPauseChanged = onPauseChanged,
                )
            }
        }
    }
}

@Composable
@PreviewLightDark
fun AppDrawerSingleAccountPreview() {
    val icon = LocalContext.current.resources.getDrawable(R.drawable.ic_launcher_background, null)

    val apps = List(10) { index ->
        AppDisplayModel(
            name = "App $index",
            packageName = "test.package.$index",
            icon = icon,
            profileTypeIcon = null,
            ProfileDisplayModel(
                name = Profile.Type.Personal.name,
                paused = false,
                serialNumber = 0L,
            ),
        )
    }

    McLauncherTheme {
        AppDrawer(
            apps = apps,
            onAppClick = {},
            onPauseChanged = { _, _ -> },
        )
    }
}

@Composable
@PreviewLightDark
fun AppDrawerMultipleAccountPreview() {
    val icon = LocalContext.current.resources.getDrawable(R.drawable.ic_launcher_background, null)

    val personalApps = List(10) { index ->
        AppDisplayModel(
            name = "App $index",
            packageName = "test.package.$index",
            icon = icon,
            profileTypeIcon = null,
            ProfileDisplayModel(
                name = Profile.Type.Personal.name,
                paused = false,
                serialNumber = 0L,
            ),
        )
    }

    val workApps = List(10) { index ->
        AppDisplayModel(
            name = "App $index",
            packageName = "test.package.$index",
            icon = icon,
            profileTypeIcon = Icons.Default.Work,
            ProfileDisplayModel(
                name = Profile.Type.Work.name,
                paused = false,
                serialNumber = 0L,
            ),
        )
    }

    val apps = personalApps + workApps

    McLauncherTheme {
        AppDrawer(
            apps = apps,
            onAppClick = {},
            onPauseChanged = { _, _ -> },
        )
    }
}
