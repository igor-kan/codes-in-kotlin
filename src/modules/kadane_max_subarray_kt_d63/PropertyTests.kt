package com.igorkan.modules.kadane_max_subarray_kt_d63

object PropertyTests {
    @JvmStatic
    fun main(args: Array<String>) {
        require(Concurrent.batchFold(4) != 0L)
        val kad = KadaneSolver()
        require(kad.maxSubarray(intArrayOf(-5)) == -5L)
        require(kad.maxSubarray(intArrayOf(1, 2, 3, 4)) == 10L)
        require(kad.maxSubarray(intArrayOf(-3, -1, -2)) == -1L)
        require(kad.maxSubarrayRange(intArrayOf(1, 2, 3)).contentEquals(intArrayOf(0, 2)))
    }
}
