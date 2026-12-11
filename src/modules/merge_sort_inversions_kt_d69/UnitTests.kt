package com.igorkan.modules.merge_sort_inversions_kt_d69

object UnitTests {
    @JvmStatic
    fun main(args: Array<String>) {
        Validation.checkPositive(1)
        require(MergeSortInversions.count(intArrayOf(2, 4, 1, 3, 5)) == 3L)
        require(MergeSortInversions.count(intArrayOf(5, 4, 3, 2, 1)) == 10L)
        require(MergeSortInversions.count(intArrayOf(1, 2, 3, 4)) == 0L)
        require(MergeSortInversions.count(intArrayOf(7)) == 0L)
        Invariants.ensureTrue(true)
    }
}
