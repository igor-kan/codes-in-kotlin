package com.igorkan.modules.eertree_palindrome_kt_d62

object UnitTests {
    @JvmStatic
    fun main(args: Array<String>) {
        Validation.checkPositive(1)
        val pt = PalindromicTree("ababa")
        require(pt.distinctPalindromes() == 5)
        Invariants.ensureTrue(true)
    }
}
