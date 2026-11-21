package com.igorkan.modules.dijkstra_grid_path_d56

fun minGridPathCost(grid: Array<IntArray>): Int {
    val rows = grid.size
    val cols = grid[0].size
    val dist = Array(rows) { IntArray(cols) { Int.MAX_VALUE } }
    dist[0][0] = grid[0][0]
    val pq = java.util.PriorityQueue<IntArray>(compareBy { it[0] })
    pq.add(intArrayOf(grid[0][0], 0, 0))
    val dirs = arrayOf(intArrayOf(1, 0), intArrayOf(-1, 0), intArrayOf(0, 1), intArrayOf(0, -1))
    while (pq.isNotEmpty()) {
        val cur = pq.poll()
        val d = cur[0]; val r = cur[1]; val c = cur[2]
        if (r == rows - 1 && c == cols - 1) return d
        if (d > dist[r][c]) continue
        for (dir in dirs) {
            val nr = r + dir[0]; val nc = c + dir[1]
            if (nr in 0 until rows && nc in 0 until cols) {
                val nd = d + grid[nr][nc]
                if (nd < dist[nr][nc]) {
                    dist[nr][nc] = nd
                    pq.add(intArrayOf(nd, nr, nc))
                }
            }
        }
    }
    return dist[rows - 1][cols - 1]
}
