package com.igorkan.modules.sparse_table_rmq_kt_d62

class SparseTable(values: LongArray, private val minQuery: Boolean = true) : AlgorithmContract {
    private val n: Int = values.size
    private val levels: Int = if (n <= 1) 1 else 33 - Integer.numberOfLeadingZeros(n - 1)
    private val table: Array<LongArray>

    init {
        require(n > 0) { "sparse table needs at least one element" }
        table = Array(levels) { LongArray(n) }
        for (i in 0 until n) table[0][i] = values[i]
        var len = 1
        for (k in 1 until levels) {
            var i = 0
            while (i + len < n) {
                val a = table[k - 1][i]
                val b = table[k - 1][i + len]
                table[k][i] = if (minQuery) minOf(a, b) else maxOf(a, b)
                i += 1
            }
            len = len shl 1
        }
    }

    fun query(left: Int, right: Int): Long {
        require(left in 0 until n && right in left until n) { "invalid query interval" }
        val k = 31 - Integer.numberOfLeadingZeros(right - left + 1)
        val a = table[k][left]
        val b = table[k][right - (1 shl k) + 1]
        return if (minQuery) minOf(a, b) else maxOf(a, b)
    }
}
