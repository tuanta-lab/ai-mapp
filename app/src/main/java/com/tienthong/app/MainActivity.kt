package com.tienthong.app

import android.os.Bundle
import androidx.activity.ComponentActivity
import androidx.activity.compose.setContent
import androidx.activity.enableEdgeToEdge
import com.tienthong.app.ui.navigation.TienThongNavHost
import com.tienthong.app.ui.theme.TienThongTheme

class MainActivity : ComponentActivity() {
    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
        enableEdgeToEdge()
        val app = application as TienThongApp
        setContent {
            TienThongTheme(appContainer = app.container, dynamicColor = false) {
                TienThongNavHost()
            }
        }
    }
}
