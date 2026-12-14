package com.adammcneilly.mclauncher

import java.time.LocalDateTime

interface DateTimeProvider {
    fun now(): LocalDateTime
}
