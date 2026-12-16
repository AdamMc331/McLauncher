package com.adammcneilly.mclauncher

import android.os.Bundle
import androidx.activity.ComponentActivity
import androidx.activity.compose.setContent
import androidx.activity.enableEdgeToEdge
import androidx.activity.viewModels
import com.adammcneilly.mclauncher.theme.McLauncherTheme
import com.adammcneilly.mclauncher.components.LauncherRoot
import dagger.hilt.android.AndroidEntryPoint

@AndroidEntryPoint
class MainActivity : ComponentActivity() {
    private val viewModel: LauncherViewModel by viewModels()

    override fun onCreate(
        savedInstanceState: Bundle?,
    ) {
        enableEdgeToEdge()
        super.onCreate(savedInstanceState)

        setContent {
            McLauncherTheme {
                LauncherRoot(
                    viewModel = viewModel,
                )
            }
        }
    }

    override fun onResume() {
        super.onResume()
        viewModel.refreshApps()
    }
}
