package com.projects.datastore

import com.russhwolf.settings.Settings

class AppSettings(private val settings: Settings) {

    companion object {
        private const val KEY_HAS_SEEN_ONBOARDING = "has_seen_onboarding"
        private const val KEY_IS_FIRST_LAUNCH = "is_first_launch"
    }

    /**
     * Checks if the user has completed the onboarding/welcome flow.
     */
    fun hasSeenOnboarding(): Boolean {
        return settings.getBoolean(KEY_HAS_SEEN_ONBOARDING, false)
    }

    /**
     * Updates the onboarding visibility state.
     */
    fun setHasSeenOnboarding(hasSeen: Boolean) {
        settings.putBoolean(KEY_HAS_SEEN_ONBOARDING, hasSeen)
    }

    /**
     * Checks if this is the very first time the app is launched on this device.
     */
    fun isFirstLaunch(): Boolean {
        return settings.getBoolean(KEY_IS_FIRST_LAUNCH, true)
    }

    /**
     * Sets the first launch flag (should be set to false after the first initialization).
     */
    fun setFirstLaunch(isFirst: Boolean) {
        settings.putBoolean(KEY_IS_FIRST_LAUNCH, isFirst)
    }

    /**
     * Clear all app settings configurations.
     */
    fun clearAppSettings() {
        settings.remove(KEY_HAS_SEEN_ONBOARDING)
        settings.remove(KEY_IS_FIRST_LAUNCH)
    }
}
