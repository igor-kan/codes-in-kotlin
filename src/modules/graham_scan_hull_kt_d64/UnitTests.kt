package com.igorkan.modules.graham_scan_hull_kt_d64

object UnitTests {
    @JvmStatic
    fun main(args: Array<String>) {
        Validation.checkPositive(1)
        val gh = GrahamHull()
        val square = listOf(HullPoint(0, 0), HullPoint(2, 0), HullPoint(2, 2), HullPoint(0, 2), HullPoint(1, 1))
        val hull = gh.hull(square)
        require(hull.size == 4)
        require(hull.none { it == HullPoint(1, 1) })
        Invariants.ensureTrue(true)
    }
}
