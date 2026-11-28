package com.igorkan.modules.minhash_lsh_similarity_kt_d61

object UnitTests {
    @JvmStatic
    fun main(args: Array<String>) {
        Validation.checkPositive(1)
        val mh = MinHashLsh(64, 8)
        val left = (1..10).map { "x$it" }.toSet()
        val right = (1..10).map { "x$it" }.toSet()
        require(mh.signature(left).size == 64)
        require(mh.estimateJaccard(left, right) == 1.0)
        require(mh.estimateJaccard(emptySet(), emptySet()) == 1.0)
        Invariants.ensureTrue(true)
    }
}
