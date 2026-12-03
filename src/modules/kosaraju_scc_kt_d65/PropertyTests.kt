package com.igorkan.modules.kosaraju_scc_kt_d65

object PropertyTests {
    @JvmStatic
    fun main(args: Array<String>) {
        require(Concurrent.batchFold(4) != 0L)
        val dag = KosarajuScc(3)
        dag.addEdge(0, 1); dag.addEdge(1, 2)
        val parts = dag.components()
        require(parts.size == 3)
        require(parts.all { it.size == 1 })
        val empty = KosarajuScc(0)
        require(empty.components().isEmpty())
    }
}
