
package com.example.ternakku

import android.os.Bundle
import androidx.activity.ComponentActivity
import androidx.activity.compose.setContent
import androidx.lifecycle.ViewModelProvider
import androidx.lifecycle.compose.collectAsStateWithLifecycle
import androidx.compose.runtime.*
import androidx.compose.material3.MaterialTheme
import com.example.ternakku.ui.screen.auth.LoginScreen
import com.example.ternakku.ui.screen.auth.RegisterScreen
import com.example.ternakku.ui.screen.home.HomeScreen
import com.example.ternakku.viewmodel.AuthViewModel
import com.example.ternakku.viewmodel.HewanViewModel

class MainActivity : ComponentActivity() {

    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)

        val authViewModel = ViewModelProvider(this)[
            AuthViewModel::class.java
        ]

        val hewanViewModel = ViewModelProvider(this)[
            HewanViewModel::class.java
        ]

        setContent {
            MaterialTheme {
                val authState by authViewModel.uiState
                    .collectAsStateWithLifecycle()

                var showRegister by remember {
                    mutableStateOf(false)
                }

                if (authState.token.isNullOrBlank()) {
                    if (showRegister) {
                        RegisterScreen(
                            state = authState,
                            onRegister = { username, email, password ->
                                authViewModel.register(
                                    username,
                                    email,
                                    password
                                )
                            },
                            onBack = {
                                showRegister = false
                                authViewModel.clearFeedback()
                            }
                        )
                    } else {
                        LoginScreen(
                            state = authState,
                            onLogin = { email, password ->
                                authViewModel.login(email, password)
                            },
                            onRegisterClick = {
                                showRegister = true
                                authViewModel.clearFeedback()
                            }
                        )
                    }
                } else {
                    HomeScreen(
                        token = authState.token!!,
                        username = authState.username,
                        viewModel = hewanViewModel,
                        onLogout = {
                            authViewModel.logout()
                        }
                    )
                }
            }
        }
    }
}
