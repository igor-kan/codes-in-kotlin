package com.igorkan.modules.bbp_hex_digit_kt_d66

import kotlin.math.floor

object BbpHexDigit {
    private fun powMod16(exponent: Int, modulus: Int): Long {
        var result = 1L
        var base = 16L % modulus
        var exp = exponent
        while (exp > 0) {
            if ((exp and 1) == 1) result = (result * base) % modulus
            base = (base * base) % modulus
            exp = exp shr 1
        }
        return result
    }

    private fun series(j: Int, n: Int): Double {
        var sum = 0.0
        for (k in 0..n) {
            val denominator = 8 * k + j
            sum += powMod16(n - k, denominator).toDouble() / denominator.toDouble()
        }
        var fraction = 1.0 / 16.0
        var k = n + 1
        while (fraction > 1e-17) {
            val denominator = 8 * k + j
            sum += fraction / denominator.toDouble()
            fraction /= 16.0
            k += 1
        }
        return sum
    }

    fun digit(n: Int): Int {
        require(n >= 0) { "digit index must be non-negative" }
        val value = 4.0 * series(1, n) - 2.0 * series(4, n) - series(5, n) - series(6, n)
        val fractional = value - floor(value)
        return floor(fractional * 16.0).toInt()
    }
}
