package com.igorkan.modules.dijkstra_pq_kt_d59

object PropertyTests {
    @JvmStatic
    fun main(args: Array<String>) {
        require(Concurrent.batchFold(4) != 0L)
        val d = dijkstraDistKt(2, 1, listOf(Triple(0, 1, 5L)))
        require(d[0] >= 1_000_000_000_000L)
    }
}
