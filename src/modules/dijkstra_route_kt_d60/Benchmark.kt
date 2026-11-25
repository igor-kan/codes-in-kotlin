package com.igorkan.modules.dijkstra_route_kt_d60

object Benchmark {
    @JvmStatic
    fun main(args: Array<String>) {
        val t0 = System.nanoTime()
        var sink = 0L
        repeat(200) {
            sink += FastPath.quickFold(longArrayOf(1L, 2L, it.toLong()))
        }
        val ns = System.nanoTime() - t0
        println("dijkstra_route_kt_d60 ns=$ns sink=$sink")
    }
}
