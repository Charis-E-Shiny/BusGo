package com.example.buss

import android.content.Context
import android.content.SharedPreferences

/** Stores non-secret profile details locally. Firebase manages the auth session. */
object AppPrefsHelper {

    private const val PREF_NAME = "BusGoPrefs"
    private const val KEY_PASSWORD = "password"
    private const val KEY_NAME = "name"
    private const val KEY_EMAIL = "email"
    private const val KEY_MOBILE = "mobile"
    private const val KEY_GENDER = "gender"

    private fun getPrefs(context: Context): SharedPreferences {
        val prefs = context.getSharedPreferences(PREF_NAME, Context.MODE_PRIVATE)
        if (prefs.contains(KEY_PASSWORD)) {
            prefs.edit().remove(KEY_PASSWORD).apply()
        }
        return prefs
    }

    fun saveUser(context: Context, name: String, email: String, mobile: String, gender: String) {
        val editor = getPrefs(context).edit()
        editor.putString(KEY_NAME, name)
        editor.putString(KEY_EMAIL, email)
        editor.putString(KEY_MOBILE, mobile)
        editor.putString(KEY_GENDER, gender)
        editor.apply()
    }

    fun getName(context: Context): String {
        return getPrefs(context).getString(KEY_NAME, "") ?: ""
    }

    fun getEmail(context: Context): String? {
        return getPrefs(context).getString(KEY_EMAIL, null)
    }

    fun getMobile(context: Context): String {
        return getPrefs(context).getString(KEY_MOBILE, "") ?: ""
    }

    fun getGender(context: Context): String {
        return getPrefs(context).getString(KEY_GENDER, "") ?: ""
    }

}
