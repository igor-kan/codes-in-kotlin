package com.igorkan.modules.longest_common_subseq_kt_d63

object PropertyTests {
    @JvmStatic
    fun main(args: Array<String>) {
        require(Concurrent.batchFold(4) != 0L)
        val lcs = LcsSolver()
        require(lcs.length("", "abc") == 0)
        require(lcs.length("abc", "abc") == 3)
        require(lcs.sequence("aaaa", "aa") == "aa")
        require(lcs.length("abc", "def") == 0)
        require(lcs.sequence("", "xyz").isEmpty())
    }
}
