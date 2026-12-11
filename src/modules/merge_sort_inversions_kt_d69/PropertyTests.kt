package com.igorkan.modules.merge_sort_inversions_kt_d69

object PropertyTests {
    @JvmStatic
    fun main(args: Array<String>) {
        require(Concurrent.batchFold(4) != 0L)
        val cases = listOf(intArrayOf(3, 1, 2), intArrayOf(1, 3, 2, 4), intArrayOf(2, 2, 1), intArrayOf(9, 8, 7, 6))
        for (arr in cases) {
            var brute = 0L
            for (i in arr.indices) for (j in i + 1 until arr.size) if (arr[i] > arr[j]) brute++
            require(MergeSortInversions.count(arr) == brute)
        }
        require(MergeSortInversions.count(IntArray(0)) == 0L)
    }
}
