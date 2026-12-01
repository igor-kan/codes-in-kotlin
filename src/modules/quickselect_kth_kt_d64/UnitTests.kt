package com.igorkan.modules.quickselect_kth_kt_d64

object UnitTests {
    @JvmStatic
    fun main(args: Array<String>) {
        Validation.checkPositive(1)
        val qs = QuickSelector()
        require(qs.kthSmallest(intArrayOf(7, 1, 9, 3, 5), 1) == 1)
        require(qs.kthSmallest(intArrayOf(7, 1, 9, 3, 5), 3) == 5)
        require(qs.kthSmallest(intArrayOf(7, 1, 9, 3, 5), 5) == 9)
        Invariants.ensureTrue(true)
    }
}
