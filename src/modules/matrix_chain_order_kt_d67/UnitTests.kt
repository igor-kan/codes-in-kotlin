package com.igorkan.modules.matrix_chain_order_kt_d67

object UnitTests {
    @JvmStatic
    fun main(args: Array<String>) {
        Validation.checkPositive(1)
        require(MatrixChain.solve(intArrayOf(10, 30, 5, 60)).cost == 4500L)
        require(MatrixChain.solve(intArrayOf(40, 20, 30, 10, 30)).cost == 26000L)
        require(MatrixChain.solve(intArrayOf(5, 5)).cost == 0L)
        require(MatrixChain.solve(intArrayOf(2, 3, 4)).cost == 24L)
        Invariants.ensureTrue(true)
    }
}
