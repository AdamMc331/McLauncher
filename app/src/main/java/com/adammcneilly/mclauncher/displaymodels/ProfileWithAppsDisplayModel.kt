package com.adammcneilly.mclauncher.displaymodels

data class ProfileWithAppsDisplayModel(
    val profile: ProfileDisplayModel,
    val apps: List<AppDisplayModel>,
)
