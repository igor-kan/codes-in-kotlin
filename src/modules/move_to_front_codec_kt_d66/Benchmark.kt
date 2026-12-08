package com.igorkan.modules.move_to_front_codec_kt_d66

object Benchmark {
    @JvmStatic
    fun main(args: Array<String>) {
        val t0 = System.nanoTime()
        var sink = 0L
        repeat(200) {
            sink += FastPath.quickFold(longArrayOf(1L, 2L, it.toLong()))
        }
        val ns = System.nanoTime() - t0
        println("move_to_front_codec_kt_d66 ns=$ns sink=$sink")
    }
}
