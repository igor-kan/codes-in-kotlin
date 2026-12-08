package com.igorkan.modules.coin_change_ways_kt_d67

object PropertyTests {
    @JvmStatic
    fun main(args: Array<String>) {
        require(Concurrent.batchFold(4) != 0L)
        require(CoinChangeWays.countWays(intArrayOf(1, 2), 3) == 2L)
        require(CoinChangeWays.countWays(intArrayOf(2, 1), 3) == 2L)
        require(CoinChangeWays.countWays(intArrayOf(1, 2, 3), 4) == 4L)
        require(CoinChangeWays.countWays(intArrayOf(3), 9) == 1L)
        require(CoinChangeWays.countWays(intArrayOf(1, 2), 0) == 1L)
    }
}
