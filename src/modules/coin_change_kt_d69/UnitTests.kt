package com.igorkan.modules.coin_change_kt_d69

object UnitTests {
    @JvmStatic
    fun main(args: Array<String>) {
        Validation.checkPositive(1)
        require(CoinChange.minCoins(intArrayOf(1, 2, 5), 11) == 3)
        require(CoinChange.minCoins(intArrayOf(2), 3) == -1)
        require(CoinChange.minCoins(intArrayOf(1, 3, 4), 6) == 2)
        require(CoinChange.minCoins(intArrayOf(5), 0) == 0)
        Invariants.ensureTrue(true)
    }
}
