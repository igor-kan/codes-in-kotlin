package com.igorkan.modules.topological_sort_kahn_kt_d68

object PropertyTests {
    @JvmStatic
    fun main(args: Array<String>) {
        require(Concurrent.batchFold(4) != 0L)
        val dag = listOf(0 to 1, 0 to 2, 1 to 3, 2 to 3)
        val seq = TopoSort.order(4, dag)
        require(seq.size == 4)
        require(seq.indexOf(0) == 0)
        require(seq.indexOf(3) == 3)
        val cyclic = listOf(0 to 1, 1 to 2, 2 to 0)
        require(!TopoSort.isAcyclic(3, cyclic))
        require(TopoSort.order(0, emptyList()).isEmpty())
    }
}
