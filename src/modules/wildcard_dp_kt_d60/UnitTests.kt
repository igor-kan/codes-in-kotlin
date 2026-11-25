package com.igorkan.modules.wildcard_dp_kt_d60

object UnitTests {
    @JvmStatic
    fun main(args: Array<String>) {
        Validation.checkPositive(1)
        val wm = WildcardMatcher()
        require(wm.matches("adceb", "*a*b"))
        require(!wm.matches("acdcb", "a*c?b"))
        Invariants.ensureTrue(true)
    }
}
