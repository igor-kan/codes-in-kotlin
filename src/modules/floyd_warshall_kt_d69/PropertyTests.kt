package com.igorkan.modules.floyd_warshall_kt_d69

object PropertyTests {
    @JvmStatic
    fun main(args: Array<String>) {
        require(Concurrent.batchFold(4) != 0L)
        val chain = listOf(intArrayOf(0, 1, 1), intArrayOf(1, 2, 1), intArrayOf(2, 3, 1))
        val d = FloydWarshall.allPairs(4, chain)
        for (i in 0 until 4) {
            require(d[i][i] == 0L)
            for (j in 0 until 4) require(d[i][j] == d[j][i])
        }
        for (k in 0 until 4) for (i in 0 until 4) for (j in 0 until 4) {
            require(d[i][j] <= d[i][k] + d[k][j])
        }
        require(FloydWarshall.allPairs(1, emptyList())[0][0] == 0L)
    }
}
