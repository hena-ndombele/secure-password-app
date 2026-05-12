package com.accessbankplc.secure_password.domain.usecase

import com.accessbankplc.secure_password.domain.model.PasswordConfig
import javax.inject.Inject // N'oubliez pas l'import

class GeneratePasswordUseCase @Inject constructor() { // Ajout du constructeur injecté

    fun execute(config: PasswordConfig): String {
        val upper = "ABCDEFGHIJKLMNOPQRSTUVWXYZ"
        val lower = "abcdefghijklmnopqrstuvwxyz"
        val numbers = "0123456789"
        val symbols = "!@#\$%^&*()_+"

        var allowedChars = ""

        if (config.includeUppercase) allowedChars += upper
        if (config.includeLowercase) allowedChars += lower
        if (config.includeNumbers) allowedChars += numbers
        if (config.includeSymbols) allowedChars += symbols

        if (allowedChars.isEmpty()) return ""

        return (1..config.length)
            .map { allowedChars.random() }
            .joinToString("")
    }
}