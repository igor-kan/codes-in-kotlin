package com.igorkan.modules.rabin_karp_kt_d69

object PropertyTests {
    @JvmStatic
    fun main(args: Array<String>) {
        require(Concurrent.batchFold(4) != 0L)
        val text = "the quick brown fox jumps over the lazy dog"
        require(RabinKarp.searchAll(text, "the") == listOf(0, 31))
        require(RabinKarp.searchAll(text, "o").size == 4)
        for (pos in RabinKarp.searchAll("abcabcabc", "abc")) {
            require("abcabcabc".substring(pos, pos + 3) == "abc")
        }
        require(RabinKarp.searchAll("", "a").isEmpty())
        require(RabinKarp.searchAll("abc", "").isEmpty())
    }
}
