package com.fish.tetris.engine.piece

data class Piece(var x: Int = 10,
            var y: Int = 20,
            var type: Tetromino,
            var rotation: Rotation = Rotation.SPAWN
) {

    fun currentShape(): Array<IntArray> {

        return type.shape[rotation.ordinal]
    }

    fun afterRotationShape(clockwise: Boolean) : Array<IntArray> {

        return if (clockwise) type.shape[rotation.nextCW().ordinal] else type.shape[rotation.nextCCW().ordinal]
    }

    fun moveLeft() {

        x--
    }

    fun moveRight() {

        x++
    }

    fun moveDown() {

        y++
    }

}

