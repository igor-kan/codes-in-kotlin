package com.igorkan.modules.miller_rabin_primality_kt_d64

import java.math.BigInteger

object MillerRabin {
    private val witnesses = longArrayOf(2L, 3L, 5L, 7L, 11L, 13L, 17L, 19L, 23L, 29L, 31L, 37L)

    fun isPrime(n: Long): Boolean {
        if (n < 2L) return false
        for (p in witnesses) {
            if (n % p == 0L) return n == p
        }
        val big = BigInteger.valueOf(n)
        var d = n - 1
        var s = 0
        while (d and 1L == 0L) {
            d = d ushr 1
            s += 1
        }
        for (a in witnesses) {
            if (a >= n) continue
            var x = BigInteger.valueOf(a).modPow(BigInteger.valueOf(d), big).toLong()
            if (x == 1L || x == n - 1L) continue
            var composite = true
            for (round in 1 until s) {
                x = BigInteger.valueOf(x).multiply(BigInteger.valueOf(x)).mod(big).toLong()
                if (x == n - 1L) {
                    composite = false
                    break
                }
            }
            if (composite) return false
        }
        return true
    }
}
