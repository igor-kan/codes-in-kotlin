package com.igorkan.modules.kmp_search_kt_d59

fun kmpAllOffsets(text: String, pat: String): List<Int> {
    if (pat.isEmpty() || text.length < pat.length) return emptyList()
    val m = pat.length
    val pi = IntArray(m)
    for (i in 1 until m) {
        var j = pi[i - 1]
        while (j > 0 && pat[i] != pat[j]) j = pi[j - 1]
        if (pat[i] == pat[j]) j++
        pi[i] = j
    }
    val hits = mutableListOf<Int>()
    var j = 0
    for (i in text.indices) {
        while (j > 0 && text[i] != pat[j]) j = pi[j - 1]
        if (text[i] == pat[j]) j++
        if (j == m) {
            hits.add(i - m + 1)
            j = pi[j - 1]
        }
    }
    return hits
}
