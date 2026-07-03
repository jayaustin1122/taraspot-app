package com.projects.taraspot

import android.os.Bundle
import androidx.activity.ComponentActivity
import androidx.activity.compose.setContent
import androidx.activity.enableEdgeToEdge
import com.projects.auth.presentation.SignInScreen
import com.projects.auth.presentation.SignInViewModel
import org.koin.compose.viewmodel.koinViewModel

class MainActivity : ComponentActivity() {
    override fun onCreate(savedInstanceState: Bundle?) {
        enableEdgeToEdge()
        super.onCreate(savedInstanceState)

        setContent {
            val viewModel: SignInViewModel = koinViewModel()
            SignInScreen(viewModel = viewModel)
        }
    }
}