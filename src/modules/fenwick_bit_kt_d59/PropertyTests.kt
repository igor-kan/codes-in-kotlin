package com.igorkan.modules.fenwick_bit_kt_d59

object PropertyTests {
    @JvmStatic
    fun main(args: Array<String>) {
        require(Concurrent.batchFold(4) != 0L)
        val fw = FenwickBit(4)
        for (i in 0 until 4) fw.add(i, (i + 1).toLong())
        require(fw.rangeSum(0, 3) == 10L)
    }
}
