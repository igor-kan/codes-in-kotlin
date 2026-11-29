package com.igorkan.modules.hyperloglog_estimator_kt_d62

object UnitTests {
    @JvmStatic
    fun main(args: Array<String>) {
        Validation.checkPositive(1)
        val hll = HyperLogLog(10)
        for (v in 1L..1000L) hll.add(v * 2654435761L)
        val estimate = hll.estimate()
        require(estimate > 600.0 && estimate < 1600.0)
        Invariants.ensureTrue(true)
    }
}
