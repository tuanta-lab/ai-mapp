package com.tienthong.app.ui.screens.splash

import androidx.compose.foundation.background
import androidx.compose.foundation.layout.Box
import androidx.compose.foundation.layout.fillMaxSize
import androidx.compose.material3.MaterialTheme
import androidx.compose.material3.Text
import androidx.compose.runtime.Composable
import androidx.compose.runtime.LaunchedEffect
import androidx.compose.runtime.getValue
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.text.font.FontWeight
import androidx.compose.ui.unit.sp
import androidx.lifecycle.compose.collectAsStateWithLifecycle
import com.tienthong.app.ui.theme.LocalAppContainer
import kotlinx.coroutines.delay

@Composable
fun SplashScreen(
    onContinueToOnboarding: () -> Unit,
    onContinueToMain: () -> Unit,
) {
    val container = LocalAppContainer.current
    val onboardingDone by container.onboardingPreferences.onboardingComplete.collectAsStateWithLifecycle(
        initialValue = false,
    )

    LaunchedEffect(onboardingDone) {
        delay(900)
        if (onboardingDone) onContinueToMain()
        else onContinueToOnboarding()
    }

    Box(
        modifier = Modifier
            .fillMaxSize()
            .background(MaterialTheme.colorScheme.primaryContainer),
        contentAlignment = Alignment.Center,
    ) {
        Text(
            text = "TiềnThông",
            style = MaterialTheme.typography.headlineLarge,
            fontWeight = FontWeight.Bold,
            fontSize = 32.sp,
            color = MaterialTheme.colorScheme.onPrimaryContainer,
        )
    }
}
