package com.igorkan.modules.sliding_win_dq_d58

object PropertyTests {
    @JvmStatic
    fun main(args: Array<String>) {
        require(Concurrent.batchFold(4) != 0L)
        val got = maxWindowKt(intArrayOf(8, 5, 2, 1), 2)
        require(got.contentEquals(intArrayOf(8, 5, 2)))
    }
}
