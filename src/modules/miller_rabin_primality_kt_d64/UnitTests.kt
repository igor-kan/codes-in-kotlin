package com.igorkan.modules.miller_rabin_primality_kt_d64

object UnitTests {
    @JvmStatic
    fun main(args: Array<String>) {
        Validation.checkPositive(1)
        require(MillerRabin.isPrime(2L))
        require(MillerRabin.isPrime(97L))
        require(MillerRabin.isPrime(7919L))
        require(!MillerRabin.isPrime(1L))
        require(!MillerRabin.isPrime(100L))
        Invariants.ensureTrue(true)
    }
}
