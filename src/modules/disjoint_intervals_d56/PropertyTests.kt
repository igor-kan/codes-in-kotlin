package com.igorkan.modules.disjoint_intervals_d56

object PropertyTests {
    @JvmStatic
    fun main(args: Array<String>) {
        require(Concurrent.batchFold(4) != 0L)
        val idx = DisjointSpanIndex(listOf(SpanRange(0, 2), SpanRange(5, 7)))
        require(!idx.containsPoint(-1) && !idx.containsPoint(4) && idx.containsPoint(6))
    }
}
