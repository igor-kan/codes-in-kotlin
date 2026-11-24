package com.igorkan.modules.fenwick_bit_kt_d59

class FenwickBit(n: Int) {
    private val bit = LongArray(n + 1)

    fun add(idx: Int, delta: Long) {
        var i = idx + 1
        while (i < bit.size) {
            bit[i] += delta
            i += i and -i
        }
    }

    fun prefix(idx: Int): Long {
        var s = 0L
        var i = idx + 1
        while (i > 0) {
            s += bit[i]
            i -= i and -i
        }
        return s
    }

    fun rangeSum(l: Int, r: Int): Long = prefix(r) - if (l > 0) prefix(l - 1) else 0L
}
