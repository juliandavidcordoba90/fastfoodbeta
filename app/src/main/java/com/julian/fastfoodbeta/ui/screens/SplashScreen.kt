package com.julian.fastfoodbeta.ui.screens

import androidx.compose.animation.core.animateFloatAsState
import androidx.compose.animation.core.tween
import androidx.compose.foundation.background
import androidx.compose.foundation.layout.Arrangement
import androidx.compose.foundation.layout.Box
import androidx.compose.foundation.layout.Column
import androidx.compose.foundation.layout.fillMaxSize
import androidx.compose.foundation.layout.padding
import androidx.compose.material3.MaterialTheme
import androidx.compose.material3.Text
import androidx.compose.runtime.Composable
import androidx.compose.runtime.LaunchedEffect
import androidx.compose.runtime.getValue
import androidx.compose.runtime.mutableStateOf
import androidx.compose.runtime.remember
import androidx.compose.runtime.setValue
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.graphics.Brush
import androidx.compose.ui.graphics.Color
import androidx.compose.ui.text.font.FontWeight
import androidx.compose.ui.text.style.TextAlign
import androidx.compose.ui.unit.dp
import kotlinx.coroutines.delay
import com.julian.fastfoodbeta.navigation.Screen
import com.julian.fastfoodbeta.ui.components.FastFoodLogo
import com.julian.fastfoodbeta.ui.theme.DarkBlue40
import com.julian.fastfoodbeta.ui.theme.Orange40
import com.julian.fastfoodbeta.ui.theme.Red40

@Composable
fun SplashScreen(
    isLoggedIn: Boolean,
    onFinished: (String) -> Unit
) {
    val targetRoute = remember(isLoggedIn) {
        if (isLoggedIn) Screen.Home.route else Screen.Login.route
    }

    var startAnimation by remember { mutableStateOf(false) }
    val alpha by animateFloatAsState(
        targetValue = if (startAnimation) 1f else 0f,
        animationSpec = tween(durationMillis = 1200),
        label = "splashAlpha"
    )

    LaunchedEffect(Unit) {
        startAnimation = true
        delay(1700)
        onFinished(targetRoute)
    }

    Box(
        modifier = Modifier
            .fillMaxSize()
            .background(
                Brush.verticalGradient(
                    colors = listOf(Orange40, Red40, DarkBlue40)
                )
            ),
        contentAlignment = Alignment.Center
    ) {
        Column(
            modifier = Modifier
                .padding(24.dp)
                .align(Alignment.Center),
            horizontalAlignment = Alignment.CenterHorizontally,
            verticalArrangement = Arrangement.spacedBy(16.dp)
        ) {
            FastFoodLogo(
                size = 140
            )
            Text(
                text = "FastFood Pasto",
                style = MaterialTheme.typography.displayMedium,
                fontWeight = FontWeight.Bold,
                color = Color.White.copy(alpha = alpha),
                textAlign = TextAlign.Center
            )
            Text(
                text = "Buscando los mejores restaurantes para ti...",
                style = MaterialTheme.typography.bodyLarge,
                color = Color.White.copy(alpha = alpha * 0.8f),
                textAlign = TextAlign.Center
            )
        }
    }
}

