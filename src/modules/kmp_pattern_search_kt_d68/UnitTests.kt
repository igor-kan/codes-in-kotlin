package com.igorkan.modules.kmp_pattern_search_kt_d68

object UnitTests {
    @JvmStatic
    fun main(args: Array<String>) {
        Validation.checkPositive(1)
        require(Kmp.searchAll("ababcababcabc", "abc") == listOf(2, 7, 10))
        require(Kmp.searchAll("aaaaa", "aa") == listOf(0, 1, 2, 3))
        require(Kmp.searchAll("abc", "zzz").isEmpty())
        require(Kmp.buildFailure("ababaca").toList() == listOf(0, 0, 1, 2, 3, 0, 1))
        Invariants.ensureTrue(true)
    }
}
