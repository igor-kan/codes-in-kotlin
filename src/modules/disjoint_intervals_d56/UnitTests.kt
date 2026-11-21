package com.igorkan.modules.disjoint_intervals_d56

object UnitTests {
    @JvmStatic
    fun main(args: Array<String>) {
        Validation.checkPositive(1)
        val idx = DisjointSpanIndex(listOf(SpanRange(10, 15), SpanRange(1, 5), SpanRange(20, 22)))
        require(idx.containsPoint(3) && idx.containsPoint(15) && !idx.containsPoint(17))
        Invariants.ensureTrue(true)
    }
}
