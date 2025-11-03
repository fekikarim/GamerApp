package com.example.gamerapp.ui.screens

import androidx.compose.foundation.background
import androidx.compose.foundation.border
import androidx.compose.foundation.layout.*
import androidx.compose.foundation.shape.RoundedCornerShape
import androidx.compose.foundation.text.BasicTextField
import androidx.compose.foundation.text.KeyboardOptions
import androidx.compose.material.icons.Icons
import androidx.compose.material.icons.automirrored.filled.ArrowBack
import androidx.compose.material3.*
import androidx.compose.runtime.*
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.focus.FocusRequester
import androidx.compose.ui.focus.focusRequester
import androidx.compose.ui.graphics.Color
import androidx.compose.ui.text.TextStyle
import androidx.compose.ui.text.font.FontWeight
import androidx.compose.ui.text.input.KeyboardType
import androidx.compose.ui.text.style.TextAlign
import androidx.compose.ui.unit.dp
import androidx.compose.ui.unit.sp
import com.example.gamerapp.ui.theme.Primary
import com.example.gamerapp.ui.theme.Secondary
import com.example.gamerapp.ui.theme.White
import kotlinx.coroutines.delay

@OptIn(ExperimentalMaterial3Api::class)
@Composable
fun OTPValidationScreen(
    email: String,
    expectedCode: String,
    onNavigateBack: () -> Unit,
    onNavigateToResetPassword: () -> Unit,
    onShowSnackbar: (String) -> Unit
) {
    var code1 by remember { mutableStateOf("") }
    var code2 by remember { mutableStateOf("") }
    var code3 by remember { mutableStateOf("") }
    var code4 by remember { mutableStateOf("") }

    val focusRequester1 = remember { FocusRequester() }
    val focusRequester2 = remember { FocusRequester() }
    val focusRequester3 = remember { FocusRequester() }
    val focusRequester4 = remember { FocusRequester() }

    LaunchedEffect(Unit) {
        delay(300)
        focusRequester1.requestFocus()
    }

    Box(
        modifier = Modifier
            .fillMaxSize()
            .background(White)
    ) {
        Column(
            modifier = Modifier.fillMaxSize()
        ) {
            // Top Bar
            TopAppBar(
                title = { },
                navigationIcon = {
                    IconButton(onClick = onNavigateBack) {
                        Icon(
                            Icons.AutoMirrored.Filled.ArrowBack,
                            contentDescription = "Back",
                            tint = White
                        )
                    }
                },
                colors = TopAppBarDefaults.topAppBarColors(
                    containerColor = Primary
                )
            )

            Column(
                modifier = Modifier
                    .fillMaxWidth()
                    .padding(24.dp),
                horizontalAlignment = Alignment.CenterHorizontally
            ) {
                Spacer(modifier = Modifier.height(32.dp))

                // Title
                Text(
                    text = "OTP Validation",
                    fontSize = 28.sp,
                    fontWeight = FontWeight.Bold,
                    color = Secondary
                )

                Spacer(modifier = Modifier.height(16.dp))

                // Subtitle
                Text(
                    text = "Enter the verification code sent to $email",
                    fontSize = 14.sp,
                    color = Color.Gray,
                    textAlign = TextAlign.Center
                )

                Spacer(modifier = Modifier.height(48.dp))

                // OTP Input Fields with Auto-Focus
                Row(
                    modifier = Modifier.fillMaxWidth(),
                    horizontalArrangement = Arrangement.SpaceEvenly
                ) {
                    OtpTextFieldWithFocus(
                        value = code1,
                        onValueChange = {
                            if (it.length <= 1 && it.all { char -> char.isDigit() }) {
                                code1 = it
                                if (it.isNotEmpty()) {
                                    focusRequester2.requestFocus()
                                }
                            }
                        },
                        focusRequester = focusRequester1,
                        modifier = Modifier.weight(1f)
                    )
                    Spacer(modifier = Modifier.width(12.dp))
                    OtpTextFieldWithFocus(
                        value = code2,
                        onValueChange = {
                            if (it.length <= 1 && it.all { char -> char.isDigit() }) {
                                code2 = it
                                if (it.isNotEmpty()) {
                                    focusRequester3.requestFocus()
                                } else if (it.isEmpty()) {
                                    focusRequester1.requestFocus()
                                }
                            }
                        },
                        focusRequester = focusRequester2,
                        modifier = Modifier.weight(1f)
                    )
                    Spacer(modifier = Modifier.width(12.dp))
                    OtpTextFieldWithFocus(
                        value = code3,
                        onValueChange = {
                            if (it.length <= 1 && it.all { char -> char.isDigit() }) {
                                code3 = it
                                if (it.isNotEmpty()) {
                                    focusRequester4.requestFocus()
                                } else if (it.isEmpty()) {
                                    focusRequester2.requestFocus()
                                }
                            }
                        },
                        focusRequester = focusRequester3,
                        modifier = Modifier.weight(1f)
                    )
                    Spacer(modifier = Modifier.width(12.dp))
                    OtpTextFieldWithFocus(
                        value = code4,
                        onValueChange = {
                            if (it.length <= 1 && it.all { char -> char.isDigit() }) {
                                code4 = it
                                if (it.isEmpty()) {
                                    focusRequester3.requestFocus()
                                }
                            }
                        },
                        focusRequester = focusRequester4,
                        modifier = Modifier.weight(1f)
                    )
                }

                Spacer(modifier = Modifier.height(32.dp))

                // Verify Button
                Button(
                    onClick = {
                        val enteredCode = code1 + code2 + code3 + code4
                        if (enteredCode.length == 4) {
                            if (enteredCode == expectedCode) {
                                onNavigateToResetPassword()
                            } else {
                                onShowSnackbar("Invalid verification code!")
                            }
                        } else {
                            onShowSnackbar("Please enter complete code!")
                        }
                    },
                    modifier = Modifier
                        .fillMaxWidth()
                        .height(56.dp),
                    colors = ButtonDefaults.buttonColors(containerColor = Primary),
                    shape = RoundedCornerShape(28.dp)
                ) {
                    Text(
                        "Verify",
                        color = White,
                        fontSize = 18.sp,
                        fontWeight = FontWeight.Bold
                    )
                }

                Spacer(modifier = Modifier.height(24.dp))

                // Resend Code
                TextButton(onClick = {
                    onShowSnackbar("Coming soon")
                }) {
                    Text(
                        "Resend Code",
                        color = Primary,
                        fontSize = 14.sp,
                        fontWeight = FontWeight.Bold
                    )
                }
            }
        }
    }
}

@Composable
fun OtpTextFieldWithFocus(
    value: String,
    onValueChange: (String) -> Unit,
    focusRequester: FocusRequester,
    modifier: Modifier = Modifier
) {
    BasicTextField(
        value = value,
        onValueChange = onValueChange,
        modifier = modifier
            .aspectRatio(1f)
            .focusRequester(focusRequester)
            .border(
                width = 2.dp,
                color = if (value.isEmpty()) Color.LightGray else Primary,
                shape = RoundedCornerShape(8.dp)
            )
            .padding(8.dp),
        textStyle = TextStyle(
            fontSize = 24.sp,
            fontWeight = FontWeight.Bold,
            color = Secondary,
            textAlign = TextAlign.Center
        ),
        keyboardOptions = KeyboardOptions(keyboardType = KeyboardType.Number),
        singleLine = true,
        decorationBox = { innerTextField ->
            Box(
                contentAlignment = Alignment.Center,
                modifier = Modifier.fillMaxSize()
            ) {
                if (value.isEmpty()) {
                    Text(
                        text = "―",
                        fontSize = 24.sp,
                        color = Color.LightGray
                    )
                }
                innerTextField()
            }
        }
    )
}