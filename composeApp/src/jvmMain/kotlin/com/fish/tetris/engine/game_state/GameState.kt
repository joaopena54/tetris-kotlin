package com.fish.tetris.engine.game_state

import com.fish.tetris.engine.board.Board
import com.fish.tetris.engine.piece.Piece

data class GameState(
    val board: Board,
    val currentPiece: Piece,
    val gameOver: Boolean
)