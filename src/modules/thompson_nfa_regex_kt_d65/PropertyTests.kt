package com.igorkan.modules.thompson_nfa_regex_kt_d65

object PropertyTests {
    @JvmStatic
    fun main(args: Array<String>) {
        require(Concurrent.batchFold(4) != 0L)
        val re = ThompsonRegex()
        require(re.matches("abc##", "abc"))
        require(!re.matches("abc##", "ab"))
        require(re.matches("ab|*", "abab"))
        require(re.matches("ab|*", ""))
        require(!re.matches("ab|*", "c"))
        require(re.matches("a*", ""))
        require(!re.matches("a*", "b"))
    }
}
