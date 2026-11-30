package com.igorkan.modules.kadane_max_subarray_kt_d63

object UnitTests {
    @JvmStatic
    fun main(args: Array<String>) {
        Validation.checkPositive(1)
        val kad = KadaneSolver()
        require(kad.maxSubarray(intArrayOf(-2, 1, -3, 4, -1, 2, 1, -5, 4)) == 6L)
        val range = kad.maxSubarrayRange(intArrayOf(-2, 1, -3, 4, -1, 2, 1, -5, 4))
        require(range[0] == 3 && range[1] == 6)
        Invariants.ensureTrue(true)
    }
}
