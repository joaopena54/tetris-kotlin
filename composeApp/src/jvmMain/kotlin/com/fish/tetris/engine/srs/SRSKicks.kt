package com.fish.tetris.engine.srs

import com.fish.tetris.engine.piece.Rotation
import com.fish.tetris.engine.piece.Tetromino

object SRSKicks {

    val JLSTZ: Map<Pair<Rotation, Rotation>, List<Offset>> = mapOf(
        (Rotation.SPAWN to Rotation.RIGHT) to listOf(
            Offset(0,0),
            Offset(-1,0),
            Offset(-1,1),
            Offset(0,-2),
            Offset(-1,-2)
        ),
        (Rotation.RIGHT to Rotation.SPAWN) to listOf(
            Offset(0,0),
            Offset(1,0),
            Offset(1,-1),
            Offset(0,2),
            Offset(1,2)
        ),
            (Rotation.RIGHT to Rotation.UPSIDE_DOWN) to listOf(
            Offset(0,0),
            Offset(1,0),
            Offset(1,-1),
            Offset(0,2),
            Offset(1,2)
        ),
        (Rotation.UPSIDE_DOWN to Rotation.RIGHT) to listOf(
            Offset(0,0),
            Offset(-1,0),
            Offset(-1,1),
            Offset(0,-2),
            Offset(-1,-2)
        ),
        (Rotation.UPSIDE_DOWN to Rotation.LEFT) to listOf(
            Offset(0,0),
            Offset(1,0),
            Offset(1,1),
            Offset(0,-2),
            Offset(1,-2)
        ),
        (Rotation.LEFT to Rotation.UPSIDE_DOWN) to listOf(
            Offset(0,0),
            Offset(-1,0),
            Offset(-1,-1),
            Offset(0,2),
            Offset(-1,2)
        ),
        (Rotation.LEFT to Rotation.SPAWN) to listOf(
            Offset(0,0),
            Offset(-1,0),
            Offset(-1,-1),
            Offset(0,2),
            Offset(-1,2)
        ),
        (Rotation.SPAWN to Rotation.LEFT) to listOf(
            Offset(0,0),
            Offset(1,0),
            Offset(1,1),
            Offset(0,-2),
            Offset(1,-2)
        )
    )

    val I: Map<Pair<Rotation, Rotation>, List<Offset>> = mapOf(
        (Rotation.SPAWN to Rotation.RIGHT) to listOf(
            Offset(0,0),
            Offset(-2,0),
            Offset(1,0),
            Offset(-2,-1),
            Offset(1,2)
        ),
        (Rotation.RIGHT to Rotation.SPAWN) to listOf(
            Offset(0,0),
            Offset(2,0),
            Offset(-1,0),
            Offset(2,1),
            Offset(-1,-2)
        ),
        (Rotation.RIGHT to Rotation.UPSIDE_DOWN) to listOf(
            Offset(0,0),
            Offset(-1,0),
            Offset(2,0),
            Offset(-1,2),
            Offset(2,-1)
        ),
        (Rotation.UPSIDE_DOWN to Rotation.RIGHT) to listOf(
            Offset(0,0),
            Offset(1,0),
            Offset(-2,0),
            Offset(1,-2),
            Offset(-2,1)
        ),
        (Rotation.UPSIDE_DOWN to Rotation.LEFT) to listOf(
            Offset(0,0),
            Offset(2,0),
            Offset(-1,0),
            Offset(2,1),
            Offset(-1,-2)
        ),
        (Rotation.LEFT to Rotation.UPSIDE_DOWN) to listOf(
            Offset(0,0),
            Offset(-2,0),
            Offset(1,0),
            Offset(-2,-1),
            Offset(1,2)
        ),
        (Rotation.LEFT to Rotation.SPAWN) to listOf(
            Offset(0,0),
            Offset(1,0),
            Offset(-2,0),
            Offset(1,-2),
            Offset(-2,1)
        ),
        (Rotation.SPAWN to Rotation.LEFT) to listOf(
            Offset(0,0),
            Offset(-1,0),
            Offset(2,0),
            Offset(-1,2),
            Offset(2,-1)
        )
    )

    operator fun get(
        type: Tetromino,
        from: Rotation,
        to: Rotation
    ): List<Offset> {
        val key = from to to

        //TODO solve this empty list
        return when (type) {
            Tetromino.I -> I[key]
            else -> JLSTZ[key]
        } ?: emptyList()
    }
}