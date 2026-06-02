package com.example.ui.components

import androidx.compose.foundation.Canvas
import androidx.compose.foundation.layout.fillMaxSize
import androidx.compose.runtime.Composable
import androidx.compose.runtime.getValue
import androidx.compose.runtime.remember
import androidx.compose.ui.Modifier
import androidx.compose.ui.geometry.Offset
import androidx.compose.ui.graphics.Color
import androidx.compose.ui.graphics.drawscope.Stroke
import androidx.compose.animation.core.*

@Composable
fun WaterMirrorBackground() {
    val infiniteTransition = rememberInfiniteTransition(label = "water")
    
    // Wave animation state
    val waveScale by infiniteTransition.animateFloat(
        initialValue = 0f,
        targetValue = 2f,
        animationSpec = infiniteRepeatable(
            animation = tween(4000, easing = LinearEasing),
            repeatMode = RepeatMode.Restart
        ), label = "wave"
    )

    Canvas(modifier = Modifier.fillMaxSize()) {
        val center = Offset(size.width / 2, size.height / 2)
        
        // Draw multiple waves
        for (i in 1..3) {
            val alpha = (1f - (waveScale / 2f)) * (0.3f / i)
            drawCircle(
                color = Color(0, 229, 255).copy(alpha = alpha),
                radius = (size.minDimension / 2) * (waveScale * (i * 0.3f)),
                center = center,
                style = Stroke(width = 2f)
            )
        }
    }
}
