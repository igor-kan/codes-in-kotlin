package com.igorkan.modules.interval_scheduling_greedy_kt_d67

object IntervalScheduler {
    data class Interval(val start: Int, val end: Int)

    fun maxNonOverlapping(intervals: List<Interval>): List<Interval> {
        val sorted = intervals.sortedWith(compareBy({ it.end }, { it.start }))
        val chosen = ArrayList<Interval>()
        var lastEnd = Int.MIN_VALUE
        for (item in sorted) {
            if (item.start >= lastEnd) {
                chosen.add(item)
                lastEnd = item.end
            }
        }
        return chosen
    }
}
