package com.igorkan.modules.eertree_palindrome_kt_d62

object PropertyTests {
    @JvmStatic
    fun main(args: Array<String>) {
        require(Concurrent.batchFold(4) != 0L)
        val four = PalindromicTree("aaaa")
        require(four.distinctPalindromes() == 4)
        val distinct = PalindromicTree("abc")
        require(distinct.distinctPalindromes() == 3)
        require(PalindromicTree("").distinctPalindromes() == 0)
        require(PalindromicTree("a").distinctPalindromes() == 1)
    }
}
