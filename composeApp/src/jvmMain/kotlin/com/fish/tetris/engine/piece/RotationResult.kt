package com.fish.tetris.engine.piece

data class RotationResult(
    val shape: Array<IntArray>,
    val rotation: Rotation,
    val x: Int,
    val y: Int
) {
    override fun equals(other: Any?): Boolean {
        if (this === other) return true
        if (javaClass != other?.javaClass) return false

        other as RotationResult

        if (x != other.x) return false
        if (y != other.y) return false
        if (!shape.contentDeepEquals(other.shape)) return false
        if (rotation != other.rotation) return false

        return true
    }

    override fun hashCode(): Int {
        var result = x
        result = 31 * result + y
        result = 31 * result + shape.contentDeepHashCode()
        result = 31 * result + rotation.hashCode()
        return result
    }
}