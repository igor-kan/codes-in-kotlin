package com.igorkan.modules.linear_sieve_primes_kt_d62

object UnitTests {
    @JvmStatic
    fun main(args: Array<String>) {
        Validation.checkPositive(1)
        val primes = LinearSieve.primesUpTo(30)
        require(primes.contentEquals(intArrayOf(2, 3, 5, 7, 11, 13, 17, 19, 23, 29)))
        Invariants.ensureTrue(true)
    }
}
