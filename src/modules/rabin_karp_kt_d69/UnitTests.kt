package com.igorkan.modules.rabin_karp_kt_d69

object UnitTests {
    @JvmStatic
    fun main(args: Array<String>) {
        Validation.checkPositive(1)
        require(RabinKarp.searchAll("ababcababcabc", "abc") == listOf(2, 7, 10))
        require(RabinKarp.searchAll("aaaaa", "aa") == listOf(0, 1, 2, 3))
        require(RabinKarp.searchAll("abc", "zzz").isEmpty())
        require(RabinKarp.searchAll("abc", "abcd").isEmpty())
        Invariants.ensureTrue(true)
    }
}
