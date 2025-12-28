package com.example.eduflow

import android.content.Context
import android.content.SharedPreferences

// Ruan te dhenat e login-it per biometric
object PreferencesHelper {

    private const val PREF_NAME = "eduflow_prefs"
    private const val KEY_EMAIL = "saved_email"
    private const val KEY_USER_TYPE = "saved_user_type"
    private const val KEY_PERSON_ID = "saved_person_id"
    private const val KEY_BIOMETRIC_ENABLED = "biometric_enabled"

    private fun getPrefs(context: Context): SharedPreferences {
        return context.getSharedPreferences(PREF_NAME, Context.MODE_PRIVATE)
    }

    // Ruaj kredencialet pas login-it te suksesshem
    fun saveCredentials(context: Context, email: String, userType: String, personId: Int) {
        getPrefs(context).edit()
            .putString(KEY_EMAIL, email)
            .putString(KEY_USER_TYPE, userType)
            .putInt(KEY_PERSON_ID, personId)
            .apply()
    }

    // Merr email-in e ruajtur
    fun getSavedEmail(context: Context): String? {
        return getPrefs(context).getString(KEY_EMAIL, null)
    }

    // Merr userType e ruajtur
    fun getSavedUserType(context: Context): String? {
        return getPrefs(context).getString(KEY_USER_TYPE, null)
    }

    // Merr personId e ruajtur
    fun getSavedPersonId(context: Context): Int {
        return getPrefs(context).getInt(KEY_PERSON_ID, -1)
    }

    // Aktivizo/deaktivizo biometric login
    fun setBiometricEnabled(context: Context, enabled: Boolean) {
        getPrefs(context).edit()
            .putBoolean(KEY_BIOMETRIC_ENABLED, enabled)
            .apply()
    }

    // Kontrollo nese biometric eshte i aktivizuar
    fun isBiometricEnabled(context: Context): Boolean {
        return getPrefs(context).getBoolean(KEY_BIOMETRIC_ENABLED, false)
    }

    // Fshi te dhenat (logout)
    fun clearCredentials(context: Context) {
        getPrefs(context).edit()
            .remove(KEY_EMAIL)
            .remove(KEY_USER_TYPE)
            .remove(KEY_PERSON_ID)
            .remove(KEY_BIOMETRIC_ENABLED)
            .apply()
    }

    // Kontrollo nese ka kredenciale te ruajtura
    fun hasCredentials(context: Context): Boolean {
        return getSavedEmail(context) != null && getSavedPersonId(context) != -1
    }
}