package com.igorkan.modules.dijkstra_shortest_path_kt_d68

object UnitTests {
    @JvmStatic
    fun main(args: Array<String>) {
        Validation.checkPositive(1)
        val edges = listOf(intArrayOf(0, 1, 4), intArrayOf(0, 2, 1), intArrayOf(2, 1, 2), intArrayOf(1, 3, 1), intArrayOf(2, 3, 5))
        val dist = Dijkstra.shortestDistances(4, edges, 0)
        require(dist[0] == 0L)
        require(dist[1] == 3L)
        require(dist[2] == 1L)
        require(dist[3] == 4L)
        Invariants.ensureTrue(true)
    }
}
