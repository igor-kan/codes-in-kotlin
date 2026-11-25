package com.igorkan.modules.dijkstra_route_kt_d60

object PropertyTests {
    @JvmStatic
    fun main(args: Array<String>) {
        require(Concurrent.batchFold(4) != 0L)
        val g = RouteDijkstra(3)
        g.addEdge(0, 1, 5L)
        val (d, path) = g.shortestPath(0, 2)
        require(d == -1L && path.isEmpty())
    }
}
