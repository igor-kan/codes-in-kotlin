package com.igorkan.modules.kosaraju_scc_kt_d65

object UnitTests {
    @JvmStatic
    fun main(args: Array<String>) {
        Validation.checkPositive(1)
        val g = KosarajuScc(5)
        g.addEdge(0, 1); g.addEdge(1, 2); g.addEdge(2, 0)
        g.addEdge(2, 3); g.addEdge(3, 4)
        val comps = g.components()
        require(comps.size == 3)
        require(comps.map { it.size }.sorted() == listOf(1, 1, 3))
        Invariants.ensureTrue(true)
    }
}
