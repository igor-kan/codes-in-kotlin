package com.igorkan.modules.bin_search_rot_d58

object UnitTests {
    @JvmStatic
    fun main(args: Array<String>) {
        Validation.checkPositive(1)
        val arr = intArrayOf(4, 5, 6, 7, 0, 1, 2)
        require(searchRotated(arr, 0) == 4 && searchRotated(arr, 3) == -1)
        Invariants.ensureTrue(true)
    }
}
