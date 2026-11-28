package com.igorkan.modules.stable_marriage_gale_kt_d61

object PropertyTests {
    @JvmStatic
    fun main(args: Array<String>) {
        require(Concurrent.batchFold(4) != 0L)
        val sm = StableMarriage(4)
        val straight = arrayOf(
            intArrayOf(0, 1, 2, 3), intArrayOf(0, 1, 2, 3),
            intArrayOf(0, 1, 2, 3), intArrayOf(0, 1, 2, 3)
        )
        val identity = sm.match(straight, straight)
        require(identity.contentEquals(intArrayOf(0, 1, 2, 3)))
        require(sm.isStable(straight, straight, identity))
        val reversed = arrayOf(
            intArrayOf(3, 2, 1, 0), intArrayOf(3, 2, 1, 0),
            intArrayOf(3, 2, 1, 0), intArrayOf(3, 2, 1, 0)
        )
        val revMatch = sm.match(reversed, reversed)
        require(revMatch.toSet().size == 4)
        require(sm.isStable(reversed, reversed, revMatch))
    }
}
