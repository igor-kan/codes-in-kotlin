package com.igorkan.modules.matrix_chain_order_kt_d67

object MatrixChain {
    data class Plan(val cost: Long, val split: Array<IntArray>)

    fun solve(dims: IntArray): Plan {
        require(dims.size >= 2) { "need at least one matrix" }
        val n = dims.size - 1
        val dp = Array(n) { LongArray(n) }
        val split = Array(n) { IntArray(n) }
        for (len in 2..n) {
            for (i in 0..n - len) {
                val j = i + len - 1
                dp[i][j] = Long.MAX_VALUE / 4
                for (k in i until j) {
                    val cost = dp[i][k] + dp[k + 1][j] + dims[i].toLong() * dims[k + 1] * dims[j + 1]
                    if (cost < dp[i][j]) {
                        dp[i][j] = cost
                        split[i][j] = k
                    }
                }
            }
        }
        return Plan(dp[0][n - 1], split)
    }
}
