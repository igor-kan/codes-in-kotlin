package com.igorkan.modules.dancing_links_exact_cover_kt_d61

object UnitTests {
    @JvmStatic
    fun main(args: Array<String>) {
        Validation.checkPositive(1)
        val dlx = DancingLinksExactCover(4)
        require(dlx.addRow(intArrayOf(0, 1)) == 0)
        require(dlx.addRow(intArrayOf(2, 3)) == 1)
        val sols = dlx.solve(5)
        require(sols.size == 1)
        require(sols[0].sorted() == listOf(0, 1))
        Invariants.ensureTrue(true)
    }
}
