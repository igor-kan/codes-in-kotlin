package com.igorkan.modules.wildcard_dp_kt_d60

class WildcardMatcher : AlgorithmContract {
    fun matches(text: String, pattern: String): Boolean {
        val n = text.length
        val m = pattern.length
        val dp = Array(n + 1) { BooleanArray(m + 1) }
        dp[0][0] = true
        for (j in 1..m) {
            if (pattern[j - 1] == '*') dp[0][j] = dp[0][j - 1]
        }
        for (i in 1..n) {
            for (j in 1..m) {
                val p = pattern[j - 1]
                dp[i][j] = when (p) {
                    '*' -> dp[i][j - 1] || dp[i - 1][j]
                    '?', text[i - 1] -> dp[i - 1][j - 1]
                    else -> false
                }
            }
        }
        return dp[n][m]
    }
}
