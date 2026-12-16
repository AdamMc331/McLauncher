package com.adammcneilly.mclauncher.usecases

import com.adammcneilly.mclauncher.models.App

interface LaunchAppUseCase {
    operator fun invoke(
        app: App,
    )
}
