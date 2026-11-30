package com.igorkan.modules.longest_common_subseq_kt_d63

class LcsSolver {
    fun length(a: String, b: String): Int {
        val dp = Array(a.length + 1) { IntArray(b.length + 1) }
        for (i in 1..a.length) {
            for (j in 1..b.length) {
                dp[i][j] = if (a[i - 1] == b[j - 1]) {
                    dp[i - 1][j - 1] + 1
                } else {
                    maxOf(dp[i - 1][j], dp[i][j - 1])
                }
            }
        }
        return dp[a.length][b.length]
    }

    fun sequence(a: String, b: String): String {
        val dp = Array(a.length + 1) { IntArray(b.length + 1) }
        for (i in 1..a.length) {
            for (j in 1..b.length) {
                dp[i][j] = if (a[i - 1] == b[j - 1]) {
                    dp[i - 1][j - 1] + 1
                } else {
                    maxOf(dp[i - 1][j], dp[i][j - 1])
                }
            }
        }
        val sb = StringBuilder()
        var i = a.length
        var j = b.length
        while (i > 0 && j > 0) {
            if (a[i - 1] == b[j - 1]) {
                sb.append(a[i - 1])
                i -= 1
                j -= 1
            } else if (dp[i - 1][j] >= dp[i][j - 1]) {
                i -= 1
            } else {
                j -= 1
            }
        }
        return sb.reverse().toString()
    }
}
