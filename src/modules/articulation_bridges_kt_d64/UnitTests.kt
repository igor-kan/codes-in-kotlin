package com.igorkan.modules.articulation_bridges_kt_d64

object UnitTests {
    @JvmStatic
    fun main(args: Array<String>) {
        Validation.checkPositive(1)
        val art = ArticulationDetector(5)
        art.addEdge(0, 1); art.addEdge(1, 2); art.addEdge(2, 0); art.addEdge(1, 3); art.addEdge(3, 4)
        require(art.articulationPoints().sorted() == listOf(1, 3))
        require(art.bridges().sortedBy { it.first } == listOf(1 to 3, 3 to 4))
        Invariants.ensureTrue(true)
    }
}
