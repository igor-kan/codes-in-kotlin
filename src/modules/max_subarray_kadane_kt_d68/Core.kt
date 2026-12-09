package com.igorkan.modules.max_subarray_kadane_kt_d68

object Kadane {
    fun maxSum(values: IntArray): Int {
        require(values.isNotEmpty()) { "array must be non-empty" }
        var best = values[0]
        var current = values[0]
        for (i in 1 until values.size) {
            current = maxOf(values[i], current + values[i])
            best = maxOf(best, current)
        }
        return best
    }

    fun maxRange(values: IntArray): IntRange {
        require(values.isNotEmpty()) { "array must be non-empty" }
        var best = values[0]
        var current = values[0]
        var start = 0
        var bestStart = 0
        var bestEnd = 0
        for (i in 1 until values.size) {
            if (values[i] > current + values[i]) {
                current = values[i]
                start = i
            } else {
                current += values[i]
            }
            if (current > best) {
                best = current
                bestStart = start
                bestEnd = i
            }
        }
        return bestStart..bestEnd
    }
}
