package com.igorkan.modules.bellman_ford_neg_kt_d61

object PropertyTests {
    @JvmStatic
    fun main(args: Array<String>) {
        require(Concurrent.batchFold(4) != 0L)
        val bf = BellmanFord(3)
        bf.addEdge(0, 1, 1L); bf.addEdge(1, 2, -2L); bf.addEdge(2, 1, -2L)
        val (dist, cycle) = bf.shortestPaths(0)
        require(cycle && dist[0] == 0L)
        val dag = BellmanFord(2)
        dag.addEdge(0, 1, 7L)
        require(!dag.shortestPaths(0).second && dag.shortestPaths(0).first[1] == 7L)
    }
}
