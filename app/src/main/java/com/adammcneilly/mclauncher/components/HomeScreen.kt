package com.adammcneilly.mclauncher.components

import androidx.compose.foundation.layout.Box
import androidx.compose.foundation.layout.fillMaxSize
import androidx.compose.foundation.layout.padding
import androidx.compose.foundation.layout.systemBarsPadding
import androidx.compose.foundation.pager.VerticalPager
import androidx.compose.foundation.pager.rememberPagerState
import androidx.compose.runtime.Composable
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.unit.dp
import androidx.lifecycle.compose.collectAsStateWithLifecycle
import com.adammcneilly.mclauncher.LauncherViewModel

@Composable
fun HomeScreen(
    viewModel: LauncherViewModel,
    modifier: Modifier = Modifier,
) {
    VerticalPager(
        state = rememberPagerState {
            2
        },
    ) { page ->
        when (page) {
            0 -> {
                Box(
                    modifier = modifier
                        .fillMaxSize()
                        .systemBarsPadding()
                        .padding(16.dp),
                ) {
                    Clock(
                        now = viewModel::getCurrentTime,
                        modifier = Modifier
                            .align(Alignment.BottomCenter),
                    )
                }
            }

            1 -> {
                AppDrawer(
                    apps = viewModel.apps.collectAsStateWithLifecycle().value,
                    onAppClick = { app ->
                        viewModel.launchApp(app)
                    },
                )
            }
        }
    }
}
