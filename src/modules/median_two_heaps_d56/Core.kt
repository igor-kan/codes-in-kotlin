package com.igorkan.modules.median_two_heaps_d56

class DualHeapMedian {
    private val lower = java.util.PriorityQueue<Int>(compareByDescending { it })
    private val upper = java.util.PriorityQueue<Int>()

    fun add(x: Int) {
        if (lower.isEmpty() || x <= lower.peek()) lower.add(x) else upper.add(x)
        if (lower.size > upper.size + 1) upper.add(lower.poll())
        else if (upper.size > lower.size) lower.add(upper.poll())
    }

    fun median(): Double =
        if (lower.size == upper.size) (lower.peek() + upper.peek()) / 2.0
        else lower.peek().toDouble()
}
