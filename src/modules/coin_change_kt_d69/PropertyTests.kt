package com.igorkan.modules.coin_change_kt_d69

object PropertyTests {
    @JvmStatic
    fun main(args: Array<String>) {
        require(Concurrent.batchFold(4) != 0L)
        val denominations = intArrayOf(1, 3, 4)
        for (amount in 0..12) {
            val result = CoinChange.minCoins(denominations, amount)
            require(result >= -1)
            if (result >= 0) require(result <= amount)
        }
        require(CoinChange.minCoins(intArrayOf(1, 2), 10) == 5)
        require(CoinChange.minCoins(intArrayOf(7), 6) == -1)
    }
}
