package com.fish.tetris.ui.menu.screen

import androidx.compose.foundation.Canvas
import androidx.compose.foundation.background
import androidx.compose.foundation.focusable
import androidx.compose.foundation.layout.Box
import androidx.compose.foundation.layout.fillMaxSize
import androidx.compose.foundation.layout.size
import androidx.compose.runtime.Composable
import androidx.compose.runtime.LaunchedEffect
import androidx.compose.runtime.collectAsState
import androidx.compose.runtime.getValue
import androidx.compose.runtime.remember
import androidx.compose.ui.Modifier
import androidx.compose.ui.focus.FocusRequester
import androidx.compose.ui.focus.focusRequester
import androidx.compose.ui.geometry.Offset
import androidx.compose.ui.geometry.Size
import androidx.compose.ui.graphics.Brush
import androidx.compose.ui.graphics.Color
import androidx.compose.ui.input.key.onPreviewKeyEvent
import androidx.compose.ui.unit.dp
import com.fish.tetris.engine.board.Cell
import com.fish.tetris.engine.board.spawnSize
import com.fish.tetris.engine.piece.Tetromino
import com.fish.tetris.ui.menu.view_model.GameViewModel

private val ReloadCyan = Color(0xFF51EEFC)
private val ReloadSea = Color(0xFF6D9AC7)
private val ReloadBgTop = Color(0xFF0C2248)
private val ReloadBgMid = Color(0xFF143A72)
private val ReloadBgBottom = Color(0xFF061428)
private val ReloadInk = Color(0xFF303030)

@Composable
fun GameScreen () {

    val vm = remember { GameViewModel() }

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
        TetrisBoard(vm = vm)
    }
}

private fun colorFor(cell: Cell): Color = when (cell) {
    Cell.EMPTY -> Color(0xFF101820)
    Cell.I -> Color(0xFF00F0F0)
    Cell.O -> Color(0xFFF0F000)
    Cell.T -> Color(0xFFA000F0)
    Cell.S -> Color(0xFF00F000)
    Cell.Z -> Color(0xFFF00000)
    Cell.J -> Color(0xFF0000F0)
    Cell.L -> Color(0xFFF0A000)
}

private fun cellFor(type: Tetromino): Cell = when (type) {
    Tetromino.O -> Cell.O
    Tetromino.I -> Cell.I
    Tetromino.J -> Cell.J
    Tetromino.L -> Cell.L
    Tetromino.S -> Cell.S
    Tetromino.T -> Cell.T
    Tetromino.Z -> Cell.Z
}

@Composable
fun TetrisBoard(vm: GameViewModel) {

    val state by vm.state.collectAsState()
    val game = state
    val focusRequester = remember { FocusRequester() }


    Canvas(Modifier.size(width = 120.dp, height = 240.dp)
        .focusRequester(focusRequester)
        .focusable()
        .onPreviewKeyEvent { event ->
            vm.consumeKeyEvent(event)
        }

    ) {
        val cols = game.board.width
        val rows = game.board.visibleHeight
        val cellW = size.width / cols
        val cellH = size.height / rows
        val hidden = spawnSize

        for (vy in 0 until rows) {
            val boardY = vy + hidden
            for (x in 0 until cols) {
                val cell = game.board.cellAt(x, boardY)
                drawRect(
                    color = colorFor(cell),
                    topLeft = Offset(x * cellW, vy * cellH),
                    size = Size(cellW, cellH),
                )
            }
        }

        val piece = game.currentPiece
        val shape = piece.currentShape()
        val falling = cellFor(piece.type)
        for (row in shape.indices) {
            for (col in shape[row].indices) {
                if (shape[row][col] == 0) continue
                val bx = piece.x + col
                val by = piece.y + row
                val vy = by - hidden
                if (bx !in 0 until cols || vy !in 0 until rows) continue
                drawRect(
                    color = colorFor(falling),
                    topLeft = Offset(bx * cellW, vy * cellH),
                    size = Size(cellW, cellH),
                )
            }
        }
    }

    LaunchedEffect(Unit) {
        focusRequester.requestFocus()
    }
}
