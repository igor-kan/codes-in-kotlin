package com.igorkan.modules.interval_scheduling_greedy_kt_d67

object UnitTests {
    @JvmStatic
    fun main(args: Array<String>) {
        Validation.checkPositive(1)
        val items = listOf(
            IntervalScheduler.Interval(1, 4),
            IntervalScheduler.Interval(3, 5),
            IntervalScheduler.Interval(0, 6),
            IntervalScheduler.Interval(5, 7),
            IntervalScheduler.Interval(8, 9)
        )
        val picked = IntervalScheduler.maxNonOverlapping(items)
        require(picked.size == 3)
        require(IntervalScheduler.maxNonOverlapping(emptyList()).isEmpty())
        Invariants.ensureTrue(true)
    }
}
