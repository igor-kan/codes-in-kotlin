package com.igorkan.modules.bloom_filter_membership_kt_d63

object UnitTests {
    @JvmStatic
    fun main(args: Array<String>) {
        Validation.checkPositive(1)
        val bf = BloomFilter(2048, 4)
        bf.add("alpha")
        bf.add("beta")
        bf.add("gamma")
        require(bf.mightContain("alpha"))
        require(bf.mightContain("beta"))
        require(bf.size() == 3)
        Invariants.ensureTrue(true)
    }
}
