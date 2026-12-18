package com.adammcneilly.mclauncher.components

import androidx.compose.foundation.clickable
import androidx.compose.foundation.layout.Arrangement
import androidx.compose.foundation.layout.PaddingValues
import androidx.compose.foundation.layout.WindowInsets
import androidx.compose.foundation.layout.asPaddingValues
import androidx.compose.foundation.layout.fillMaxSize
import androidx.compose.foundation.layout.plus
import androidx.compose.foundation.layout.systemBars
import androidx.compose.foundation.lazy.grid.GridCells
import androidx.compose.foundation.lazy.grid.LazyVerticalGrid
import androidx.compose.foundation.lazy.grid.items
import androidx.compose.material3.Surface
import androidx.compose.runtime.Composable
import androidx.compose.ui.Modifier
import androidx.compose.ui.platform.LocalContext
import androidx.compose.ui.tooling.preview.PreviewLightDark
import androidx.compose.ui.unit.dp
import com.adammcneilly.mclauncher.R
import com.adammcneilly.mclauncher.models.App

private const val APP_DRAWER_COLUMNS = 4

@Composable
fun AppDrawer(
    apps: List<App>,
    onAppClick: (App) -> Unit,
    modifier: Modifier = Modifier,
) {
    Surface {
        LazyVerticalGrid(
            columns = GridCells.Fixed(APP_DRAWER_COLUMNS),
            contentPadding = WindowInsets.systemBars.asPaddingValues().plus(PaddingValues(vertical = 16.dp)),
            verticalArrangement = Arrangement.spacedBy(16.dp),
            horizontalArrangement = Arrangement.spacedBy(8.dp),
            modifier = modifier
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
        apps = apps,
        onAppClick = {},
    )
}
