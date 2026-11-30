package com.igorkan.modules.floyd_warshall_apsp_kt_d63

object UnitTests {
    @JvmStatic
    fun main(args: Array<String>) {
        Validation.checkPositive(1)
        val fw = FloydWarshall(4)
        fw.addEdge(0, 1, 3L)
        fw.addEdge(0, 2, 8L)
        fw.addEdge(1, 2, 2L)
        fw.addEdge(2, 3, 1L)
        fw.addEdge(1, 3, 7L)
        val d = fw.solve()
        require(d[0][2] == 5L && d[0][3] == 6L && d[3][0] == Long.MAX_VALUE / 4)
        Invariants.ensureTrue(true)
    }
}
