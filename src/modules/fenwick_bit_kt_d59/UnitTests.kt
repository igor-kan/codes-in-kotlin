package com.igorkan.modules.fenwick_bit_kt_d59

object UnitTests {
    @JvmStatic
    fun main(args: Array<String>) {
        Validation.checkPositive(1)
        val fw = FenwickBit(6)
        fw.add(1, 10L); fw.add(3, 5L); fw.add(5, -2L)
        require(fw.rangeSum(1, 5) == 13L && fw.rangeSum(0, 2) == 10L)
        Invariants.ensureTrue(true)
    }
}
