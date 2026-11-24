package com.igorkan.modules.matrix_fib_kt_d59

object UnitTests {
    @JvmStatic
    fun main(args: Array<String>) {
        Validation.checkPositive(1)
        require(fibModKt(10L) == 55L && fibModKt(50L) == 586268941L)
        Invariants.ensureTrue(true)
    }
}
