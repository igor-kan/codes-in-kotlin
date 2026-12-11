package com.igorkan.modules.coin_change_kt_d69

object CoinChange {
    fun minCoins(coins: IntArray, amount: Int): Int {
        require(amount >= 0) { "amount must be non-negative" }
        require(coins.all { it > 0 }) { "denominations must be positive" }
        val unreachable = amount + 1
        val dp = IntArray(amount + 1) { unreachable }
        dp[0] = 0
        for (value in 1..amount) {
            for (coin in coins) {
                if (coin <= value) {
                    val candidate = dp[value - coin] + 1
                    if (candidate < dp[value]) dp[value] = candidate
                }
            }
        }
        return if (dp[amount] >= unreachable) -1 else dp[amount]
    }
}
