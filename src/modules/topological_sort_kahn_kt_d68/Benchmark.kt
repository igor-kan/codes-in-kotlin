package com.igorkan.modules.topological_sort_kahn_kt_d68

object Benchmark {
    @JvmStatic
    fun main(args: Array<String>) {
        val t0 = System.nanoTime()
        var sink = 0L
        repeat(200) {
            sink += FastPath.quickFold(longArrayOf(1L, 2L, it.toLong()))
        }
        val ns = System.nanoTime() - t0
        println("topological_sort_kahn_kt_d68 ns=$ns sink=$sink")
    }
}
