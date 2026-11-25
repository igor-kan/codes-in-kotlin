package com.igorkan.modules.wildcard_dp_kt_d60

object PropertyTests {
    @JvmStatic
    fun main(args: Array<String>) {
        require(Concurrent.batchFold(4) != 0L)
        val wm = WildcardMatcher()
        require(wm.matches("kotlin-engine", "*engine"))
        require(wm.matches("abc", "???"))
    }
}
