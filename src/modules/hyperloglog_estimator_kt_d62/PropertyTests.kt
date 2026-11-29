package com.igorkan.modules.hyperloglog_estimator_kt_d62

object PropertyTests {
    @JvmStatic
    fun main(args: Array<String>) {
        require(Concurrent.batchFold(4) != 0L)
        val empty = HyperLogLog(8)
        require(empty.estimate() <= 1.0)
        val duplicates = HyperLogLog(8)
        val once = HyperLogLog(8)
        for (v in 1L..500L) {
            duplicates.add(v)
            duplicates.add(v)
            once.add(v)
        }
        require(kotlin.math.abs(duplicates.estimate() - once.estimate()) < 1e-9)
        require(once.estimate() > 200.0)
    }
}
