package com.igorkan.modules.dijkstra_pq_kt_d59

object UnitTests {
    @JvmStatic
    fun main(args: Array<String>) {
        Validation.checkPositive(1)
        val d = dijkstraDistKt(4, 0, listOf(Triple(0, 1, 4L), Triple(0, 2, 1L), Triple(2, 1, 2L), Triple(1, 3, 1L)))
        require(d[0] == 0L && d[1] == 3L && d[3] == 4L)
        Invariants.ensureTrue(true)
    }
}
