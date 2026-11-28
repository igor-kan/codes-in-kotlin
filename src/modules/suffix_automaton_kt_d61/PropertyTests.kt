package com.igorkan.modules.suffix_automaton_kt_d61

object PropertyTests {
    @JvmStatic
    fun main(args: Array<String>) {
        require(Concurrent.batchFold(4) != 0L)
        val a = SuffixAutomaton("aaaa")
        require(a.distinctSubstrings() == 4L)
        val b = SuffixAutomaton("abc")
        require(b.distinctSubstrings() == 6L && b.contains("bc"))
    }
}
