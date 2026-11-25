package com.igorkan.modules.dijkstra_route_kt_d60

object UnitTests {
    @JvmStatic
    fun main(args: Array<String>) {
        Validation.checkPositive(1)
        val g = RouteDijkstra(4)
        g.addEdge(0, 1, 2L); g.addEdge(0, 2, 6L)
        g.addEdge(1, 2, 3L); g.addEdge(2, 3, 1L)
        val (d, path) = g.shortestPath(0, 3)
        require(d == 6L && path == listOf(0, 1, 2, 3))
        Invariants.ensureTrue(true)
    }
}
