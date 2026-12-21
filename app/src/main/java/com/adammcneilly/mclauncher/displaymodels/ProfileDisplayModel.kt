package com.adammcneilly.mclauncher.displaymodels

import com.adammcneilly.mclauncher.models.Profile

data class ProfileDisplayModel(
    val name: String,
    val paused: Boolean,
) {
    constructor(
        profile: Profile,
    ) : this(
        name = profile.type.name,
        paused = profile.paused,
    )
}
