package com.accessbankplc.secure_password.domain.repository

interface PasswordRepository {
    suspend fun saveLastPassword(password: String)
    suspend fun getLastPassword(): String?
}