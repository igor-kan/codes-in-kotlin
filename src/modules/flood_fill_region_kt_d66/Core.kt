package com.igorkan.modules.flood_fill_region_kt_d66

object FloodFill {
    fun fill(grid: Array<IntArray>, startRow: Int, startCol: Int, newColor: Int): Int {
        require(grid.isNotEmpty() && grid.all { it.isNotEmpty() }) { "grid must be non-empty" }
        require(startRow in grid.indices) { "row outside grid" }
        require(startCol in grid[startRow].indices) { "column outside grid" }
        val rows = grid.size
        val cols = grid[0].size
        val oldColor = grid[startRow][startCol]
        if (oldColor == newColor) return 0
        val dr = intArrayOf(1, -1, 0, 0)
        val dc = intArrayOf(0, 0, 1, -1)
        val stack = ArrayDeque<Int>()
        grid[startRow][startCol] = newColor
        var changed = 1
        stack.addLast(startRow * cols + startCol)
        while (stack.isNotEmpty()) {
            val packed = stack.removeLast()
            val row = packed / cols
            val col = packed % cols
            for (k in 0..3) {
                val nr = row + dr[k]
                val nc = col + dc[k]
                if (nr in 0 until rows && nc in 0 until cols && grid[nr][nc] == oldColor) {
                    grid[nr][nc] = newColor
                    changed += 1
                    stack.addLast(nr * cols + nc)
                }
            }
        }
        return changed
    }
}
