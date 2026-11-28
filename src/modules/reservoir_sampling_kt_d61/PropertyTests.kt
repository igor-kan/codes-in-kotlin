package com.igorkan.modules.reservoir_sampling_kt_d61

object PropertyTests {
    @JvmStatic
    fun main(args: Array<String>) {
        require(Concurrent.batchFold(4) != 0L)
        val one = ReservoirSampler(1)
        val rnd = kotlin.random.Random(99)
        for (v in 1L..200L) one.offer(v, rnd)
        require(one.sample().size == 1 && one.sample()[0] in 1L..200L)
        val wide = ReservoirSampler(10)
        for (v in 1L..4L) wide.offer(v, rnd)
        require(wide.sample() == listOf(1L, 2L, 3L, 4L))
    }
}
