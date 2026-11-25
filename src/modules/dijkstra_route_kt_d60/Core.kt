package com.igorkan.modules.dijkstra_route_kt_d60

import java.util.PriorityQueue

class RouteDijkstra(private val n: Int) : AlgorithmContract {
    data class Edge(val to: Int, val cost: Long)
    private val adj = Array(n) { ArrayList<Edge>() }
    fun addEdge(u: Int, v: Int, cost: Long) { adj[u].add(Edge(v, cost)) }
    fun shortestPath(src: Int, dst: Int): Pair<Long, List<Int>> {
        val dist = LongArray(n) { Long.MAX_VALUE / 4 }
        val par = IntArray(n) { -1 }
        dist[src] = 0L
        val pq = PriorityQueue<Pair<Long, Int>>(compareBy { it.first })
        pq.add(0L to src)
        while (pq.isNotEmpty()) {
            val (d, u) = pq.poll()
            if (d > dist[u]) continue
            for (e in adj[u]) {
                val nd = d + e.cost
                if (nd < dist[e.to]) {
                    dist[e.to] = nd
                    par[e.to] = u
                    pq.add(nd to e.to)
                }
            }
        }
        val path = ArrayList<Int>()
        if (dist[dst] >= Long.MAX_VALUE / 8) return -1L to path
        var cur = dst
        while (cur != -1) { path.add(cur); cur = par[cur] }
        path.reverse()
        return dist[dst] to path
    }
}
