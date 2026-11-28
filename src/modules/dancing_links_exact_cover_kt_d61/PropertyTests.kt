package com.igorkan.modules.dancing_links_exact_cover_kt_d61

object PropertyTests {
    @JvmStatic
    fun main(args: Array<String>) {
        require(Concurrent.batchFold(4) != 0L)
        val dlx = DancingLinksExactCover(3)
        dlx.addRow(intArrayOf(0, 1, 2))
        dlx.addRow(intArrayOf(0, 1))
        dlx.addRow(intArrayOf(2))
        val sols = dlx.solve(5)
        require(sols.size == 2)
        for (solution in sols) {
            val union = HashSet<Int>()
            var overlap = false
            for (row in solution) {
                for (c in dlx.coverageOf(row)) {
                    if (!union.add(c)) overlap = true
                }
            }
            require(!overlap && union.size == 3)
        }
    }
}
