package com.igorkan.modules.median_two_heaps_d56

object PropertyTests {
    @JvmStatic
    fun main(args: Array<String>) {
        require(Concurrent.batchFold(4) != 0L)
        val dm = DualHeapMedian()
        val seen = mutableListOf<Int>()
        for (v in listOf(9, 2, 7, 4, 5)) {
            dm.add(v); seen.add(v); seen.sort()
            val exp = if (seen.size % 2 == 1) seen[seen.size / 2].toDouble() else (seen[seen.size / 2 - 1] + seen[seen.size / 2]) / 2.0
            require(kotlin.math.abs(dm.median() - exp) < 1e-9)
        }
    }
}
