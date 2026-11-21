package com.igorkan.modules.disjoint_intervals_d56

data class SpanRange(val lo: Int, val hi: Int)

class DisjointSpanIndex(raw: List<SpanRange>) {
    private val spans: List<SpanRange> = raw.sortedBy { it.lo }

    fun containsPoint(x: Int): Boolean {
        var lo = 0
        var hi = spans.size - 1
        while (lo <= hi) {
            val mid = (lo + hi) ushr 1
            val sp = spans[mid]
            if (x < sp.lo) hi = mid - 1
            else if (x > sp.hi) lo = mid + 1
            else return true
        }
        return false
    }
}
