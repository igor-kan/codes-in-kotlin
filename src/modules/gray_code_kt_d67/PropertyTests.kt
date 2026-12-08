package com.igorkan.modules.gray_code_kt_d67

object PropertyTests {
    @JvmStatic
    fun main(args: Array<String>) {
        require(Concurrent.batchFold(4) != 0L)
        val seq = GrayCode.sequence(8)
        require(seq.size == 256)
        for (i in 1 until seq.size) {
            val diff = seq[i] xor seq[i - 1]
            require(Integer.bitCount(diff) == 1)
        }
        for (i in 0 until 1024) require(GrayCode.fromGray(GrayCode.toGray(i)) == i)
    }
}
