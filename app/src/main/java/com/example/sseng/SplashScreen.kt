package com.example.sseng

import androidx.compose.animation.core.*
import androidx.compose.foundation.background
import androidx.compose.foundation.layout.*
import androidx.compose.material3.MaterialTheme
import androidx.compose.material3.Text
import androidx.compose.runtime.*
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.draw.scale
import androidx.compose.ui.graphics.Color
import androidx.compose.ui.graphics.TransformOrigin
import androidx.compose.ui.graphics.graphicsLayer
import androidx.compose.ui.text.font.FontWeight
import androidx.compose.ui.unit.dp
import androidx.compose.ui.unit.sp
import androidx.navigation.NavController
import kotlinx.coroutines.delay
import kotlin.time.Duration.Companion.milliseconds

@Composable
fun SplashScreen(navController: NavController) {

    // Scale animation for the whole book
    val scale = remember { Animatable(1.5f) }
    
    // Rotation animation for the flipping page
    val pageRotation = remember { Animatable(0f) }

    LaunchedEffect(Unit) {
        // 1. Initial Scale down
        scale.animateTo(
            targetValue = 1f,
            animationSpec = tween(durationMillis = 1000, easing = FastOutSlowInEasing),
        )

        // 2. Continuous Page Flips (approx 4 seconds total)
        repeat(5) {
            pageRotation.snapTo(0f)
            pageRotation.animateTo(
                targetValue = -180f,
                animationSpec = tween(durationMillis = 800, easing = LinearOutSlowInEasing)
            )
        }

        // 3. Final wait and Navigate
        delay(500.milliseconds)
        navController.navigate(Screen.Home.route) {
            popUpTo(Screen.Splash.route) { inclusive = true }
        }
    }

    Box(
        modifier = Modifier
            .fillMaxSize()
            .background(Color(0xFFE3F2FD)),
        contentAlignment = Alignment.Center
    ) {
        Column(
            horizontalAlignment = Alignment.CenterHorizontally
        ) {
            
            Box(
                modifier = Modifier
                    .size(200.dp)
                    .scale(scale.value),
                contentAlignment = Alignment.Center
            ) {
                // Background Base Book (Static)
                Text(
                    text = "📖",
                    fontSize = 120.sp,
                    modifier = Modifier.graphicsLayer {
                        alpha = 0.6f
                    }
                )

                // Flipping Page - Left side of the book center
                // We use a Box to contain the rotating part to pivot from the center
                Box(
                    modifier = Modifier.size(120.dp),
                    contentAlignment = Alignment.Center
                ) {
                    Text(
                        text = if (pageRotation.value < -90f) "📖" else "📘",
                        fontSize = 120.sp,
                        modifier = Modifier.graphicsLayer {
                            rotationY = pageRotation.value
                            // Pivot from the center-left to look like a book spine flip
                            transformOrigin = TransformOrigin(0.5f, 0.5f)
                            cameraDistance = 12f * density
                        }
                    )
                }
            }

            Spacer(modifier = Modifier.height(40.dp))

            // Animated App Name with Fade In
            val alphaAnim by animateFloatAsState(
                targetValue = 1f,
                animationSpec = tween(2000),
                label = "textAlpha"
            )

            Column(
                horizontalAlignment = Alignment.CenterHorizontally,
                modifier = Modifier.graphicsLayer { alpha = alphaAnim }
            ) {
                Text(
                    text = "SS English",
                    style = MaterialTheme.typography.displaySmall,
                    color = Color(0xFF0D47A1),
                    fontWeight = FontWeight.ExtraBold
                )
                
                Spacer(modifier = Modifier.height(8.dp))
                
                Text(
                    text = "Learn English Every Day",
                    style = MaterialTheme.typography.titleMedium,
                    color = Color(0xFF1565C0),
                    fontWeight = FontWeight.Medium
                )
            }
        }
    }
}
