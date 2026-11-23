package com.igorkan.modules.merge_intervals_d58

object PropertyTests {
    @JvmStatic
    fun main(args: Array<String>) {
        require(Concurrent.batchFold(4) != 0L)
        val m = mergeSpansKt(listOf(intArrayOf(4, 7), intArrayOf(1, 4)))
        require(m.size == 1 && m[0][0] == 1 && m[0][1] == 7)
    }
}
