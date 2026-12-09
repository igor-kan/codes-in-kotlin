package com.igorkan.modules.longest_common_subsequence_kt_d68

object PropertyTests {
    @JvmStatic
    fun main(args: Array<String>) {
        require(Concurrent.batchFold(4) != 0L)
        require(Lcs.length("AGGTAB", "GXTXAYB") == 4)
        require(Lcs.length("", "xyz") == 0)
        require(Lcs.length("xyz", "") == 0)
        val sub = Lcs.reconstruct("AGGTAB", "GXTXAYB")
        require(sub.length == Lcs.length("AGGTAB", "GXTXAYB"))
        require(Lcs.length("aaaa", "aa") == 2)
    }
}
