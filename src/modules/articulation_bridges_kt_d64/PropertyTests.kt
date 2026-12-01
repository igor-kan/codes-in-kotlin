package com.igorkan.modules.articulation_bridges_kt_d64

object PropertyTests {
    @JvmStatic
    fun main(args: Array<String>) {
        require(Concurrent.batchFold(4) != 0L)
        val tri = ArticulationDetector(3)
        tri.addEdge(0, 1); tri.addEdge(1, 2); tri.addEdge(2, 0)
        require(tri.articulationPoints().isEmpty())
        require(tri.bridges().isEmpty())
        val path = ArticulationDetector(4)
        path.addEdge(0, 1); path.addEdge(1, 2); path.addEdge(2, 3)
        require(path.articulationPoints().sorted() == listOf(1, 2))
        require(path.bridges().size == 3)
    }
}
