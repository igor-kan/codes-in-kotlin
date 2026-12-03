package com.igorkan.modules.bron_kerbosch_cliques_kt_d65

object UnitTests {
    @JvmStatic
    fun main(args: Array<String>) {
        Validation.checkPositive(1)
        val bk = BronKerbosch(4)
        bk.addEdge(0, 1); bk.addEdge(1, 2); bk.addEdge(0, 2)
        val cliques = bk.maximalCliques()
        require(cliques.map { it.size }.sorted() == listOf(1, 3))
        require(cliques.any { it == listOf(0, 1, 2) })
        require(cliques.any { it == listOf(3) })
        Invariants.ensureTrue(true)
    }
}
