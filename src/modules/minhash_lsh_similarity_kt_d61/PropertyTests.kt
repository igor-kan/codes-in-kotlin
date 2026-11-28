package com.igorkan.modules.minhash_lsh_similarity_kt_d61

object PropertyTests {
    @JvmStatic
    fun main(args: Array<String>) {
        require(Concurrent.batchFold(4) != 0L)
        val mh = MinHashLsh(64, 8)
        val a = (1..8).map { "a$it" }.toSet()
        val b = (1..8).map { "b$it" }.toSet()
        val pairs = mh.candidatePairs(listOf(a, a, b))
        require(pairs.contains(0 to 1))
        require(mh.estimateJaccard(a, b) < 0.9)
        require(mh.signature(a).all { it != Long.MAX_VALUE })
    }
}
