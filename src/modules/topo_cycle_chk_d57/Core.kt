package com.igorkan.modules.topo_cycle_chk_d57

fun hasDirectedCycle(n: Int, edges: List<Pair<Int, Int>>): Boolean {
    val adj = Array(n) { mutableListOf<Int>() }
    for ((u, v) in edges) adj[u].add(v)
    val color = IntArray(n)
    fun dfs(u: Int): Boolean {
        color[u] = 1
        for (v in adj[u]) {
            if (color[v] == 1) return true
            if (color[v] == 0 && dfs(v)) return true
        }
        color[u] = 2
        return false
    }
    for (i in 0 until n) if (color[i] == 0 && dfs(i)) return true
    return false
}
