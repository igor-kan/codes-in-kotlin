package com.igorkan.modules.longest_common_subsequence_kt_d68

object Lcs {
    fun length(a: String, b: String): Int {
        val m = a.length
        val n = b.length
        var prev = IntArray(n + 1)
        var curr = IntArray(n + 1)
        for (i in 1..m) {
            for (j in 1..n) {
                curr[j] = if (a[i - 1] == b[j - 1]) prev[j - 1] + 1 else maxOf(prev[j], curr[j - 1])
            }
            val swap = prev
            prev = curr
            curr = swap
            curr.fill(0)
        }
        return prev[n]
    }

    fun reconstruct(a: String, b: String): String {
        val m = a.length
        val n = b.length
        val dp = Array(m + 1) { IntArray(n + 1) }
        for (i in 1..m) {
            for (j in 1..n) {
                dp[i][j] = if (a[i - 1] == b[j - 1]) dp[i - 1][j - 1] + 1 else maxOf(dp[i - 1][j], dp[i][j - 1])
            }
        }
        val out = StringBuilder()
        var i = m
        var j = n
        while (i > 0 && j > 0) {
            when {
                a[i - 1] == b[j - 1] -> { out.append(a[i - 1]); i--; j-- }
                dp[i - 1][j] >= dp[i][j - 1] -> i--
                else -> j--
            }
        }
        return out.reverse().toString()
    }
}
