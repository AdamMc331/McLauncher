package com.adammcneilly.mclauncher.datetime

import java.time.LocalDateTime

interface DateTimeProvider {
    fun now(): LocalDateTime
}
