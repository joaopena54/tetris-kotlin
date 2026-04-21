package com.fish.tetris.engine.board

import com.fish.tetris.engine.piece.Tetromino

const val spawnSize = 4

class Board (val width: Int = 10, val visibleHeight: Int = 20) {

    private val height = visibleHeight + spawnSize

    private val grid: Array<Array<Cell>> =
        Array(height) { Array(width) { Cell.EMPTY } }

    fun verifyLines() {
        for (line in grid) {
            if (isRowFull(line)) {
                clearLine(grid.indexOf(line))
            }
        }
    }

    private fun isRowFull(row: Array<Cell>): Boolean {
        return row.all { it != Cell.EMPTY }
    }

    private fun clearLine(row: Int) {

        for (y in row downTo 1) {
            grid[y] = grid[y - 1].clone()
        }

        grid[0] = Array(width) { Cell.EMPTY }

    }

    fun isCellFilled(x: Int, y: Int): Boolean {

        return grid[y][x] != Cell.EMPTY

    }

    fun cellAt(x: Int, y: Int): Cell = grid[y][x]

    fun isSpawnBlocked(): Boolean {
        val hiddenRows = spawnSize

        for (y in 0 until hiddenRows) {
            for (x in 0 until width) {
                if (grid[y][x] != Cell.EMPTY) return true
            }
        }

        return false
    }

    fun canPlace(  shape: Array<IntArray>, newX: Int, newY: Int): Boolean {

        for (row in shape.indices) {
            for (col in shape[row].indices) {

                if (shape[row][col] == 0) continue

                val x = newX + col
                val y = newY + row

                if (!isValidPosition(x, y)) return false
            }
        }

        return true

    }

    fun place(type: Tetromino, shape: Array<IntArray>, x: Int, y: Int) {

        /*
        TODO theres a better way to do this . but it will likely create high coupling
        between tetromino and cell . check if its worth
         */

        val cell = when (type) {
            Tetromino.O -> Cell.O
            Tetromino.I -> Cell.I
            Tetromino.J -> Cell.J
            Tetromino.L -> Cell.L
            Tetromino.S -> Cell.S
            Tetromino.T -> Cell.T
            Tetromino.Z -> Cell.Z
        }

        for (row in shape.indices) {
            for (col in shape[row].indices) {

                if (shape[row][col] == 0) continue

                val boardX = x + col
                val boardY = y + row

                if (boardX in 0 until width && boardY in 0 until height) {
                    grid[boardY][boardX] = cell
                }
            }
        }

    }

    private fun isValidPosition(x: Int, y: Int): Boolean {
        if (x !in 0 until width) return false
        if (y >= height) return false
        if (y >= 0 && isCellFilled(x, y)) return false

        return true
    }

    /** Rows `0 .. visibleHeight + spawnSize - 1` (hidden buffer on top), columns `0 .. width - 1`. */
    fun debugAsciiLocked(): String {
        val totalH = visibleHeight + spawnSize
        return buildString {
            append("cols→ ")
            appendLine((0 until width).joinToString("") { it.toString() })
            for (y in 0 until totalH) {
                append(y.toString().padStart(2))
                append(' ')
                for (x in 0 until width) {
                    append(cellAt(x, y).toDebugChar())
                }
                appendLine()
            }
        }
    }
}

private fun Cell.toDebugChar(): Char = when (this) {
    Cell.EMPTY -> '.'
    Cell.I -> 'I'
    Cell.O -> 'O'
    Cell.T -> 'T'
    Cell.S -> 'S'
    Cell.Z -> 'Z'
    Cell.J -> 'J'
    Cell.L -> 'L'
}