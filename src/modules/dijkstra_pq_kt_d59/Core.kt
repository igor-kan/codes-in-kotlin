package com.igorkan.modules.dijkstra_pq_kt_d59

fun dijkstraDistKt(n: Int, src: Int, edges: List<Triple<Int, Int, Long>>): LongArray {
    val adj = Array(n) { mutableListOf<Pair<Int, Long>>() }
    for ((u, v, w) in edges) adj[u].add(v to w)
    val inf = 1_000_000_000_000L
    val dist = LongArray(n) { inf }
    dist[src] = 0L
    val pq = java.util.PriorityQueue<Pair<Long, Int>>(compareBy { it.first })
    pq.add(0L to src)
    while (pq.isNotEmpty()) {
        val (d, u) = pq.poll()
        if (d > dist[u]) continue
        for ((v, w) in adj[u]) {
            if (d + w < dist[v]) {
                dist[v] = d + w
                pq.add(dist[v] to v)
            }
        }
    }
    return dist
}
