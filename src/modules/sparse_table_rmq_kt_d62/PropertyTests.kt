package com.igorkan.modules.sparse_table_rmq_kt_d62

object PropertyTests {
    @JvmStatic
    fun main(args: Array<String>) {
        require(Concurrent.batchFold(4) != 0L)
        val mx = SparseTable(longArrayOf(5L, 1L, 8L, 2L), minQuery = false)
        require(mx.query(0, 3) == 8L)
        val single = SparseTable(longArrayOf(42L))
        require(single.query(0, 0) == 42L)
        val arr = longArrayOf(9L, 3L, 7L)
        val st2 = SparseTable(arr)
        for (l in 0 until arr.size) {
            var best = Long.MAX_VALUE
            for (r in l until arr.size) {
                best = minOf(best, arr[r])
                require(st2.query(l, r) == best)
            }
        }
    }
}
