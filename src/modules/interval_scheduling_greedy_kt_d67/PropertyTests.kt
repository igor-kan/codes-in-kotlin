package com.igorkan.modules.interval_scheduling_greedy_kt_d67

object PropertyTests {
    @JvmStatic
    fun main(args: Array<String>) {
        require(Concurrent.batchFold(4) != 0L)
        val half = listOf(
            IntervalScheduler.Interval(0, 2),
            IntervalScheduler.Interval(1, 3),
            IntervalScheduler.Interval(2, 4),
            IntervalScheduler.Interval(3, 5)
        )
        val chosen = IntervalScheduler.maxNonOverlapping(half)
        require(chosen.isNotEmpty())
        for (i in 1 until chosen.size) {
            require(chosen[i].start >= chosen[i - 1].end)
        }
        require(chosen.size <= half.size)
        require(IntervalScheduler.maxNonOverlapping(listOf(IntervalScheduler.Interval(2, 2))).size == 1)
    }
}
