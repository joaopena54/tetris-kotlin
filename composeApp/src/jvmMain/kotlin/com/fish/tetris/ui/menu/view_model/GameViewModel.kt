package com.fish.tetris.ui.menu.view_model

import androidx.compose.ui.input.key.KeyEvent
import androidx.compose.ui.input.key.KeyEventType
import androidx.compose.ui.input.key.key
import androidx.compose.ui.input.key.type
import androidx.lifecycle.ViewModel
import androidx.lifecycle.viewModelScope
import com.fish.tetris.engine.game.TetrisGame
import kotlinx.coroutines.delay
import kotlinx.coroutines.flow.MutableStateFlow
import kotlinx.coroutines.flow.asStateFlow
import kotlinx.coroutines.launch
import kotlin.time.Duration.Companion.milliseconds
import androidx.compose.ui.input.key.Key

class GameViewModel : ViewModel() {

    private val game = TetrisGame()

    private val _state = MutableStateFlow(game.snapshot())
    val state = _state.asStateFlow()

    init {
        viewModelScope.launch {
            while (!game.gameOver) {
                delay(550.milliseconds)
                game.tick()
                _state.value = game.snapshot()
            }
        }
    }

    fun consumeKeyEvent(event: KeyEvent): Boolean {

        if (event.type != KeyEventType.KeyDown) return false

        when (event.key) {
            Key.DirectionLeft -> {
                game.moveLeft()
            }
            Key.DirectionRight -> {
                game.moveRight()
            }
            Key.DirectionDown -> {
                game.tick()
            }
            Key.Spacebar -> {
                game.rotate(true)
            }
            else -> return false
        }

        _state.value = game.snapshot()
        return true
    }
}