package com.accessbankplc.secure_password.data.repository

import com.accessbankplc.secure_password.data.local.PasswordPreferences
import com.accessbankplc.secure_password.domain.repository.PasswordRepository
import javax.inject.Inject

class PasswordRepositoryImpl @Inject constructor(
    // On utilise PasswordPreferences ici, car c'est elle qui contient vos méthodes
    private val prefs: PasswordPreferences
) : PasswordRepository {

    override suspend fun saveLastPassword(password: String) {
        prefs.savePassword(password) // Maintenant, cette référence sera résolue
    }

    override suspend fun getLastPassword(): String? {
        return prefs.getPassword() // Celle-ci aussi
    }
}