package com.adammcneilly.mclauncher.components

import androidx.compose.foundation.clickable
import androidx.compose.foundation.layout.Arrangement
import androidx.compose.foundation.layout.PaddingValues
import androidx.compose.foundation.layout.WindowInsets
import androidx.compose.foundation.layout.asPaddingValues
import androidx.compose.foundation.layout.fillMaxSize
import androidx.compose.foundation.layout.navigationBars
import androidx.compose.foundation.layout.plus
import androidx.compose.foundation.lazy.grid.GridCells
import androidx.compose.foundation.lazy.grid.LazyVerticalGrid
import androidx.compose.foundation.lazy.grid.items
import androidx.compose.runtime.Composable
import androidx.compose.ui.Modifier
import androidx.compose.ui.unit.dp
import com.adammcneilly.mclauncher.models.App
import com.adammcneilly.mclauncher.models.Profile

private const val APP_GRID_COLUMNS = 4

@Composable
fun AppGrid(
    apps: List<App>,
    profileType: Profile.Type,
    onAppClick: (App) -> Unit,
) {
    LazyVerticalGrid(
        columns = GridCells.Adaptive(minSize = 100.dp),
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
        ) { app ->
            AppGridItem(
                app = app,
                profileType = profileType,
                modifier = Modifier
                    .animateItem()
                    .clickable {
                        onAppClick.invoke(app)
                    },
            )
        }
    }
}
