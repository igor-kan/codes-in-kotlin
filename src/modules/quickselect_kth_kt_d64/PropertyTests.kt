package com.igorkan.modules.quickselect_kth_kt_d64

object PropertyTests {
    @JvmStatic
    fun main(args: Array<String>) {
        require(Concurrent.batchFold(4) != 0L)
        val qs = QuickSelector()
        require(qs.kthSmallest(intArrayOf(4, 4, 4, 4), 2) == 4)
        require(qs.kthSmallest(intArrayOf(42), 1) == 42)
        val arr = IntArray(50) { (it * 37) % 101 }
        val expected = arr.sorted()
        for (k in 1..50) {
            require(qs.kthSmallest(arr, k) == expected[k - 1])
        }
    }
}
