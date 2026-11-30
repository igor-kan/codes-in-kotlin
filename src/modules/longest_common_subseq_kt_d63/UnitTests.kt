package com.igorkan.modules.longest_common_subseq_kt_d63

object UnitTests {
    @JvmStatic
    fun main(args: Array<String>) {
        Validation.checkPositive(1)
        val lcs = LcsSolver()
        require(lcs.length("AGGTAB", "GXTXAYB") == 4)
        require(lcs.sequence("AGGTAB", "GXTXAYB") == "GTAB")
        Invariants.ensureTrue(true)
    }
}
