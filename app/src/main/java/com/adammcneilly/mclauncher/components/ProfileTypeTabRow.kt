package com.adammcneilly.mclauncher.components

import androidx.compose.material3.PrimaryTabRow
import androidx.compose.material3.Tab
import androidx.compose.material3.Text
import androidx.compose.runtime.Composable
import androidx.compose.ui.Modifier
import com.adammcneilly.mclauncher.displaymodels.ProfileDisplayModel

@Composable
fun ProfileTypeTabRow(
    profiles: List<ProfileDisplayModel>,
    selectedTabIndex: Int,
    onTabClick: (Int) -> Unit,
    modifier: Modifier = Modifier,
) {
    PrimaryTabRow(
        selectedTabIndex = selectedTabIndex,
        modifier = modifier,
    ) {
        profiles.forEachIndexed { index, profileType ->
            Tab(
                selected = (selectedTabIndex == index),
                onClick = {
                    onTabClick.invoke(index)
                },
                text = {
                    Text(
                        text = profileType.name,
                    )
                },
            )
        }
    }
}
