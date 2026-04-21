package com.fish.tetris.engine.game

import com.fish.tetris.engine.bag.TetrominoBag
import com.fish.tetris.engine.board.Board
import com.fish.tetris.engine.game_state.GameState
import com.fish.tetris.engine.piece.Piece
import com.fish.tetris.engine.piece.RotationResult
import com.fish.tetris.engine.piece.pieceOf
import com.fish.tetris.engine.srs.SRSKicks

const val WIDTH = 10
const val HEIGHT = 20

class TetrisGame() {

    val board: Board = Board(WIDTH, HEIGHT)
    val bag: TetrominoBag = TetrominoBag()
    var currentPiece: Piece
    var gameOver: Boolean = false

    init {
        currentPiece = pieceOf(bag.next())
    }

    fun tick() {

        if (!canMove(0, 1)) {
            board.place(currentPiece.type, currentPiece.currentShape(), currentPiece.x, currentPiece.y)
            board.verifyLines()

            if (board.isSpawnBlocked()) {
                gameOver = true
                return
            }

            spawnTetromino()
            return
        }

        currentPiece.moveDown()

    }

    fun moveLeft() {

        if (!canMove(-1, 0)) return
        currentPiece.moveLeft()

    }

    fun moveRight() {

        if (!canMove(1, 0)) return
        currentPiece.moveRight()

    }

    fun rotate(clockwise: Boolean) {

        val rotationResult = tryRotate(clockwise)

        if (rotationResult != null) {
            applyRotation(rotationResult)
        }

    }

    private fun canMove(dx: Int, dy: Int): Boolean {
        val shape = currentPiece.currentShape()
        val newX = currentPiece.x + dx
        val newY = currentPiece.y + dy
        return board.canPlace(shape, newX, newY)
    }

    private fun tryRotate(clockwise: Boolean): RotationResult? {

        val from = currentPiece.rotation
        val to = if (clockwise) from.nextCW() else from.nextCCW()

        val rotatedShape = currentPiece.afterRotationShape(clockwise)
        val kicks = SRSKicks[currentPiece.type, from, to]

        for (kick in kicks) {

            val newX = currentPiece.x + kick.x
            val newY = currentPiece.y + kick.y

            if (board.canPlace(rotatedShape, newX, newY)) {
                return RotationResult(
                    shape = rotatedShape,
                    rotation = to,
                    x = newX,
                    y = newY
                )
            }
        }

        return null
    }

    private fun applyRotation(result: RotationResult) {
        currentPiece.rotation = result.rotation
        currentPiece.x = result.x
        currentPiece.y = result.y
    }


    fun spawnTetromino() {
        currentPiece = pieceOf(bag.next())
    }

    fun snapshot(): GameState {
        return GameState(
            board = board,
            currentPiece = currentPiece.copy(),
            gameOver = gameOver
        )
    }
}