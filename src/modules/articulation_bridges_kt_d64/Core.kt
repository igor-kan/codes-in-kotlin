package com.igorkan.modules.articulation_bridges_kt_d64

class ArticulationDetector(private val n: Int) {
    private val adj = Array(n) { ArrayList<Int>() }

    fun addEdge(u: Int, v: Int) {
        require(u in 0 until n && v in 0 until n) { "edge endpoint out of range" }
        adj[u].add(v)
        adj[v].add(u)
    }

    fun bridges(): List<Pair<Int, Int>> {
        val tin = IntArray(n) { -1 }
        val low = IntArray(n)
        var timer = 0
        val result = ArrayList<Pair<Int, Int>>()
        fun dfs(v: Int, parent: Int) {
            tin[v] = timer
            low[v] = timer
            timer += 1
            for (to in adj[v]) {
                if (to == parent) continue
                if (tin[to] != -1) {
                    low[v] = minOf(low[v], tin[to])
                } else {
                    dfs(to, v)
                    low[v] = minOf(low[v], low[to])
                    if (low[to] > tin[v]) {
                        result.add(v to to)
                    }
                }
            }
        }
        for (v in 0 until n) {
            if (tin[v] == -1) dfs(v, -1)
        }
        return result
    }

    fun articulationPoints(): List<Int> {
        val tin = IntArray(n) { -1 }
        val low = IntArray(n)
        val isCut = BooleanArray(n)
        var timer = 0
        fun dfs(v: Int, parent: Int) {
            tin[v] = timer
            low[v] = timer
            timer += 1
            var children = 0
            for (to in adj[v]) {
                if (to == parent) continue
                if (tin[to] != -1) {
                    low[v] = minOf(low[v], tin[to])
                } else {
                    dfs(to, v)
                    low[v] = minOf(low[v], low[to])
                    if (parent != -1 && low[to] >= tin[v]) {
                        isCut[v] = true
                    }
                    children += 1
                }
            }
            if (parent == -1 && children > 1) {
                isCut[v] = true
            }
        }
        for (v in 0 until n) {
            if (tin[v] == -1) dfs(v, -1)
        }
        return (0 until n).filter { isCut[it] }
    }
}
