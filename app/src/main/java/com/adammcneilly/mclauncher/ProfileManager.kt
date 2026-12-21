package com.adammcneilly.mclauncher

import android.content.BroadcastReceiver
import android.content.Context
import android.content.Intent
import android.content.IntentFilter
import android.content.pm.LauncherApps
import android.os.UserManager
import androidx.core.content.getSystemService
import com.adammcneilly.mclauncher.models.Profile
import dagger.hilt.android.qualifiers.ApplicationContext
import kotlinx.coroutines.flow.Flow
import kotlinx.coroutines.flow.MutableStateFlow
import kotlinx.coroutines.flow.asStateFlow
import kotlinx.coroutines.flow.update
import javax.inject.Inject

interface ProfileManager {
    val profiles: Flow<List<Profile>>
}

class ProfileManagerImpl @Inject constructor(
    @ApplicationContext context: Context,
) : ProfileManager {
    private val userManager = requireNotNull(context.getSystemService<UserManager>())
    private val launcherApps = requireNotNull(context.getSystemService<LauncherApps>())

    private val mutableProfiles = MutableStateFlow<List<Profile>>(emptyList())
    override val profiles: Flow<List<Profile>> = mutableProfiles.asStateFlow()

    init {
        loadProfiles()

        val loadProfilesReceiver = object : BroadcastReceiver() {
            override fun onReceive(
                context: Context?,
                intent: Intent?,
            ) {
                loadProfiles()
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

    private fun loadProfiles() {
        val profiles = userManager.userProfiles.map { userHandle ->
            val userInfo = launcherApps.getLauncherUserInfo(userHandle)
            val profileType = Profile.Type.fromLauncherUserInfo(userInfo)
            Profile(
                userHandle = userHandle,
                type = profileType,
            )
        }

        println("ADAMLOG - FOUND PROFILES: $profiles")

        mutableProfiles.update {
            profiles
        }
    }
}
