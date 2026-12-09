package com.igorkan.modules.kmp_pattern_search_kt_d68

object Kmp {
    fun buildFailure(pattern: String): IntArray {
        val m = pattern.length
        val fail = IntArray(m)
        var k = 0
        for (i in 1 until m) {
            while (k > 0 && pattern[i] != pattern[k]) k = fail[k - 1]
            if (pattern[i] == pattern[k]) k++
            fail[i] = k
        }
        return fail
    }

    fun searchAll(text: String, pattern: String): List<Int> {
        val m = pattern.length
        val hits = ArrayList<Int>()
        if (m == 0) return hits
        val fail = buildFailure(pattern)
        var k = 0
        for (i in text.indices) {
            while (k > 0 && text[i] != pattern[k]) k = fail[k - 1]
            if (text[i] == pattern[k]) k++
            if (k == m) {
                hits.add(i - m + 1)
                k = fail[k - 1]
            }
        }
        return hits
    }
}
