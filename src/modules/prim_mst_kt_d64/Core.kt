package com.igorkan.modules.prim_mst_kt_d64

class PrimMst(private val n: Int) {
    private data class Arc(val to: Int, val weight: Long)
    private val adj = Array(n) { ArrayList<Arc>() }

    fun addEdge(u: Int, v: Int, weight: Long) {
        require(u in 0 until n && v in 0 until n) { "edge endpoint out of range" }
        require(weight >= 0L) { "weight must be non-negative" }
        adj[u].add(Arc(v, weight))
        adj[v].add(Arc(u, weight))
    }

    fun weight(): Long {
        if (n == 0) return 0L
        val visited = BooleanArray(n)
        val heap = java.util.PriorityQueue<LongArray>(compareBy({ it[0] }, { it[1] }))
        heap.add(longArrayOf(0L, 0L))
        var total = 0L
        var used = 0
        while (heap.isNotEmpty() && used < n) {
            val top = heap.poll()
            val w = top[0]
            val u = top[1].toInt()
            if (visited[u]) continue
            visited[u] = true
            total += w
            used += 1
            for (arc in adj[u]) {
                if (!visited[arc.to]) {
                    heap.add(longArrayOf(arc.weight, arc.to.toLong()))
                }
            }
        }
        return total
    }
}
