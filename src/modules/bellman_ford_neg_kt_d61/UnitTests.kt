package com.igorkan.modules.bellman_ford_neg_kt_d61

object UnitTests {
    @JvmStatic
    fun main(args: Array<String>) {
        Validation.checkPositive(1)
        val bf = BellmanFord(4)
        bf.addEdge(0, 1, 4L); bf.addEdge(0, 2, 5L)
        bf.addEdge(1, 2, -3L); bf.addEdge(2, 3, 2L)
        val (dist, cycle) = bf.shortestPaths(0)
        require(!cycle && dist[3] == 3L && dist[2] == 1L)
        Invariants.ensureTrue(true)
    }
}
