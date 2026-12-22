package com.adammcneilly.mclauncher.components

import androidx.compose.foundation.clickable
import androidx.compose.foundation.layout.Arrangement
import androidx.compose.foundation.layout.PaddingValues
import androidx.compose.foundation.layout.WindowInsets
import androidx.compose.foundation.layout.asPaddingValues
import androidx.compose.foundation.layout.fillMaxSize
import androidx.compose.foundation.layout.navigationBars
import androidx.compose.foundation.layout.padding
import androidx.compose.foundation.layout.plus
import androidx.compose.foundation.lazy.grid.GridCells
import androidx.compose.foundation.lazy.grid.GridItemSpan
import androidx.compose.foundation.lazy.grid.LazyVerticalGrid
import androidx.compose.foundation.lazy.grid.items
import androidx.compose.material3.Button
import androidx.compose.material3.Text
import androidx.compose.runtime.Composable
import androidx.compose.ui.Modifier
import androidx.compose.ui.unit.dp
import com.adammcneilly.mclauncher.displaymodels.AppDisplayModel
import com.adammcneilly.mclauncher.displaymodels.ProfileDisplayModel

private const val APP_GRID_COLUMNS = 4

@Composable
fun AppGrid(
    profile: ProfileDisplayModel,
    apps: List<AppDisplayModel>,
    onAppClick: (AppDisplayModel) -> Unit,
    onPauseChanged: (ProfileDisplayModel, Boolean) -> Unit,
) {
    LazyVerticalGrid(
        columns = GridCells.Fixed(APP_GRID_COLUMNS),
        contentPadding = WindowInsets.navigationBars
            .asPaddingValues()
            .plus(PaddingValues(vertical = 16.dp)),
        verticalArrangement = Arrangement.spacedBy(16.dp),
        horizontalArrangement = Arrangement.spacedBy(8.dp),
        modifier = Modifier
            .fillMaxSize(),
    ) {
        if (profile.name == "Work") {
            item(
                span = {
                    GridItemSpan(maxLineSpan)
                },
            ) {
                Button(
                    onClick = {
                        onPauseChanged(profile, !profile.paused)
                    },
                    modifier = Modifier
                        .padding(horizontal = 16.dp),
                ) {
                    val name = profile.name
                    val text = if (profile.paused) {
                        "Unpause $name Apps"
                    } else {
                        "Pause $name Apps"
                    }

                    Text(
                        text = text,
                    )
                }
            }
        }

        if (!profile.paused) {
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
