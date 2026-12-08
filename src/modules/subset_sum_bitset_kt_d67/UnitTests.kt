package com.igorkan.modules.subset_sum_bitset_kt_d67

object UnitTests {
    @JvmStatic
    fun main(args: Array<String>) {
        Validation.checkPositive(1)
        require(SubsetSumBitset.reachable(intArrayOf(3, 34, 4, 12, 5, 2), 9))
        require(!SubsetSumBitset.reachable(intArrayOf(3, 34, 4, 12, 5, 2), 30))
        require(SubsetSumBitset.reachable(intArrayOf(), 0))
        require(SubsetSumBitset.reachableCount(intArrayOf(1, 2, 4), 7) == 8)
        Invariants.ensureTrue(true)
    }
}
