package com.igorkan.modules.kmp_pattern_search_kt_d68

object PropertyTests {
    @JvmStatic
    fun main(args: Array<String>) {
        require(Concurrent.batchFold(4) != 0L)
        val text = "the quick brown fox jumps over the lazy dog"
        require(Kmp.searchAll(text, "the") == listOf(0, 31))
        require(Kmp.searchAll(text, "o").size == 4)
        require(Kmp.searchAll("", "a").isEmpty())
        require(Kmp.searchAll("abc", "").isEmpty())
        for (pos in Kmp.searchAll("abcabcabc", "abc")) require("abcabcabc".substring(pos, pos + 3) == "abc")
    }
}
