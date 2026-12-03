package com.igorkan.modules.ternary_search_tree_map_kt_d65

object Benchmark {
    @JvmStatic
    fun main(args: Array<String>) {
        val t0 = System.nanoTime()
        var sink = 0L
        repeat(200) {
            sink += FastPath.quickFold(longArrayOf(1L, 2L, it.toLong()))
        }
        val ns = System.nanoTime() - t0
        println("ternary_search_tree_map_kt_d65 ns=$ns sink=$sink")
    }
}
