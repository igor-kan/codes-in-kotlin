package com.igorkan.modules.flood_fill_region_kt_d66

object PropertyTests {
    @JvmStatic
    fun main(args: Array<String>) {
        require(Concurrent.batchFold(4) != 0L)
        val full = Array(4) { IntArray(4) { 1 } }
        require(FloodFill.fill(full, 0, 0, 7) == 16)
        require(full.all { row -> row.all { it == 7 } })
        val pair = arrayOf(intArrayOf(0, 0), intArrayOf(0, 0))
        require(FloodFill.fill(pair, 1, 1, 5) == 4)
        require(FloodFill.fill(pair, 0, 0, 5) == 0)
        val stripe = arrayOf(intArrayOf(1, 2, 1), intArrayOf(1, 2, 1))
        require(FloodFill.fill(stripe, 0, 0, 9) == 2)
        require(stripe[0][1] == 2 && stripe[1][1] == 2)
    }
}
