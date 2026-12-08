package com.igorkan.modules.damm_check_digit_kt_d66

object Benchmark {
    @JvmStatic
    fun main(args: Array<String>) {
        val t0 = System.nanoTime()
        var sink = 0L
        repeat(200) {
            sink += FastPath.quickFold(longArrayOf(1L, 2L, it.toLong()))
        }
        val ns = System.nanoTime() - t0
        println("damm_check_digit_kt_d66 ns=$ns sink=$sink")
    }
}
