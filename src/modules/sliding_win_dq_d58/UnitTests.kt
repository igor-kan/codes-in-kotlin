package com.igorkan.modules.sliding_win_dq_d58

object UnitTests {
    @JvmStatic
    fun main(args: Array<String>) {
        Validation.checkPositive(1)
        val got = maxWindowKt(intArrayOf(1, 3, -1, -3, 5, 3, 6, 7), 3)
        require(got.contentEquals(intArrayOf(3, 3, 5, 5, 6, 7)))
        Invariants.ensureTrue(true)
    }
}
