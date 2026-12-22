package com.adammcneilly.mclauncher.displaymodels

import com.adammcneilly.mclauncher.models.Profile

data class ProfileDisplayModel(
    val name: String,
    val paused: Boolean,
    val serialNumber: Long,
) {
    constructor(
        profile: Profile,
    ) : this(
        name = profile.type.name,
        paused = profile.paused,
        serialNumber = profile.serialNumber,
    )
}
