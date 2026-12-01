package com.igorkan.modules.graham_scan_hull_kt_d64

object PropertyTests {
    @JvmStatic
    fun main(args: Array<String>) {
        require(Concurrent.batchFold(4) != 0L)
        val gh = GrahamHull()
        require(gh.hull(listOf(HullPoint(1, 1))).size == 1)
        require(gh.hull(listOf(HullPoint(0, 0), HullPoint(1, 0))).size == 2)
        val collinear = gh.hull(listOf(HullPoint(0, 0), HullPoint(1, 1), HullPoint(2, 2)))
        require(collinear.size == 2)
    }
}
