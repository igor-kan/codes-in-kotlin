package com.igorkan.modules.thompson_nfa_regex_kt_d65

object UnitTests {
    @JvmStatic
    fun main(args: Array<String>) {
        Validation.checkPositive(1)
        val re = ThompsonRegex()
        require(re.matches("a", "a"))
        require(!re.matches("a", "b"))
        require(re.matches("ab#", "ab"))
        require(!re.matches("ab#", "a"))
        require(re.matches("a*", ""))
        require(re.matches("a*", "aaaa"))
        require(re.matches("ab|", "b"))
        require(re.matches(".", "z"))
        require(!re.matches(".", ""))
        Invariants.ensureTrue(true)
    }
}
