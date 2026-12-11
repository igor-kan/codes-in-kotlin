package com.igorkan.modules.floyd_warshall_kt_d69

object FloydWarshall {
    fun allPairs(n: Int, edges: List<IntArray>): Array<LongArray> {
        require(n > 0) { "n must be positive" }
        val inf = Long.MAX_VALUE / 4
        val dist = Array(n) { LongArray(n) { inf } }
        for (i in 0 until n) dist[i][i] = 0L
        for (e in edges) {
            require(e.size == 3) { "edges must be [u, v, w]" }
            val u = e[0]
            val v = e[1]
            val w = e[2].toLong()
            require(u in 0 until n && v in 0 until n) { "endpoint out of range" }
            require(w >= 0L) { "weights must be non-negative" }
            if (w < dist[u][v]) {
                dist[u][v] = w
                dist[v][u] = w
            }
        }
        for (k in 0 until n) {
            for (i in 0 until n) {
                for (j in 0 until n) {
                    val through = dist[i][k] + dist[k][j]
                    if (through < dist[i][j]) dist[i][j] = through
                }
            }
        }
        return dist
    }
}
