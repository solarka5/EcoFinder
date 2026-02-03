package com.example.ecofinder.ui.auth

import androidx.compose.foundation.layout.Arrangement
import androidx.compose.foundation.layout.Column
import androidx.compose.foundation.layout.Spacer
import androidx.compose.foundation.layout.fillMaxWidth
import androidx.compose.foundation.layout.height
import androidx.compose.foundation.layout.padding
import androidx.compose.material3.Button
import androidx.compose.material3.OutlinedTextField
import androidx.compose.material3.Text
import androidx.compose.runtime.Composable
import androidx.compose.runtime.getValue
import androidx.compose.runtime.mutableStateOf
import androidx.compose.runtime.remember
import androidx.compose.runtime.setValue
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.unit.dp

@Composable
fun AuthScreen(
    onRegistered: () -> Unit,
    modifier: Modifier = Modifier
) {
    var email by remember { mutableStateOf("") }
    var step by remember { mutableStateOf(1) }
    var code by remember { mutableStateOf("") }
    var message by remember { mutableStateOf<String?>(null) }

    Column(
        modifier = modifier
            .fillMaxWidth()
            .padding(24.dp),
        horizontalAlignment = Alignment.CenterHorizontal,
        verticalArrangement = Arrangement.Center
    ) {
        Text(
            text = if (step == 1) "Rejestracja" else "Wprowadź kod z e-mail",
            style = androidx.compose.material3.MaterialTheme.typography.headlineSmall
        )
        Spacer(modifier = Modifier.height(24.dp))

        if (step == 1) {
            OutlinedTextField(
                value = email,
                onValueChange = { email = it },
                label = { Text("E-mail") },
                modifier = Modifier.fillMaxWidth(),
                singleLine = true
            )
            Spacer(modifier = Modifier.height(16.dp))
            Button(
                onClick = {
                    if (email.isNotBlank()) {
                        com.example.ecofinder.data.AuthRepository.requestVerificationCode(email)
                        message = "Kod weryfikacyjny został wysłany na $email (symulacja)"
                        step = 2
                    }
                },
                modifier = Modifier.fillMaxWidth()
            ) {
                Text("Wyślij kod weryfikacyjny")
            }
        } else {
            OutlinedTextField(
                value = code,
                onValueChange = { code = it },
                label = { Text("Kod z e-mail") },
                modifier = Modifier.fillMaxWidth(),
                singleLine = true
            )
            Spacer(modifier = Modifier.height(16.dp))
            Button(
                onClick = {
                    if (com.example.ecofinder.data.AuthRepository.verifyAndRegister(code)) {
                        onRegistered()
                    } else {
                        message = "Nieprawidłowy kod"
                    }
                },
                modifier = Modifier.fillMaxWidth()
            ) {
                Text("Zarejestruj")
            }
            Button(
                onClick = { step = 1; code = ""; message = null },
                modifier = Modifier.fillMaxWidth()
            ) {
                Text("Zmień e-mail")
            }
        }

        message?.let { msg ->
            Spacer(modifier = Modifier.height(8.dp))
            Text(text = msg)
        }
    }
}
