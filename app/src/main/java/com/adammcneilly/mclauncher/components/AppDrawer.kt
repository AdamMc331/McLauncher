package com.adammcneilly.mclauncher.components

import android.content.ComponentName
import android.os.UserHandle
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
import androidx.compose.ui.platform.LocalContext
import androidx.compose.ui.tooling.preview.PreviewLightDark
import com.adammcneilly.mclauncher.R
import com.adammcneilly.mclauncher.models.LauncherApp
import com.adammcneilly.mclauncher.models.Profile
import com.adammcneilly.mclauncher.theme.McLauncherTheme
import kotlinx.coroutines.launch

@Composable
fun AppDrawer(
    profiles: List<Profile>,
    apps: List<LauncherApp>,
    onAppClick: (LauncherApp) -> Unit,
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
                    onAppClick = onAppClick,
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
        LauncherApp(
            label = "App $index",
            icon = icon,
            user = UserHandle.getUserHandleForUid(0),
            componentName = ComponentName("", ""),
        )
    }

    McLauncherTheme {
        AppDrawer(
            profiles = listOf(
                Profile(
                    userHandle = UserHandle.getUserHandleForUid(0),
                    type = Profile.Type.Personal,
                    paused = false,
                ),
            ),
            apps = apps,
            onAppClick = {},
        )
    }
}

@Composable
@PreviewLightDark
fun AppDrawerMultipleAccountPreview() {
    val icon = LocalContext.current.resources.getDrawable(R.drawable.ic_launcher_background, null)

    val personalApps = List(10) { index ->
        LauncherApp(
            label = "App $index",
            icon = icon,
            user = UserHandle.getUserHandleForUid(0),
            componentName = ComponentName("", ""),
        )
    }

    val workApps = List(10) { index ->
        LauncherApp(
            label = "App $index",
            icon = icon,
            user = UserHandle.getUserHandleForUid(10),
            componentName = ComponentName("", ""),
        )
    }

    val apps = personalApps + workApps

    McLauncherTheme {
        AppDrawer(
            profiles = listOf(
                Profile(
                    userHandle = UserHandle.getUserHandleForUid(0),
                    type = Profile.Type.Personal,
                    paused = false,
                ),
                Profile(
                    userHandle = UserHandle.getUserHandleForUid(10),
                    type = Profile.Type.Work,
                    paused = false,
                ),
            ),
            apps = apps,
            onAppClick = {},
        )
    }
}
