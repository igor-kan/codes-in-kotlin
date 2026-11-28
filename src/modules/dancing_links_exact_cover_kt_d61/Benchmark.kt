package com.igorkan.modules.dancing_links_exact_cover_kt_d61

object Benchmark {
    @JvmStatic
    fun main(args: Array<String>) {
        val t0 = System.nanoTime()
        var sink = 0L
        repeat(200) {
            sink += FastPath.quickFold(longArrayOf(1L, 2L, it.toLong()))
        }
        val ns = System.nanoTime() - t0
        println("dancing_links_exact_cover_kt_d61 ns=$ns sink=$sink")
    }
}
