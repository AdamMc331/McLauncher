package com.adammcneilly.mclauncher.datetime

import java.time.LocalDateTime
import javax.inject.Inject

class SystemDateTimeProvider
    @Inject
    constructor() : DateTimeProvider {
        override fun now(): LocalDateTime = LocalDateTime.now()
    }
