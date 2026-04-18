package com.fish.tetris.engine.piece

fun copyShape(shape: Array<IntArray>): Array<IntArray> =
    Array(shape.size) { row -> shape[row].clone() }

fun pieceOf(type: Tetromino, x: Int = 4, y: Int = 23): Piece =
    Piece(x, y, type)