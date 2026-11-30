package com.igorkan.modules.floyd_warshall_apsp_kt_d63

object PropertyTests {
    @JvmStatic
    fun main(args: Array<String>) {
        require(Concurrent.batchFold(4) != 0L)
        val direct = FloydWarshall(2)
        direct.addEdge(0, 1, 10L)
        require(direct.solve()[0][1] == 10L)
        direct.addEdge(0, 1, 4L)
        require(direct.solve()[0][1] == 4L)
        require(FloydWarshall(0).solve().isEmpty())
        val diag = FloydWarshall(3).solve()
        for (i in 0 until 3) {
            require(diag[i][i] == 0L)
        }
    }
}
