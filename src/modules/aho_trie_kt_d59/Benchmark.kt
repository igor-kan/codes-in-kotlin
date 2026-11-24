package com.igorkan.modules.aho_trie_kt_d59

object Benchmark {
    @JvmStatic
    fun main(args: Array<String>) {
        val t0 = System.nanoTime()
        var sink = 0L
        repeat(200) {
            sink += FastPath.quickFold(longArrayOf(1L, 2L, it.toLong()))
        }
        val ns = System.nanoTime() - t0
        println("aho_trie_kt_d59 ns=$ns sink=$sink")
    }
}
