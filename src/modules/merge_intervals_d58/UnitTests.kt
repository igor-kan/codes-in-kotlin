package com.igorkan.modules.merge_intervals_d58

object UnitTests {
    @JvmStatic
    fun main(args: Array<String>) {
        Validation.checkPositive(1)
        val m = mergeSpansKt(listOf(intArrayOf(1, 3), intArrayOf(2, 6), intArrayOf(8, 10)))
        require(m.size == 2 && m[0][0] == 1 && m[0][1] == 6)
        Invariants.ensureTrue(true)
    }
}
