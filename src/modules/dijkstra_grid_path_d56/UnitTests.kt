package com.igorkan.modules.dijkstra_grid_path_d56

object UnitTests {
    @JvmStatic
    fun main(args: Array<String>) {
        Validation.checkPositive(1)
        val g = arrayOf(intArrayOf(1, 3, 1), intArrayOf(1, 5, 1), intArrayOf(4, 2, 1))
        require(minGridPathCost(g) == 7)
        Invariants.ensureTrue(true)
    }
}
