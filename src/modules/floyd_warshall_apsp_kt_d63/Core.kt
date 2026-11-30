package com.igorkan.modules.floyd_warshall_apsp_kt_d63

class FloydWarshall(private val n: Int) {
    private val inf = Long.MAX_VALUE / 4
    private val dist = Array(n) { LongArray(n) { inf } }

    init {
        require(n >= 0) { "n must be non-negative" }
        for (i in 0 until n) {
            dist[i][i] = 0L
        }
    }

    fun addEdge(from: Int, to: Int, weight: Long) {
        require(from in 0 until n && to in 0 until n) { "edge endpoint out of range" }
        require(weight >= 0L) { "weight must be non-negative" }
        if (weight < dist[from][to]) {
            dist[from][to] = weight
        }
    }

    fun solve(): Array<LongArray> {
        val out = Array(n) { dist[it].copyOf() }
        for (k in 0 until n) {
            for (i in 0 until n) {
                if (out[i][k] >= inf) continue
                for (j in 0 until n) {
                    val via = out[i][k] + out[k][j]
                    if (via < out[i][j]) {
                        out[i][j] = via
                    }
                }
            }
        }
        return out
    }
}
