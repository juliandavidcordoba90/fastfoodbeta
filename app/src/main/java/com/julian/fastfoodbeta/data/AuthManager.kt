package com.julian.fastfoodbeta.data

import android.content.Context
import android.content.SharedPreferences

data class User(
    val name: String,
    val email: String,
    val password: String
)

class AuthManager(context: Context) {
    private val prefs: SharedPreferences = context.getSharedPreferences(
        "FastFoodPrefs",
        Context.MODE_PRIVATE
    )
    
    private val KEY_EMAIL = "user_email"
    private val KEY_NAME = "user_name"
    private val KEY_PASSWORD = "user_password"
    private val KEY_IS_LOGGED_IN = "is_logged_in"
    
    fun registerUser(name: String, email: String, password: String): Boolean {
        // Verificar si el usuario ya existe
        val existingEmail = prefs.getString(KEY_EMAIL, null)
        if (existingEmail == email) {
            return false // Usuario ya existe
        }
        
        // Guardar nuevo usuario
        prefs.edit().apply {
            putString(KEY_NAME, name)
            putString(KEY_EMAIL, email)
            putString(KEY_PASSWORD, password)
            putBoolean(KEY_IS_LOGGED_IN, false)
            apply()
        }
        return true
    }
    
    fun login(email: String, password: String): Boolean {
        val savedEmail = prefs.getString(KEY_EMAIL, null)
        val savedPassword = prefs.getString(KEY_PASSWORD, null)
        
        if (savedEmail == email && savedPassword == password) {
            prefs.edit().putBoolean(KEY_IS_LOGGED_IN, true).apply()
            return true
        }
        return false
    }
    
    fun logout() {
        prefs.edit().putBoolean(KEY_IS_LOGGED_IN, false).apply()
    }
    
    fun isLoggedIn(): Boolean {
        return prefs.getBoolean(KEY_IS_LOGGED_IN, false)
    }
    
    fun getCurrentUser(): User? {
        val name = prefs.getString(KEY_NAME, null)
        val email = prefs.getString(KEY_EMAIL, null)
        val password = prefs.getString(KEY_PASSWORD, null)
        
        return if (name != null && email != null && password != null) {
            User(name, email, password)
        } else {
            null
        }
    }
    
    fun getUserName(): String {
        return prefs.getString(KEY_NAME, "Usuario") ?: "Usuario"
    }
}

