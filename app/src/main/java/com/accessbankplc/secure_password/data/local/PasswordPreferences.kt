package com.accessbankplc.secure_password.data.local



import android.content.SharedPreferences

class PasswordPreferences(private val sharedPreferences: SharedPreferences) {

    fun savePassword(password: String) {
        sharedPreferences.edit().putString("last_password", password).apply()
    }

    fun getPassword(): String? {
        return sharedPreferences.getString("last_password", null)
    }
}