package com.igorkan.modules.prim_mst_kt_d64

object UnitTests {
    @JvmStatic
    fun main(args: Array<String>) {
        Validation.checkPositive(1)
        val prim = PrimMst(4)
        prim.addEdge(0, 1, 1L); prim.addEdge(1, 2, 2L); prim.addEdge(0, 2, 5L); prim.addEdge(2, 3, 3L)
        require(prim.weight() == 6L)
        Invariants.ensureTrue(true)
    }
}
