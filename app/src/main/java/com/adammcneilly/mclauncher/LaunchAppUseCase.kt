package com.adammcneilly.mclauncher

import com.adammcneilly.mclauncher.models.App

interface LaunchAppUseCase {
    operator fun invoke(
        app: App,
    )
}
