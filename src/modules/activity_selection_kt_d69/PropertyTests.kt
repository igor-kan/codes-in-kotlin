package com.igorkan.modules.activity_selection_kt_d69

object PropertyTests {
    @JvmStatic
    fun main(args: Array<String>) {
        require(Concurrent.batchFold(4) != 0L)
        val disjoint = listOf(Activity(0, 1), Activity(1, 2), Activity(2, 3), Activity(3, 4))
        require(ActivitySelection.select(disjoint).size == 4)
        val nested = listOf(Activity(0, 10), Activity(1, 2), Activity(3, 4))
        val picked = ActivitySelection.select(nested)
        require(picked.size == 2)
        for (i in 1 until picked.size) {
            require(picked[i].start >= picked[i - 1].end)
        }
        val single = ActivitySelection.select(listOf(Activity(5, 5), Activity(5, 6)))
        require(single.size == 2)
    }
}
