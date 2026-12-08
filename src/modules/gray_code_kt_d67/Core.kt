package com.igorkan.modules.gray_code_kt_d67

object GrayCode {
    fun toGray(n: Int): Int = n xor (n ushr 1)

    fun fromGray(g: Int): Int {
        var n = 0
        var mask = g
        while (mask != 0) {
            n = n xor mask
            mask = mask ushr 1
        }
        return n
    }

    fun sequence(bits: Int): IntArray {
        require(bits in 0..30) { "bit width out of range" }
        val size = 1 shl bits
        return IntArray(size) { toGray(it) }
    }
}
