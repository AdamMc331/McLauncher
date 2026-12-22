package com.adammcneilly.mclauncher.components

import androidx.compose.foundation.pager.VerticalPager
import androidx.compose.foundation.pager.rememberPagerState
import androidx.compose.runtime.Composable
import androidx.compose.ui.Modifier
import androidx.lifecycle.compose.collectAsStateWithLifecycle
import com.adammcneilly.mclauncher.LauncherViewModel
import com.adammcneilly.mclauncher.models.LauncherPage

@Composable
fun LauncherRoot(
    viewModel: LauncherViewModel,
    modifier: Modifier = Modifier,
) {
    val pages = LauncherPage.entries

    val pagerState = rememberPagerState {
        pages.size
    }

    VerticalPager(
        state = pagerState,
        modifier = modifier,
    ) { pageIndex ->
        when (pages[pageIndex]) {
            LauncherPage.Home -> {
                HomeScreen(
                    currentTimeProvider = viewModel::getCurrentTime,
                )
            }

            LauncherPage.AppDrawer -> {
                AppDrawer(
                    apps = viewModel.apps
                        .collectAsStateWithLifecycle(emptyList())
                        .value,
                    onAppClick = { app ->
                        viewModel.launchApp(app)
                    },
                    onPauseChanged = { profile, paused ->
                        viewModel.pauseProfile(profile, paused)
                    },
                )
            }
        }
    }
}
