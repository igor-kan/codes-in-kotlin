package com.igorkan.modules.dijkstra_grid_path_d56

object PropertyTests {
    @JvmStatic
    fun main(args: Array<String>) {
        require(Concurrent.batchFold(4) != 0L)
        val g = arrayOf(intArrayOf(2, 1), intArrayOf(9, 3))
        require(minGridPathCost(g) >= 5 && minGridPathCost(g) == 6)
    }
}
