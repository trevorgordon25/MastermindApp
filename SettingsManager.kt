package com.example.mastermind

import android.content.Context

object SettingsManager {

    private const val PREF_NAME = "settings_prefs"

    private const val KEY_ALLOW_DUPLICATES = "allow_duplicates"
    private const val KEY_ALLOW_SOUNDS = "allow_sounds"   // NEW SETTING

    fun setAllowDuplicates(context: Context, value: Boolean) {
        val prefs = context.getSharedPreferences(PREF_NAME, Context.MODE_PRIVATE)
        prefs.edit().putBoolean(KEY_ALLOW_DUPLICATES, value).apply()
    }

    fun getAllowDuplicates(context: Context): Boolean {
        val prefs = context.getSharedPreferences(PREF_NAME, Context.MODE_PRIVATE)
        return prefs.getBoolean(KEY_ALLOW_DUPLICATES, true)
    }

    fun setAllowSounds(context: Context, value: Boolean) {  // NEW SETTER
        val prefs = context.getSharedPreferences(PREF_NAME, Context.MODE_PRIVATE)
        prefs.edit().putBoolean(KEY_ALLOW_SOUNDS, value).apply()
    }

    fun getAllowSounds(context: Context): Boolean {          // NEW GETTER
        val prefs = context.getSharedPreferences(PREF_NAME, Context.MODE_PRIVATE)
        return prefs.getBoolean(KEY_ALLOW_SOUNDS, true)      // default ON if you want
    }


    private const val KEY_NUM_ATTEMPTS = "num_attempts"

    fun setNumAttempts(context: Context, value: Int) {
        val prefs = context.getSharedPreferences(PREF_NAME, Context.MODE_PRIVATE)
        prefs.edit().putInt(KEY_NUM_ATTEMPTS, value).apply()
    }

    fun getNumAttempts(context: Context): Int {
        val prefs = context.getSharedPreferences(PREF_NAME, Context.MODE_PRIVATE)
        return prefs.getInt(KEY_NUM_ATTEMPTS, 8) // default = 8 attempts
    }




    private const val KEY_NUM_COLORS = "num_colors"

    fun setNumColors(context: Context, value: Int) {
        val prefs = context.getSharedPreferences(PREF_NAME, Context.MODE_PRIVATE)
        prefs.edit().putInt(KEY_NUM_COLORS, value).apply()
    }

    fun getNumColors(context: Context): Int {
        val prefs = context.getSharedPreferences(PREF_NAME, Context.MODE_PRIVATE)
        return prefs.getInt(KEY_NUM_COLORS, 6) // default = 6 attempts
    }

}