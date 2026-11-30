package com.igorkan.modules.counting_sort_stable_kt_d63

object UnitTests {
    @JvmStatic
    fun main(args: Array<String>) {
        Validation.checkPositive(1)
        val cs = CountingSorter()
        require(cs.sort(intArrayOf(4, 2, 2, 8, 3, 3, 1), 8).contentEquals(intArrayOf(1, 2, 2, 3, 3, 4, 8)))
        require(cs.sort(intArrayOf(0, 0, 0), 0).contentEquals(intArrayOf(0, 0, 0)))
        Invariants.ensureTrue(true)
    }
}
