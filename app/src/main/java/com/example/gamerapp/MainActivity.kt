package com.example.gamerapp

import android.content.Intent
import android.os.Bundle
import androidx.activity.ComponentActivity
import androidx.activity.compose.setContent
import androidx.activity.enableEdgeToEdge
import androidx.compose.foundation.layout.Box
import androidx.compose.foundation.layout.fillMaxSize
import androidx.compose.foundation.layout.padding
import androidx.compose.material3.MaterialTheme
import androidx.compose.material3.Scaffold
import androidx.compose.material3.Snackbar
import androidx.compose.material3.SnackbarHost
import androidx.compose.material3.SnackbarHostState
import androidx.compose.material3.Surface
import androidx.compose.runtime.Composable
import androidx.compose.runtime.getValue
import androidx.compose.runtime.mutableStateOf
import androidx.compose.runtime.remember
import androidx.compose.runtime.rememberCoroutineScope
import androidx.compose.runtime.setValue
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.platform.LocalContext
import com.example.gamerapp.ui.screens.ForgotPasswordScreen
import com.example.gamerapp.ui.screens.LoginScreen
import com.example.gamerapp.ui.screens.OTPValidationScreen
import com.example.gamerapp.ui.screens.RegisterScreen
import com.example.gamerapp.ui.screens.ResetPasswordScreen
import com.example.gamerapp.ui.screens.VerificationScreen
import com.example.gamerapp.ui.theme.GamerAppTheme
import com.example.gamerapp.ui.theme.Secondary
import com.example.gamerapp.ui.theme.White
import kotlinx.coroutines.launch

class MainActivity : ComponentActivity() {
    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
        enableEdgeToEdge()
        setContent {
            GamerAppTheme {
                Surface(
                    modifier = Modifier.fillMaxSize(),
                    color = MaterialTheme.colorScheme.background
                ) {
                    GamerApp()
                }
            }
        }
    }
}

@Composable
fun GamerApp() {
    var currentScreen by remember { mutableStateOf("login") }
    var userEmail by remember { mutableStateOf("") }
    var expectedOTPCode by remember { mutableStateOf("") }

    val snackbarHostState = remember { SnackbarHostState() }
    val scope = rememberCoroutineScope()
    val context = LocalContext.current

    Scaffold(
        snackbarHost = {
            SnackbarHost(
                hostState = snackbarHostState,
                snackbar = { data ->
                    Snackbar(
                        snackbarData = data,
                        containerColor = Secondary,
                        contentColor = White
                    )
                }
            )
        }
    ) { padding ->
        Box(
            modifier = Modifier
                .fillMaxSize()
                .padding(padding)
        ) {
            when (currentScreen) {
                "login" -> LoginScreen(
                    onNavigateToRegister = { currentScreen = "register" },
                    onNavigateToForgotPassword = { currentScreen = "forgotPassword" },
                    onLoginSuccess = {
                        // Navigate to HomeActivity
                        val intent = Intent(context, HomeActivity::class.java)
                        context.startActivity(intent)
                        (context as? ComponentActivity)?.finish()
                    }
                )
                "register" -> RegisterScreen(
                    onNavigateToLogin = { currentScreen = "login" },
                    onNavigateToVerification = { email ->
                        userEmail = email
                        currentScreen = "verification"
                    }
                )
                "verification" -> VerificationScreen(
                    email = userEmail,
                    onNavigateBack = { currentScreen = "register" }
                )
                "forgotPassword" -> ForgotPasswordScreen(
                    onNavigateBack = { currentScreen = "login" },
                    onNavigateToOTP = { email, code ->
                        userEmail = email
                        expectedOTPCode = code
                        currentScreen = "otpValidation"
                    },
                    onShowSnackbar = { message ->
                        scope.launch {
                            snackbarHostState.showSnackbar(message)
                        }
                    }
                )
                "otpValidation" -> OTPValidationScreen(
                    email = userEmail,
                    expectedCode = expectedOTPCode,
                    onNavigateBack = { currentScreen = "forgotPassword" },
                    onNavigateToResetPassword = { currentScreen = "resetPassword" },
                    onShowSnackbar = { message ->
                        scope.launch {
                            snackbarHostState.showSnackbar(message)
                        }
                    }
                )
                "resetPassword" -> ResetPasswordScreen(
                    onNavigateToLogin = {
                        // Clear the stack and go back to login
                        currentScreen = "login"
                        userEmail = ""
                        expectedOTPCode = ""
                    },
                    onShowSnackbar = { message ->
                        scope.launch {
                            snackbarHostState.showSnackbar(message)
                        }
                    }
                )
            }
        }
    }
}