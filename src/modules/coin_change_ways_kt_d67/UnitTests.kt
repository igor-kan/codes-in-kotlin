package com.igorkan.modules.coin_change_ways_kt_d67

object UnitTests {
    @JvmStatic
    fun main(args: Array<String>) {
        Validation.checkPositive(1)
        require(CoinChangeWays.countWays(intArrayOf(1, 2, 5), 5) == 4L)
        require(CoinChangeWays.countWays(intArrayOf(2), 3) == 0L)
        require(CoinChangeWays.countWays(intArrayOf(1), 10) == 1L)
        require(CoinChangeWays.countWays(intArrayOf(1, 2, 5), 0) == 1L)
        Invariants.ensureTrue(true)
    }
}
