package com.example.offlinechat

import android.os.Bundle
import androidx.activity.ComponentActivity
import androidx.activity.compose.setContent
import androidx.activity.viewModels
import com.example.offlinechat.ui.AppViewModel
import com.example.offlinechat.ui.screens.OfflineChatAppScreen
import com.example.offlinechat.ui.theme.OfflineChatTheme

class MainActivity : ComponentActivity() {

    private val viewModel by viewModels<AppViewModel> {
        val app = application as OfflineChatApp
        AppViewModel.Factory(app.repository, app.sendMessageUseCase)
    }

    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
        setContent {
            OfflineChatTheme {
                OfflineChatAppScreen(viewModel)
            }
        }
    }
}
