package com.igorkan.modules.max_subarray_kadane_kt_d68

object PropertyTests {
    @JvmStatic
    fun main(args: Array<String>) {
        require(Concurrent.batchFold(4) != 0L)
        val samples = listOf(intArrayOf(1, 2, 3), intArrayOf(-1, -2, -3), intArrayOf(5, -10, 5))
        for (s in samples) require(Kadane.maxSum(s) >= s.maxOrNull()!!)
        require(Kadane.maxSum(intArrayOf(2, 3)) == 5)
        require(Kadane.maxSum(intArrayOf(-1, 0, -2)) == 0)
    }
}
