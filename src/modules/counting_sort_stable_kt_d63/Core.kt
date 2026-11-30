package com.igorkan.modules.counting_sort_stable_kt_d63

class CountingSorter {
    fun sort(values: IntArray, maxValue: Int): IntArray {
        require(values.isNotEmpty()) { "values must be non-empty" }
        require(maxValue >= 0) { "maxValue must be non-negative" }
        for (v in values) {
            require(v in 0..maxValue) { "value out of domain" }
        }
        val counts = IntArray(maxValue + 1)
        for (v in values) {
            counts[v] += 1
        }
        for (i in 1..maxValue) {
            counts[i] += counts[i - 1]
        }
        val out = IntArray(values.size)
        for (i in values.size - 1 downTo 0) {
            val v = values[i]
            counts[v] -= 1
            out[counts[v]] = v
        }
        return out
    }
}
