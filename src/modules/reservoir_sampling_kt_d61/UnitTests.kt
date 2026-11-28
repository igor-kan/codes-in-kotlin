package com.igorkan.modules.reservoir_sampling_kt_d61

object UnitTests {
    @JvmStatic
    fun main(args: Array<String>) {
        Validation.checkPositive(1)
        val rs = ReservoirSampler(3)
        val rnd = kotlin.random.Random(7)
        for (v in 1L..5L) rs.offer(v, rnd)
        require(rs.sample().size == 3 && rs.seenCount() == 5L)
        require(rs.sample().all { it in 1L..5L })
        Invariants.ensureTrue(true)
    }
}
