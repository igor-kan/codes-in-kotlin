package com.igorkan.modules.dijkstra_shortest_path_kt_d68

import java.util.PriorityQueue

object Dijkstra {
    fun shortestDistances(n: Int, edges: List<IntArray>, source: Int): LongArray {
        require(n > 0) { "n must be positive" }
        require(source in 0 until n) { "source out of range" }
        val adj = Array(n) { ArrayList<Pair<Int, Long>>() }
        for (edge in edges) {
            require(edge.size == 3) { "edges must be [u, v, w]" }
            val u = edge[0]
            val v = edge[1]
            val w = edge[2].toLong()
            require(w >= 0L) { "weights must be non-negative" }
            adj[u].add(v to w)
            adj[v].add(u to w)
        }
        val inf = Long.MAX_VALUE / 4
        val dist = LongArray(n) { inf }
        dist[source] = 0L
        val pq = PriorityQueue<Pair<Long, Int>>(compareBy { it.first })
        pq.add(0L to source)
        while (pq.isNotEmpty()) {
            val (d, u) = pq.poll()
            if (d > dist[u]) continue
            for ((v, w) in adj[u]) {
                val nd = d + w
                if (nd < dist[v]) {
                    dist[v] = nd
                    pq.add(nd to v)
                }
            }
        }
        return dist
    }
}
