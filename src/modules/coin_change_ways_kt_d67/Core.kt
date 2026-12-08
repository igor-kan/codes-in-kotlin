package com.igorkan.modules.coin_change_ways_kt_d67

object CoinChangeWays {
    fun countWays(coins: IntArray, amount: Int): Long {
        require(amount >= 0) { "amount must be non-negative" }
        val dp = LongArray(amount + 1)
        dp[0] = 1L
        for (coin in coins) {
            require(coin > 0) { "coins must be positive" }
            for (value in coin..amount) {
                dp[value] += dp[value - coin]
            }
        }
        return dp[amount]
    }
}
