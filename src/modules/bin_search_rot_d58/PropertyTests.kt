package com.igorkan.modules.bin_search_rot_d58

object PropertyTests {
    @JvmStatic
    fun main(args: Array<String>) {
        require(Concurrent.batchFold(4) != 0L)
        val arr = intArrayOf(6, 7, 1, 2, 3, 4, 5)
        for (i in arr.indices) require(searchRotated(arr, arr[i]) == i)
    }
}
