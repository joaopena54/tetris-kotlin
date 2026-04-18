package com.fish.tetris.engine.bag

import com.fish.tetris.engine.piece.Tetromino

class TetrominoBag {

    private val bag = mutableListOf<Tetromino>()

    fun next(): Tetromino {
        if (bag.isEmpty()) {
            bag.addAll(Tetromino.entries)
            bag.shuffle()
        }
        return bag.removeAt(0)
    }
}