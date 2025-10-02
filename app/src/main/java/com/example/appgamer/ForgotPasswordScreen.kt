package com.example.appgamer

import androidx.compose.foundation.layout.*
import androidx.compose.foundation.text.KeyboardOptions
import androidx.compose.material.icons.Icons
import androidx.compose.material.icons.filled.Email
import androidx.compose.material.icons.filled.Phone
import androidx.compose.material3.*
import androidx.compose.runtime.*
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.graphics.Color
import androidx.compose.ui.text.input.KeyboardType
import androidx.compose.ui.tooling.preview.Preview
import androidx.compose.ui.unit.dp
import kotlinx.coroutines.launch
import com.example.appgamer.ui.theme.APPGamerTheme

@OptIn(ExperimentalMaterial3Api::class)
@Composable
fun ForgotPasswordScreen(
    onNavigateToOTP: (code: String) -> Unit = {}
) {
    var emailOrPhone by remember { mutableStateOf("") }
    var selectedOption by remember { mutableStateOf(0) }
    val snackbarHostState = remember { SnackbarHostState() }
    val scope = rememberCoroutineScope()

    Column(
        modifier = Modifier
            .fillMaxSize()
            .padding(24.dp),
        verticalArrangement = Arrangement.Center,
        horizontalAlignment = Alignment.CenterHorizontally
    ) {

        Text(
            text = "Forgot Password",
            style = MaterialTheme.typography.headlineMedium,
            modifier = Modifier.padding(bottom = 16.dp)
        )

        Text(
            text = "Please enter your registered email or phone to reset your password",
            style = MaterialTheme.typography.bodyMedium,
            modifier = Modifier
                .fillMaxWidth()
                .padding(bottom = 32.dp)
        )

        Row(
            modifier = Modifier
                .fillMaxWidth()
                .padding(bottom = 16.dp),
            verticalAlignment = Alignment.CenterVertically
        ) {
            RadioButton(
                selected = selectedOption == 0,
                onClick = { selectedOption = 0 },
                colors = RadioButtonDefaults.colors(selectedColor = Color.Red)
            )
            Text("Email/Phone", modifier = Modifier.padding(start = 8.dp))
        }

        // Input field
        OutlinedTextField(
            value = emailOrPhone,
            onValueChange = { emailOrPhone = it },
            label = { Text(if (selectedOption == 0) "Email" else "Phone Number") },
            placeholder = { Text(if (selectedOption == 0) "example@esprit.tn" else "+216 XX XXX XXX") },
            leadingIcon = {
                Icon(
                    if (selectedOption == 0) Icons.Default.Email else Icons.Default.Phone,
                    contentDescription = null
                )
            },
            keyboardOptions = KeyboardOptions(
                keyboardType = if (selectedOption == 0) KeyboardType.Email else KeyboardType.Phone
            ),
            modifier = Modifier
                .fillMaxWidth()
                .padding(bottom = 24.dp)
        )

        // Submit Button
        Button(
            onClick = {
                if (emailOrPhone.isNotBlank()) {
                    onNavigateToOTP("1234")
                } else {
                    scope.launch {
                        snackbarHostState.showSnackbar("Please fill your email/phone")
                    }
                }
            },
            modifier = Modifier
                .fillMaxWidth()
                .padding(bottom = 16.dp),
            colors = ButtonDefaults.buttonColors(
                containerColor = Color.Red,
                contentColor = Color.White
            )
        ) {
            Text("SUBMIT")
        }

        Text(
            text = "OR",
            style = MaterialTheme.typography.bodyMedium,
            modifier = Modifier.padding(vertical = 16.dp)
        )

        // Send SMS Button
        OutlinedButton(
            onClick = {
                if (emailOrPhone.isNotBlank()) {
                    onNavigateToOTP("6789")
                } else {
                    scope.launch {
                        snackbarHostState.showSnackbar("Please fill your email/phone")
                    }
                }
            },
            modifier = Modifier
                .fillMaxWidth()
                .padding(bottom = 16.dp),
            colors = ButtonDefaults.outlinedButtonColors(
                contentColor = Color.Red
            )
        ) {
            Text("SEND SMS")
        }

        Box(modifier = Modifier.fillMaxSize()) {
            SnackbarHost(
                hostState = snackbarHostState,
                modifier = Modifier.align(Alignment.BottomCenter)
            )
        }
    }
}

@Preview(showBackground = true)
@Composable
fun ForgotPasswordScreenPreview() {
    APPGamerTheme {
        ForgotPasswordScreen(
            onNavigateToOTP = { /* Preview does nothing */ }
        )
    }
}
