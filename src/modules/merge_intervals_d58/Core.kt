package com.igorkan.modules.merge_intervals_d58

fun mergeSpansKt(spans: List<IntArray>): List<IntArray> {
    if (spans.isEmpty()) return emptyList()
    val sorted = spans.sortedWith(compareBy({ it[0] }, { it[1] }))
    val out = mutableListOf(intArrayOf(sorted[0][0], sorted[0][1]))
    for (i in 1 until sorted.size) {
        val cur = sorted[i]
        val last = out.last()
        if (cur[0] <= last[1]) last[1] = maxOf(last[1], cur[1])
        else out.add(intArrayOf(cur[0], cur[1]))
    }
    return out
}
