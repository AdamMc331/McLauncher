package com.adammcneilly.mclauncher

interface LaunchAppUseCase {
    operator fun invoke(
        app: LaunchableApp,
    )
}
