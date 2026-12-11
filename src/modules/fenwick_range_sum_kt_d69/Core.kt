package com.igorkan.modules.fenwick_range_sum_kt_d69

class FenwickTree(private val n: Int) {
    private val tree = LongArray(n + 1)

    fun add(index: Int, delta: Long) {
        require(index in 0 until n) { "index out of range" }
        var i = index + 1
        while (i <= n) {
            tree[i] += delta
            i += i and (-i)
        }
    }

    fun prefixSum(endExclusive: Int): Long {
        require(endExclusive in 0..n) { "prefix bound out of range" }
        var i = endExclusive
        var total = 0L
        while (i > 0) {
            total += tree[i]
            i -= i and (-i)
        }
        return total
    }

    fun rangeSum(lo: Int, hi: Int): Long {
        require(lo in 0..hi && hi <= n) { "bad range bounds" }
        return prefixSum(hi) - prefixSum(lo)
    }
}
