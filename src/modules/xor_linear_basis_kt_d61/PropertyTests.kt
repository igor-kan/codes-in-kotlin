package com.igorkan.modules.xor_linear_basis_kt_d61

object PropertyTests {
    @JvmStatic
    fun main(args: Array<String>) {
        require(Concurrent.batchFold(4) != 0L)
        val values = longArrayOf(5L, 12L, 9L, 3L)
        val basis = XorLinearBasis()
        for (v in values) basis.insert(v)
        var brute = 0L
        val masks = 1 shl values.size
        for (mask in 0 until masks) {
            var acc = 0L
            for (i in values.indices) {
                if (((mask ushr i) and 1) == 1) acc = acc xor values[i]
            }
            if (acc > brute) brute = acc
        }
        require(basis.maxXor() == brute)
        require(basis.minimize(brute) == 0L)
        require(basis.rank() <= values.size)
    }
}
