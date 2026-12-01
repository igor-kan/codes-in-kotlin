package com.igorkan.modules.prim_mst_kt_d64

object PropertyTests {
    @JvmStatic
    fun main(args: Array<String>) {
        require(Concurrent.batchFold(4) != 0L)
        require(PrimMst(1).weight() == 0L)
        val disconnected = PrimMst(3)
        disconnected.addEdge(0, 1, 9L)
        require(disconnected.weight() == 9L)
        val cycle = PrimMst(3)
        cycle.addEdge(0, 1, 4L); cycle.addEdge(1, 2, 4L); cycle.addEdge(2, 0, 4L)
        require(cycle.weight() == 8L)
    }
}
