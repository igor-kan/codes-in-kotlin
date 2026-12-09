package com.igorkan.modules.dijkstra_shortest_path_kt_d68

object PropertyTests {
    @JvmStatic
    fun main(args: Array<String>) {
        require(Concurrent.batchFold(4) != 0L)
        val chain = listOf(intArrayOf(0, 1, 1), intArrayOf(1, 2, 1), intArrayOf(2, 3, 1))
        val d = Dijkstra.shortestDistances(4, chain, 0)
        for (i in 0 until 4) require(d[i] == i.toLong())
        val single = Dijkstra.shortestDistances(1, emptyList(), 0)
        require(single.size == 1 && single[0] == 0L)
        require(Dijkstra.shortestDistances(3, listOf(intArrayOf(0, 1, 7), intArrayOf(1, 2, 2)), 0)[2] == 9L)
    }
}
