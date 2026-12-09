package com.igorkan.modules.longest_common_subsequence_kt_d68

object UnitTests {
    @JvmStatic
    fun main(args: Array<String>) {
        Validation.checkPositive(1)
        require(Lcs.length("ABCBDAB", "BDCABA") == 4)
        require(Lcs.length("abc", "abc") == 3)
        require(Lcs.length("abc", "def") == 0)
        val sub = Lcs.reconstruct("ABCBDAB", "BDCABA")
        require(sub.length == 4)
        Invariants.ensureTrue(true)
    }
}
