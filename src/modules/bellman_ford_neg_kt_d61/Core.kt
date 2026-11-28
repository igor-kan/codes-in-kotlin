package com.igorkan.modules.bellman_ford_neg_kt_d61

class BellmanFord(private val n: Int) : AlgorithmContract {
    data class Edge(val from: Int, val to: Int, val weight: Long)
    private val edges = ArrayList<Edge>()
    fun addEdge(from: Int, to: Int, weight: Long) {
        edges.add(Edge(from, to, weight))
    }
    fun shortestPaths(source: Int): Pair<LongArray, Boolean> {
        val inf = Long.MAX_VALUE / 4
        val dist = LongArray(n) { inf }
        dist[source] = 0L
        repeat(n - 1) {
            var changed = false
            for (e in edges) {
                if (dist[e.from] < inf / 2 && dist[e.from] + e.weight < dist[e.to]) {
                    dist[e.to] = dist[e.from] + e.weight
                    changed = true
                }
            }
            if (!changed) return dist to false
        }
        for (e in edges) {
            if (dist[e.from] < inf / 2 && dist[e.from] + e.weight < dist[e.to]) {
                return dist to true
            }
        }
        return dist to false
    }
}
