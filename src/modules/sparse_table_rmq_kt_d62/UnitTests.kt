package com.igorkan.modules.sparse_table_rmq_kt_d62

object UnitTests {
    @JvmStatic
    fun main(args: Array<String>) {
        Validation.checkPositive(1)
        val st = SparseTable(longArrayOf(4L, 2L, 9L, 1L, 7L, 3L))
        require(st.query(0, 5) == 1L)
        require(st.query(1, 3) == 1L)
        require(st.query(4, 5) == 3L)
        Invariants.ensureTrue(true)
    }
}
