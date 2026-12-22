package com.adammcneilly.mclauncher.repositories

import android.content.BroadcastReceiver
import android.content.Context
import android.content.Intent
import android.content.IntentFilter
import android.content.pm.LauncherApps
import android.os.UserManager
import androidx.core.content.getSystemService
import com.adammcneilly.mclauncher.models.Profile
import dagger.hilt.android.qualifiers.ApplicationContext
import kotlinx.coroutines.flow.MutableStateFlow
import kotlinx.coroutines.flow.StateFlow
import kotlinx.coroutines.flow.asStateFlow
import kotlinx.coroutines.flow.update
import javax.inject.Inject

interface ProfileRepository {
    val profiles: StateFlow<List<Profile>>

    fun pauseProfile(
        serialNumber: Long,
        pause: Boolean,
    )
}

class ProfileRepositoryImpl @Inject constructor(
    @ApplicationContext context: Context,
) : ProfileRepository {
    private val userManager = requireNotNull(context.getSystemService<UserManager>())
    private val launcherApps = requireNotNull(context.getSystemService<LauncherApps>())

    private val mutableProfiles = MutableStateFlow<List<Profile>>(emptyList())
    override val profiles = mutableProfiles.asStateFlow()

    init {
        fetchProfiles()

        observeProfileBroadcasts(context)
    }

    override fun pauseProfile(
        serialNumber: Long,
        pause: Boolean,
    ) {
        val profile = profiles.value.find { profile ->
            profile.serialNumber == serialNumber
        }

        if (profile != null) {
            userManager.requestQuietModeEnabled(
                !pause,
                profile.userHandle,
            )
        } else {
            println("Invalid serial number: $serialNumber")
        }
    }

    /**
     * Creates a [BroadcastReceiver] to listen to any broadcast events that imply we need to
     * update the current [profiles].
     */
    private fun observeProfileBroadcasts(
        context: Context,
    ) {
        val loadProfilesReceiver = object : BroadcastReceiver() {
            override fun onReceive(
                context: Context?,
                intent: Intent?,
            ) {
                fetchProfiles()
            }
        }

        context.registerReceiver(
            loadProfilesReceiver,
            IntentFilter().apply {
                addAction(Intent.ACTION_MANAGED_PROFILE_ADDED)
                addAction(Intent.ACTION_MANAGED_PROFILE_REMOVED)
                addAction(Intent.ACTION_MANAGED_PROFILE_AVAILABLE)
                addAction(Intent.ACTION_MANAGED_PROFILE_UNAVAILABLE)
                addAction(Intent.ACTION_MANAGED_PROFILE_UNLOCKED)
                addAction(Intent.ACTION_PROFILE_ADDED)
                addAction(Intent.ACTION_PROFILE_REMOVED)
                addAction(Intent.ACTION_PROFILE_ACCESSIBLE)
                addAction(Intent.ACTION_PROFILE_INACCESSIBLE)
            },
        )
    }

    private fun fetchProfiles() {
        val profiles = userManager.userProfiles.map { userHandle ->
            val userInfo = launcherApps.getLauncherUserInfo(userHandle)
            val profileType = Profile.Type.fromLauncherUserInfo(userInfo)
            val paused = !userManager.isUserUnlocked(userHandle)
            val serialNumber = userManager.getSerialNumberForUser(userHandle)
            Profile(
                userHandle = userHandle,
                type = profileType,
                paused = paused,
                serialNumber = serialNumber,
            )
        }

        mutableProfiles.update {
            profiles
        }
    }
}
