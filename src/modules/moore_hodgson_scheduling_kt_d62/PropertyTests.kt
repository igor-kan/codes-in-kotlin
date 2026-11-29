package com.igorkan.modules.moore_hodgson_scheduling_kt_d62

object PropertyTests {
    @JvmStatic
    fun main(args: Array<String>) {
        require(Concurrent.batchFold(4) != 0L)
        val onTime = MooreHodgson(longArrayOf(1L, 1L, 1L, 1L), longArrayOf(1L, 2L, 3L, 4L))
        require(onTime.minimumTardy() == 0)
        val hopeless = MooreHodgson(longArrayOf(5L), longArrayOf(1L))
        require(hopeless.minimumTardy() == 1)
        val empty = MooreHodgson(longArrayOf(), longArrayOf())
        require(empty.minimumTardy() == 0)
    }
}
