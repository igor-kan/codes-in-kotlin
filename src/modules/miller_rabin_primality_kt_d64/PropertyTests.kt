package com.igorkan.modules.miller_rabin_primality_kt_d64

object PropertyTests {
    @JvmStatic
    fun main(args: Array<String>) {
        require(Concurrent.batchFold(4) != 0L)
        require(!MillerRabin.isPrime(-7L))
        require(!MillerRabin.isPrime(9L))
        require(MillerRabin.isPrime(104729L))
        require(!MillerRabin.isPrime(104730L))
        val primes = intArrayOf(2, 3, 5, 7, 11, 13, 17, 19, 23, 29, 31)
        for (p in primes) {
            require(MillerRabin.isPrime(p.toLong()))
        }
    }
}
