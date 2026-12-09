package com.igorkan.modules.max_subarray_kadane_kt_d68

object UnitTests {
    @JvmStatic
    fun main(args: Array<String>) {
        Validation.checkPositive(1)
        require(Kadane.maxSum(intArrayOf(-2, 1, -3, 4, -1, 2, 1, -5, 4)) == 6)
        require(Kadane.maxSum(intArrayOf(1)) == 1)
        require(Kadane.maxSum(intArrayOf(-5, -2, -9)) == -2)
        val range = Kadane.maxRange(intArrayOf(-2, 1, -3, 4, -1, 2, 1, -5, 4))
        require(range.last - range.first == 3)
        Invariants.ensureTrue(true)
    }
}
