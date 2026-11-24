package com.igorkan.modules.kmp_search_kt_d59

object UnitTests {
    @JvmStatic
    fun main(args: Array<String>) {
        Validation.checkPositive(1)
        require(kmpAllOffsets("abababa", "aba") == listOf(0, 2, 4))
        Invariants.ensureTrue(true)
    }
}
