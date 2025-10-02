package com.example.appgamer

import android.os.Bundle
import androidx.activity.ComponentActivity
import androidx.activity.compose.setContent
import androidx.compose.material3.MaterialTheme
import androidx.compose.material3.Surface
import androidx.navigation.compose.NavHost
import androidx.navigation.compose.composable
import androidx.navigation.compose.rememberNavController
import com.example.appgamer.ui.theme.APPGamerTheme

class MainActivity : ComponentActivity() {
    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
        setContent {
            APPGamerTheme {
                Surface(color = MaterialTheme.colorScheme.background) {
                    val navController = rememberNavController()

                    NavHost(
                        navController = navController,
                        startDestination = "login"
                    ) {
                        // LOGIN SCREEN
                        composable("login") {
                            LoginScreen(
                                onForgotPassword = { navController.navigate("forgot") },
                                onRegisterNow = { navController.navigate("signup") },
                                onLogin = { /* TODO: handle login */ },
                                onGoogleLogin = { /* TODO */ },
                                onFacebookLogin = { /* TODO */ }
                            )
                        }

                        composable("signup") {
                            SignUpScreen(
                                onBackOrSubmit = {
                                    navController.popBackStack("login", inclusive = false)
                                }
                            )
                        }

                        composable("forgot") {
                            ForgotPasswordScreen(
                                onNavigateToOTP = { code ->
                                    navController.navigate("otp/$code")
                                }
                            )
                        }

                        composable("otp/{code}") { backStackEntry ->
                            val correctCode = backStackEntry.arguments?.getString("code") ?: "1234"
                            OTPValidationScreen(
                                correctCode = correctCode,
                                onVerified = {
                                    navController.navigate("reset")
                                }
                            )
                        }

                        composable("reset") {
                            ResetPasswordScreen(
                                onSubmit = {
                                    navController.popBackStack("login", inclusive = false)
                                }
                            )
                        }
                    }
                }
            }
        }
    }
}
