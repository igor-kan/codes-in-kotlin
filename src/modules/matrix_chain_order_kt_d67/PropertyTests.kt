package com.igorkan.modules.matrix_chain_order_kt_d67

object PropertyTests {
    @JvmStatic
    fun main(args: Array<String>) {
        require(Concurrent.batchFold(4) != 0L)
        val dims = intArrayOf(3, 6, 4, 8, 5)
        val plan = MatrixChain.solve(dims)
        require(plan.cost >= 0L)
        require(plan.cost < Long.MAX_VALUE / 8)
        require(MatrixChain.solve(intArrayOf(7, 9)).cost == 0L)
        require(MatrixChain.solve(dims).cost == plan.cost)
        require(plan.split.size == dims.size - 1)
    }
}
