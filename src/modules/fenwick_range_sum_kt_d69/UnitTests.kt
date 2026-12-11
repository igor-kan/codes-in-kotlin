package com.igorkan.modules.fenwick_range_sum_kt_d69

object UnitTests {
    @JvmStatic
    fun main(args: Array<String>) {
        Validation.checkPositive(1)
        val fw = FenwickTree(5)
        val seed = intArrayOf(1, 3, 5, 7, 9)
        for (i in seed.indices) fw.add(i, seed[i].toLong())
        require(fw.prefixSum(5) == 25L)
        require(fw.rangeSum(1, 4) == 15L)
        fw.add(2, 5L)
        require(fw.rangeSum(2, 3) == 10L)
        Invariants.ensureTrue(true)
    }
}
