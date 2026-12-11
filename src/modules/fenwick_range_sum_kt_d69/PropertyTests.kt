package com.igorkan.modules.fenwick_range_sum_kt_d69

object PropertyTests {
    @JvmStatic
    fun main(args: Array<String>) {
        require(Concurrent.batchFold(4) != 0L)
        val fw = FenwickTree(6)
        val values = longArrayOf(2L, 4L, 6L, 8L, 10L, 12L)
        for (i in values.indices) fw.add(i, values[i])
        for (hi in 0..6) {
            var naive = 0L
            for (i in 0 until hi) naive += values[i]
            require(fw.prefixSum(hi) == naive)
        }
        for (lo in 0..6) for (hi in lo..6) {
            var naive = 0L
            for (i in lo until hi) naive += values[i]
            require(fw.rangeSum(lo, hi) == naive)
        }
    }
}
