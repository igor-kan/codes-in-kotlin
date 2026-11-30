package com.igorkan.modules.kadane_max_subarray_kt_d63

class KadaneSolver {
    fun maxSubarray(values: IntArray): Long {
        require(values.isNotEmpty()) { "values must be non-empty" }
        var best = values[0].toLong()
        var current = values[0].toLong()
        for (i in 1 until values.size) {
            val v = values[i].toLong()
            current = maxOf(v, current + v)
            best = maxOf(best, current)
        }
        return best
    }

    fun maxSubarrayRange(values: IntArray): IntArray {
        require(values.isNotEmpty()) { "values must be non-empty" }
        var best = values[0].toLong()
        var current = values[0].toLong()
        var bestStart = 0
        var bestEnd = 0
        var start = 0
        for (i in 1 until values.size) {
            val v = values[i].toLong()
            if (current + v < v) {
                current = v
                start = i
            } else {
                current += v
            }
            if (current > best) {
                best = current
                bestStart = start
                bestEnd = i
            }
        }
        return intArrayOf(bestStart, bestEnd)
    }
}
