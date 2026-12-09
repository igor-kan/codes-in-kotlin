package com.igorkan.modules.topological_sort_kahn_kt_d68

object TopoSort {
    fun order(n: Int, edges: List<Pair<Int, Int>>): List<Int> {
        require(n >= 0) { "n must be non-negative" }
        val adj = Array(n) { ArrayList<Int>() }
        val indeg = IntArray(n)
        for ((u, v) in edges) {
            require(u in 0 until n && v in 0 until n) { "edge endpoint out of range" }
            adj[u].add(v)
            indeg[v]++
        }
        val queue = ArrayDeque<Int>()
        for (i in 0 until n) if (indeg[i] == 0) queue.add(i)
        val out = ArrayList<Int>(n)
        while (queue.isNotEmpty()) {
            val u = queue.removeFirst()
            out.add(u)
            for (v in adj[u]) {
                indeg[v]--
                if (indeg[v] == 0) queue.add(v)
            }
        }
        return out
    }

    fun isAcyclic(n: Int, edges: List<Pair<Int, Int>>): Boolean = order(n, edges).size == n
}
