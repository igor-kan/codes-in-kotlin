package com.igorkan.modules.bron_kerbosch_cliques_kt_d65

object PropertyTests {
    @JvmStatic
    fun main(args: Array<String>) {
        require(Concurrent.batchFold(4) != 0L)
        val complete = BronKerbosch(4)
        for (i in 0 until 4) for (j in i + 1 until 4) complete.addEdge(i, j)
        require(complete.maximalCliques() == listOf(listOf(0, 1, 2, 3)))
        val path = BronKerbosch(3)
        path.addEdge(0, 1); path.addEdge(1, 2)
        require(path.maximalCliques().map { it.size }.sorted() == listOf(2, 2))
    }
}
