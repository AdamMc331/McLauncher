package com.adammcneilly.mclauncher.components

import androidx.compose.foundation.layout.Column
import androidx.compose.foundation.layout.statusBarsPadding
import androidx.compose.foundation.pager.HorizontalPager
import androidx.compose.foundation.pager.rememberPagerState
import androidx.compose.material3.Surface
import androidx.compose.runtime.Composable
import androidx.compose.runtime.derivedStateOf
import androidx.compose.runtime.remember
import androidx.compose.runtime.rememberCoroutineScope
import androidx.compose.ui.Modifier
import androidx.compose.ui.tooling.preview.PreviewLightDark
import com.adammcneilly.mclauncher.models.App
import com.adammcneilly.mclauncher.models.Profile
import com.adammcneilly.mclauncher.previewutils.PreviewUtils
import com.adammcneilly.mclauncher.theme.McLauncherTheme
import kotlinx.coroutines.launch

@Composable
fun AppDrawer(
    profiles: List<Profile>,
    apps: List<App>,
    onAppClick: (App) -> Unit,
    modifier: Modifier = Modifier,
) {
    val scope = rememberCoroutineScope()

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
                val apps = apps.filter { launcherApp ->
                    launcherApp.user == profile.userHandle
                }

                AppGrid(
                    apps = apps,
                    profileType = profile.type,
                    onAppClick = onAppClick,
                )
            }
        }
    }
}

@Composable
@PreviewLightDark
fun AppDrawerSingleAccountPreview() {
    val apps = List(10) { index ->
        PreviewUtils.previewApp(
            label = "App $index",
        )
    }

    McLauncherTheme {
        AppDrawer(
            profiles = listOf(
                PreviewUtils.previewProfile(),
            ),
            apps = apps,
            onAppClick = {},
        )
    }
}

@Composable
@PreviewLightDark
fun AppDrawerMultipleAccountPreview() {
    val apps = List(10) { index ->
        PreviewUtils.previewApp(
            label = "App $index",
        )
    }

    McLauncherTheme {
        AppDrawer(
            profiles = listOf(
                PreviewUtils.previewProfile(Profile.Type.Personal),
                PreviewUtils.previewProfile(Profile.Type.Work),
            ),
            apps = apps,
            onAppClick = {},
        )
    }
}
