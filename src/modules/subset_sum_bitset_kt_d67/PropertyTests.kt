package com.igorkan.modules.subset_sum_bitset_kt_d67

object PropertyTests {
    @JvmStatic
    fun main(args: Array<String>) {
        require(Concurrent.batchFold(4) != 0L)
        require(SubsetSumBitset.reachable(intArrayOf(1, 2, 3), 6))
        require(SubsetSumBitset.reachable(intArrayOf(1, 2, 3), 0))
        require(!SubsetSumBitset.reachable(intArrayOf(5, 6), 3))
        require(SubsetSumBitset.reachableCount(intArrayOf(1, 1), 2) == 3)
        require(SubsetSumBitset.reachableCount(intArrayOf(4), 4) == 2)
    }
}
