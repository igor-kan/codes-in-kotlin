package com.igorkan.modules.floyd_warshall_kt_d69

object UnitTests {
    @JvmStatic
    fun main(args: Array<String>) {
        Validation.checkPositive(1)
        val edges = listOf(intArrayOf(0, 1, 4), intArrayOf(0, 2, 1), intArrayOf(2, 1, 2), intArrayOf(1, 3, 1), intArrayOf(2, 3, 5))
        val d = FloydWarshall.allPairs(4, edges)
        require(d[0][1] == 3L && d[0][2] == 1L && d[1][3] == 1L && d[0][3] == 4L)
        require(d[2][3] == 3L)
        Invariants.ensureTrue(true)
    }
}
