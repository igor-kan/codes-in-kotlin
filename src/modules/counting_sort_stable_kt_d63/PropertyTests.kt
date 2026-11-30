package com.igorkan.modules.counting_sort_stable_kt_d63

object PropertyTests {
    @JvmStatic
    fun main(args: Array<String>) {
        require(Concurrent.batchFold(4) != 0L)
        val cs = CountingSorter()
        require(cs.sort(intArrayOf(5), 5).contentEquals(intArrayOf(5)))
        require(cs.sort(intArrayOf(2, 1, 2, 1), 2).contentEquals(intArrayOf(1, 1, 2, 2)))
        require(cs.sort(intArrayOf(0, 3, 0, 3, 1), 3).contentEquals(intArrayOf(0, 0, 1, 3, 3)))
        require(cs.sort(intArrayOf(7, 6, 5, 4), 7).size == 4)
    }
}
