package com.igorkan.modules.rabin_karp_kt_d69

object RabinKarp {
    private const val BASE = 257L
    private const val MOD = 1_000_000_007L

    fun searchAll(text: String, pattern: String): List<Int> {
        val m = pattern.length
        val n = text.length
        val hits = ArrayList<Int>()
        if (m == 0 || m > n) return hits
        var high = 1L
        for (i in 1 until m) high = high * BASE % MOD
        var patternHash = 0L
        var windowHash = 0L
        for (i in 0 until m) {
            patternHash = (patternHash * BASE + pattern[i].code) % MOD
            windowHash = (windowHash * BASE + text[i].code) % MOD
        }
        for (start in 0..n - m) {
            if (patternHash == windowHash && text.regionMatches(start, pattern, 0, m)) {
                hits.add(start)
            }
            if (start < n - m) {
                windowHash = ((windowHash - text[start].code * high) % MOD + MOD) % MOD
                windowHash = (windowHash * BASE + text[start + m].code) % MOD
            }
        }
        return hits
    }
}
