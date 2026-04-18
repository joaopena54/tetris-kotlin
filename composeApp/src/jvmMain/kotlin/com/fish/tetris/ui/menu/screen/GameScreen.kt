package com.fish.tetris.ui.menu.screen

import androidx.compose.foundation.Canvas
import androidx.compose.foundation.background
import androidx.compose.foundation.layout.Box
import androidx.compose.foundation.layout.fillMaxSize
import androidx.compose.runtime.Composable
import androidx.compose.ui.Modifier
import androidx.compose.ui.geometry.Offset
import androidx.compose.ui.graphics.Brush
import androidx.compose.ui.graphics.Color
import com.fish.tetris.engine.game.TetrisGame

private val ReloadCyan = Color(0xFF51EEFC)
private val ReloadSea = Color(0xFF6D9AC7)
private val ReloadBgTop = Color(0xFF0C2248)
private val ReloadBgMid = Color(0xFF143A72)
private val ReloadBgBottom = Color(0xFF061428)
private val ReloadInk = Color(0xFF303030)

@Composable
fun GameScreen (game: TetrisGame) {

    val bgBrush = Brush.verticalGradient(
        0f to ReloadBgTop,
        0.42f to ReloadBgMid,
        1f to ReloadBgBottom,
    )

    Box(
        modifier = Modifier
            .fillMaxSize()
            .background(bgBrush),
    ) {
        Canvas(Modifier.fillMaxSize()) {
            val w = size.width
            val h = size.height

            drawCircle(
                brush = Brush.radialGradient(
                    colors = listOf(ReloadCyan.copy(alpha = 0.22f), Color.Transparent),
                    center = Offset(w * 0.52f, -h * 0.02f),
                    radius = w * 0.85f,
                ),
                radius = w * 0.85f,
                center = Offset(w * 0.52f, -h * 0.02f),
            )
            drawCircle(
                brush = Brush.radialGradient(
                    colors = listOf(Color.White.copy(alpha = 0.1f), Color.Transparent),
                    center = Offset(w * 0.2f, h * 0.18f),
                    radius = w * 0.35f,
                ),
                radius = w * 0.35f,
                center = Offset(w * 0.2f, h * 0.18f),
            )
        }
    }
}