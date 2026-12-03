package com.igorkan.modules.thompson_nfa_regex_kt_d65

object Benchmark {
    @JvmStatic
    fun main(args: Array<String>) {
        val t0 = System.nanoTime()
        var sink = 0L
        repeat(200) {
            sink += FastPath.quickFold(longArrayOf(1L, 2L, it.toLong()))
        }
        val ns = System.nanoTime() - t0
        println("thompson_nfa_regex_kt_d65 ns=$ns sink=$sink")
    }
}
