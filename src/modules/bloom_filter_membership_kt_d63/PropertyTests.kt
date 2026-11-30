package com.igorkan.modules.bloom_filter_membership_kt_d63

object PropertyTests {
    @JvmStatic
    fun main(args: Array<String>) {
        require(Concurrent.batchFold(4) != 0L)
        val clean = BloomFilter(4096, 5)
        require(!clean.mightContain("absent"))
        clean.add("present")
        require(clean.mightContain("present"))
        val probe = BloomFilter(8192, 6)
        for (i in 0 until 200) {
            probe.add("key-$i")
        }
        var falseNegatives = 0
        for (i in 0 until 200) {
            if (!probe.mightContain("key-$i")) {
                falseNegatives += 1
            }
        }
        require(falseNegatives == 0)
    }
}
