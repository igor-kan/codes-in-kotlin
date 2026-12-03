package com.igorkan.modules.left_leaning_red_black_kt_d65

object Benchmark {
    @JvmStatic
    fun main(args: Array<String>) {
        val t0 = System.nanoTime()
        var sink = 0L
        repeat(200) {
            sink += FastPath.quickFold(longArrayOf(1L, 2L, it.toLong()))
        }
        val ns = System.nanoTime() - t0
        println("left_leaning_red_black_kt_d65 ns=$ns sink=$sink")
    }
}
