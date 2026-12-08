package com.igorkan.modules.flood_fill_region_kt_d66

object UnitTests {
    @JvmStatic
    fun main(args: Array<String>) {
        Validation.checkPositive(1)
        val grid = arrayOf(
            intArrayOf(1, 1, 0),
            intArrayOf(1, 0, 0),
            intArrayOf(0, 0, 2)
        )
        val changed = FloodFill.fill(grid, 0, 0, 3)
        require(changed == 3)
        require(grid[0][0] == 3 && grid[1][0] == 3)
        require(grid[2][2] == 2)
        require(FloodFill.fill(grid, 0, 0, 3) == 0)
        Invariants.ensureTrue(true)
    }
}
