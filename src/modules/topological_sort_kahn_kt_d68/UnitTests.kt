package com.igorkan.modules.topological_sort_kahn_kt_d68

object UnitTests {
    @JvmStatic
    fun main(args: Array<String>) {
        Validation.checkPositive(1)
        val edges = listOf(5 to 2, 5 to 0, 4 to 0, 4 to 1, 2 to 3, 3 to 1)
        val ord = TopoSort.order(6, edges)
        require(ord.size == 6)
        require(TopoSort.isAcyclic(6, edges))
        require(ord.indexOf(5) < ord.indexOf(2))
        require(ord.indexOf(4) < ord.indexOf(1))
        Invariants.ensureTrue(true)
    }
}
