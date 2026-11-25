package com.igorkan.modules.sliding_log_rate_kt_d60

object UnitTests {
    @JvmStatic
    fun main(args: Array<String>) {
        Validation.checkPositive(1)
        val lim = SlidingWindowLimiter(2, 100L)
        require(lim.allow(10L) && lim.allow(50L))
        require(!lim.allow(90L))
        require(lim.allow(111L))
        Invariants.ensureTrue(true)
    }
}
