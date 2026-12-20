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
import androidx.compose.ui.platform.LocalContext
import androidx.compose.ui.tooling.preview.PreviewLightDark
import com.adammcneilly.mclauncher.R
import com.adammcneilly.mclauncher.models.App
import com.adammcneilly.mclauncher.models.UserProfileType
import com.adammcneilly.mclauncher.theme.McLauncherTheme
import kotlinx.coroutines.launch

@Composable
fun AppDrawer(
    apps: Map<UserProfileType, List<App>>,
    onAppClick: (App) -> Unit,
    modifier: Modifier = Modifier,
) {
    val profileTypes = apps.keys.toList()

    val scope = rememberCoroutineScope()

    val pagerState = rememberPagerState {
        profileTypes.size
    }

    val selectedTabIndex = remember {
        derivedStateOf {
            pagerState.currentPage
        }
    }

    Surface(
        modifier = modifier,
    ) {
        Column(
            modifier = Modifier
                .statusBarsPadding(),
        ) {
            if (profileTypes.size > 1) {
                ProfileTypeTabRow(
                    profileTypes = profileTypes,
                    selectedTabIndex = selectedTabIndex.value,
                    onTabClick = { index ->
                        scope.launch {
                            pagerState.animateScrollToPage(index)
                        }
                    },
                )
            }

            HorizontalPager(
                state = pagerState,
            ) { page ->
                val apps = apps[profileTypes[page]].orEmpty()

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
        App(
            name = "App $index",
            packageName = "test.package.$index",
            icon = icon,
            profileType = UserProfileType.Personal,
        )
    }

    McLauncherTheme {
        AppDrawer(
            apps = mapOf(
                UserProfileType.Personal to apps,
            ),
            onAppClick = {},
        )
    }
}

@Composable
@PreviewLightDark
fun AppDrawerMultipleAccountPreview() {
    val icon = LocalContext.current.resources.getDrawable(R.drawable.ic_launcher_background, null)

    val apps = List(10) { index ->
        App(
            name = "App $index",
            packageName = "test.package.$index",
            icon = icon,
            profileType = UserProfileType.Personal,
        )
    }

    McLauncherTheme {
        AppDrawer(
            apps = mapOf(
                UserProfileType.Personal to apps,
                UserProfileType.Work to apps,
            ),
            onAppClick = {},
        )
    }
}
