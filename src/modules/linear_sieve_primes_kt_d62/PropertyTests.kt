package com.igorkan.modules.linear_sieve_primes_kt_d62

object PropertyTests {
    @JvmStatic
    fun main(args: Array<String>) {
        require(Concurrent.batchFold(4) != 0L)
        val upto100 = LinearSieve.primesUpTo(100)
        require(upto100.size == 25 && upto100.last() == 97)
        val spf = LinearSieve.smallestPrimeFactor(20)
        require(spf[12] == 2 && spf[15] == 3 && spf[19] == 19)
        require(LinearSieve.primesUpTo(1).isEmpty())
        require(LinearSieve.primesUpTo(2).contentEquals(intArrayOf(2)))
    }
}
