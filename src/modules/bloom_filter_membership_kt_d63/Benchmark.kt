package com.igorkan.modules.bloom_filter_membership_kt_d63

object Benchmark {
    @JvmStatic
    fun main(args: Array<String>) {
        val t0 = System.nanoTime()
        var sink = 0L
        repeat(200) {
            sink += FastPath.quickFold(longArrayOf(1L, 2L, it.toLong()))
        }
        val ns = System.nanoTime() - t0
        println("bloom_filter_membership_kt_d63 ns=$ns sink=$sink")
    }
}
