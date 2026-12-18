package com.adammcneilly.mclauncher.components

import androidx.compose.foundation.clickable
import androidx.compose.foundation.layout.Arrangement
import androidx.compose.foundation.layout.Column
import androidx.compose.foundation.layout.PaddingValues
import androidx.compose.foundation.layout.WindowInsets
import androidx.compose.foundation.layout.asPaddingValues
import androidx.compose.foundation.layout.fillMaxSize
import androidx.compose.foundation.layout.fillMaxWidth
import androidx.compose.foundation.layout.navigationBars
import androidx.compose.foundation.layout.plus
import androidx.compose.foundation.layout.statusBarsPadding
import androidx.compose.foundation.lazy.grid.GridCells
import androidx.compose.foundation.lazy.grid.LazyVerticalGrid
import androidx.compose.foundation.lazy.grid.items
import androidx.compose.foundation.pager.HorizontalPager
import androidx.compose.foundation.pager.PagerState
import androidx.compose.foundation.pager.rememberPagerState
import androidx.compose.material3.PrimaryTabRow
import androidx.compose.material3.Surface
import androidx.compose.material3.Tab
import androidx.compose.material3.Text
import androidx.compose.runtime.Composable
import androidx.compose.runtime.State
import androidx.compose.runtime.derivedStateOf
import androidx.compose.runtime.remember
import androidx.compose.runtime.rememberCoroutineScope
import androidx.compose.ui.Modifier
import androidx.compose.ui.platform.LocalContext
import androidx.compose.ui.tooling.preview.PreviewLightDark
import androidx.compose.ui.unit.dp
import com.adammcneilly.mclauncher.R
import com.adammcneilly.mclauncher.models.App
import com.adammcneilly.mclauncher.models.UserProfileType
import kotlinx.coroutines.CoroutineScope
import kotlinx.coroutines.launch

private const val APP_DRAWER_COLUMNS = 4

@Composable
fun AppDrawer(
    apps: Map<UserProfileType, List<App>>,
    onAppClick: (App) -> Unit,
    modifier: Modifier = Modifier,
) {
    val profiles = apps.keys.toList()

    val scope = rememberCoroutineScope()

    val pagerState = rememberPagerState {
        profiles.size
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
            ProfilesTabRow(
                selectedTabIndex = selectedTabIndex,
                profiles = profiles,
                scope = scope,
                pagerState = pagerState,
            )

            HorizontalPager(
                state = pagerState,
            ) { page ->
                val apps = apps[profiles[page]].orEmpty()

                AppGrid(
                    apps = apps,
                    onAppClick = onAppClick,
                )
            }
        }
    }
}

@Composable
private fun AppGrid(
    apps: List<App>,
    onAppClick: (App) -> Unit,
) {
    LazyVerticalGrid(
        columns = GridCells.Fixed(APP_DRAWER_COLUMNS),
        contentPadding = WindowInsets.navigationBars
            .asPaddingValues()
            .plus(PaddingValues(vertical = 16.dp)),
        verticalArrangement = Arrangement.spacedBy(16.dp),
        horizontalArrangement = Arrangement.spacedBy(8.dp),
        modifier = Modifier
            .fillMaxSize(),
    ) {
        items(
            items = apps,
            key = { app ->
                "${app.packageName}.${app.name}"
            },
        ) { app ->
            AppGridItem(
                app = app,
                modifier = Modifier
                    .clickable {
                        onAppClick.invoke(app)
                    },
            )
        }
    }
}

@Composable
private fun ProfilesTabRow(
    selectedTabIndex: State<Int>,
    profiles: List<UserProfileType>,
    scope: CoroutineScope,
    pagerState: PagerState,
) {
    PrimaryTabRow(
        selectedTabIndex = selectedTabIndex.value,
        modifier = Modifier
            .fillMaxWidth(),
    ) {
        profiles.forEachIndexed { index, profile ->
            Tab(
                selected = selectedTabIndex.value == index,
                onClick = {
                    scope.launch {
                        pagerState.animateScrollToPage(index)
                    }
                },
                text = {
                    Text(text = profile.name)
                },
            )
        }
    }
}

@Composable
@PreviewLightDark
private fun AppDrawerPreview() {
    val icon = LocalContext.current.resources.getDrawable(R.drawable.ic_launcher_background, null)

    val apps = List(10) { index ->
        App(
            name = "App $index",
            packageName = "test.package.$index",
            icon = icon,
        )
    }

    AppDrawer(
        apps = mapOf(
            UserProfileType.Personal to apps,
        ),
        onAppClick = {},
    )
}
