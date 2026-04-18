package com.fish.tetris.engine.piece

enum class Rotation {
    SPAWN,
    RIGHT,
    UPSIDE_DOWN,
    LEFT;

    fun nextCW(): Rotation {
        val values = entries
        return values[(ordinal + 1) % 4]
    }

    fun nextCCW(): Rotation {
        val values = entries
        return values[(ordinal + 3) % 4]
    }

}