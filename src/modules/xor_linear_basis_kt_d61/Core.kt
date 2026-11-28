package com.igorkan.modules.xor_linear_basis_kt_d61

class XorLinearBasis : AlgorithmContract {
    private val basis = LongArray(63)

    fun insert(value: Long): Boolean {
        var x = value
        for (bit in 62 downTo 0) {
            if (((x ushr bit) and 1L) == 0L) continue
            if (basis[bit] == 0L) {
                basis[bit] = x
                return true
            }
            x = x xor basis[bit]
        }
        return false
    }

    fun maxXor(): Long {
        var result = 0L
        for (bit in 62 downTo 0) {
            val candidate = result xor basis[bit]
            if (candidate > result) result = candidate
        }
        return result
    }

    fun minimize(value: Long): Long {
        var x = value
        for (bit in 62 downTo 0) {
            val pivot = basis[bit]
            if (pivot != 0L && (x xor pivot) < x) x = x xor pivot
        }
        return x
    }

    fun rank(): Int = basis.count { it != 0L }

    fun pivotAt(bit: Int): Long = basis[bit]
}
