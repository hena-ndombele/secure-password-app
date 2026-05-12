package com.accessbankplc.secure_password.presentation.screen

import android.content.ClipData
import android.content.ClipboardManager
import android.content.Context
import android.widget.Toast
import androidx.compose.foundation.layout.Arrangement
import androidx.compose.foundation.layout.Column
import androidx.compose.foundation.layout.fillMaxSize
import androidx.compose.foundation.layout.fillMaxWidth
import androidx.compose.foundation.layout.padding
import androidx.compose.foundation.shape.RoundedCornerShape
import androidx.compose.material3.Button
import androidx.compose.material3.Card
import androidx.compose.material3.MaterialTheme
import androidx.compose.material3.Slider
import androidx.compose.material3.Text
import androidx.compose.runtime.Composable
import androidx.compose.ui.Modifier
import androidx.compose.ui.platform.LocalContext
import androidx.compose.ui.unit.dp
import com.accessbankplc.secure_password.presentation.viewmodel.PasswordViewModel
import androidx.compose.foundation.layout.fillMaxHeight
import androidx.compose.foundation.rememberScrollState
import androidx.compose.foundation.verticalScroll

@Composable
fun PasswordScreen(viewModel: PasswordViewModel) {
    val context = LocalContext.current
    // Permet de faire défiler si l'écran est trop petit
    val scrollState = rememberScrollState()

    Column(
        modifier = Modifier
            .fillMaxSize()
            .padding(16.dp) // Réduit de 20 à 16
            .verticalScroll(scrollState), // RENDS LE TOUT RESPONSIVE
        verticalArrangement = Arrangement.spacedBy(12.dp) // Réduit l'espace entre les éléments
    ) {

        Text(
            text = "Password Generator",
            style = MaterialTheme.typography.titleLarge // Taille de texte plus petite
        )

        Card(
            modifier = Modifier.fillMaxWidth(),
            shape = RoundedCornerShape(12.dp) // Coins un peu moins arrondis
        ) {
            Text(
                text = viewModel.password,
                modifier = Modifier.padding(12.dp), // Padding interne réduit
                style = MaterialTheme.typography.bodyMedium // Texte du mot de passe plus petit
            )
        }

        Button(
            onClick = {
                val clipboard = context.getSystemService(Context.CLIPBOARD_SERVICE) as ClipboardManager
                clipboard.setPrimaryClip(ClipData.newPlainText("", viewModel.password))
                Toast.makeText(context, "Copied!", Toast.LENGTH_SHORT).show()
            },
            modifier = Modifier.fillMaxWidth()
        ) {
            Text("Copy", style = MaterialTheme.typography.labelLarge) // Label plus court
        }

        // Section curseur plus compacte
        Column {
            Text(
                "Length: ${viewModel.config.length}",
                style = MaterialTheme.typography.bodySmall
            )
            Slider(
                value = viewModel.config.length.toFloat(),
                onValueChange = { viewModel.updateLength(it) },
                valueRange = 6f..32f
            )
        }

        // Groupe d'options
        OptionSwitch("Uppercase", viewModel.config.includeUppercase) { viewModel.toggleUppercase() }
        OptionSwitch("Lowercase", viewModel.config.includeLowercase) { viewModel.toggleLowercase() }
        OptionSwitch("Numbers", viewModel.config.includeNumbers) { viewModel.toggleNumbers() }
        OptionSwitch("Symbols", viewModel.config.includeSymbols) { viewModel.toggleSymbols() }

        Button(
            onClick = { viewModel.generatePassword() },
            modifier = Modifier.fillMaxWidth(),
            shape = RoundedCornerShape(8.dp) // Forme plus compacte
        ) {
            Text("Generate")
        }
    }
}