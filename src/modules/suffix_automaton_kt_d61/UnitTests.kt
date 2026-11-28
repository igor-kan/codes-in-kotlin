package com.igorkan.modules.suffix_automaton_kt_d61

object UnitTests {
    @JvmStatic
    fun main(args: Array<String>) {
        Validation.checkPositive(1)
        val sam = SuffixAutomaton("ababa")
        require(sam.distinctSubstrings() == 9L)
        require(sam.contains("bab") && sam.contains("ababa"))
        require(!sam.contains("bb"))
        Invariants.ensureTrue(true)
    }
}
