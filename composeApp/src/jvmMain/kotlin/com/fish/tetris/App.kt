package com.fish.tetris

import androidx.compose.animation.AnimatedVisibility
import androidx.compose.foundation.Image
import androidx.compose.foundation.background
import androidx.compose.foundation.layout.Column
import androidx.compose.foundation.layout.fillMaxSize
import androidx.compose.foundation.layout.fillMaxWidth
import androidx.compose.foundation.layout.safeContentPadding
import androidx.compose.material3.Button
import androidx.compose.material3.MaterialTheme
import androidx.compose.material3.Text
import androidx.compose.runtime.*
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.tooling.preview.Preview
import com.fish.tetris.engine.game.TetrisGame
import com.fish.tetris.ui.game.screen.MenuScreen
import com.fish.tetris.ui.menu.screen.GameScreen
import org.jetbrains.compose.resources.painterResource

import tetris.composeapp.generated.resources.Res
import tetris.composeapp.generated.resources.compose_multiplatform

@Composable
fun App() {
    MaterialTheme {
        var screen by remember { mutableStateOf("menu") }

        when (screen) {
            "menu" -> MenuScreen(
                onStart = { screen = "game" }
            )

            "game" -> GameScreen(
                game = remember { TetrisGame() }
            )
        }
    }
}