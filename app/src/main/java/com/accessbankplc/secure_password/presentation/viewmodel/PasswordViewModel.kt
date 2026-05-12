package com.accessbankplc.secure_password.presentation.viewmodel

import androidx.compose.runtime.getValue
import androidx.compose.runtime.mutableStateOf
import androidx.compose.runtime.setValue
import androidx.lifecycle.ViewModel
import androidx.lifecycle.viewModelScope
import com.accessbankplc.secure_password.domain.model.PasswordConfig
import com.accessbankplc.secure_password.domain.repository.PasswordRepository
import com.accessbankplc.secure_password.domain.usecase.GeneratePasswordUseCase
import dagger.hilt.android.lifecycle.HiltViewModel
import kotlinx.coroutines.launch
import javax.inject.Inject

@HiltViewModel
class PasswordViewModel @Inject constructor(
    private val generatePasswordUseCase: GeneratePasswordUseCase,
    private val repository: PasswordRepository
) : ViewModel() {

    var password by mutableStateOf("")
        private set

    var config by mutableStateOf(PasswordConfig())

    init {
        loadLastPassword()
    }

    fun generatePassword() {
        password = generatePasswordUseCase.execute(config)

        viewModelScope.launch {
            repository.saveLastPassword(password)
        }
    }

    private fun loadLastPassword() {
        viewModelScope.launch {
            password = repository.getLastPassword() ?: ""
        }
    }

    fun updateLength(length: Float) {
        config = config.copy(length = length.toInt())
    }

    fun toggleUppercase() {
        config = config.copy(includeUppercase = !config.includeUppercase)
    }

    fun toggleLowercase() {
        config = config.copy(includeLowercase = !config.includeLowercase)
    }

    fun toggleNumbers() {
        config = config.copy(includeNumbers = !config.includeNumbers)
    }

    fun toggleSymbols() {
        config = config.copy(includeSymbols = !config.includeSymbols)
    }
}