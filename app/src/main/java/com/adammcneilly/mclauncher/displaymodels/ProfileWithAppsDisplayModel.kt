package com.adammcneilly.mclauncher.displaymodels

import com.adammcneilly.mclauncher.models.App

data class ProfileWithAppsDisplayModel(
    val profileName: String,
    val apps: List<App>,
    val paused: Boolean,
)
