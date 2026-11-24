package com.igorkan.modules.matrix_fib_kt_d59

object PropertyTests {
    @JvmStatic
    fun main(args: Array<String>) {
        require(Concurrent.batchFold(4) != 0L)
        require((fibModKt(15L) + fibModKt(16L)) % 1_000_000_007L == fibModKt(17L))
    }
}
