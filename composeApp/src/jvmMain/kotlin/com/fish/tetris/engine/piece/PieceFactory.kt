package com.fish.tetris.engine.piece

fun copyShape(shape: Array<IntArray>): Array<IntArray> =
    Array(shape.size) { row -> shape[row].clone() }

/**
 * [y] is the piece origin (top-left of the 4×4 matrix). The board stores
 * [visibleHeight + spawnSize] rows with indices `0 .. visibleHeight + spawnSize - 1` (e.g. 0..23).
 * The O piece occupies matrix rows 1–2, so `y = 23` would write to row 24 → crash.
 * Spawn high enough that every tetromino in spawn rotation fits.
 */
fun pieceOf(type: Tetromino, x: Int = 4, y: Int = 0): Piece =
    Piece(x, y, type)