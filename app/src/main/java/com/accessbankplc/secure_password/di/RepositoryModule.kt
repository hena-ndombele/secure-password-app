package com.accessbankplc.secure_password.di

import android.content.Context
import android.content.SharedPreferences
import com.accessbankplc.secure_password.data.local.PasswordPreferences
import com.accessbankplc.secure_password.data.repository.PasswordRepositoryImpl
import com.accessbankplc.secure_password.domain.repository.PasswordRepository
import com.accessbankplc.secure_password.domain.usecase.GeneratePasswordUseCase
import dagger.Module
import dagger.Provides
import dagger.hilt.InstallIn
import dagger.hilt.android.qualifiers.ApplicationContext
import dagger.hilt.components.SingletonComponent
import javax.inject.Singleton

@Module
@InstallIn(SingletonComponent::class)
object AppModule {

    @Provides
    @Singleton
    fun provideSharedPreferences(@ApplicationContext context: Context): SharedPreferences {
        // Ici, on a besoin du Context pour créer les SharedPreferences
        return context.getSharedPreferences("secure_password_prefs", Context.MODE_PRIVATE)
    }

    @Provides
    @Singleton
    fun providePasswordPreferences(sharedPreferences: SharedPreferences): PasswordPreferences {
        // Ici, on passe les SharedPreferences (créées au-dessus) à votre classe locale
        return PasswordPreferences(sharedPreferences)
    }

    @Provides
    @Singleton
    fun providePasswordRepository(passwordPreferences: PasswordPreferences): PasswordRepository {
        // Ici, on passe PasswordPreferences au Repository
        return PasswordRepositoryImpl(passwordPreferences)
    }

    @Provides
    @Singleton
    fun provideGeneratePasswordUseCase(): GeneratePasswordUseCase {
        return GeneratePasswordUseCase()
    }
}