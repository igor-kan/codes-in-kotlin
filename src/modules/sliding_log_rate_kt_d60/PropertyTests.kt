package com.igorkan.modules.sliding_log_rate_kt_d60

object PropertyTests {
    @JvmStatic
    fun main(args: Array<String>) {
        require(Concurrent.batchFold(4) != 0L)
        val lim = SlidingWindowLimiter(3, 50L)
        var okCount = 0
        for (t in listOf(0L, 10L, 20L, 30L, 60L)) {
            if (lim.allow(t)) okCount++
        }
        require(okCount == 4 && lim.activeCount() <= 3)
    }
}
