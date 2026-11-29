package com.igorkan.modules.linear_sieve_primes_kt_d62

object LinearSieve : AlgorithmContract {
    fun primesUpTo(limit: Int): IntArray {
        require(limit >= 0) { "limit must be non-negative" }
        if (limit < 2) return IntArray(0)
        val isComposite = BooleanArray(limit + 1)
        val primes = ArrayList<Int>()
        for (i in 2..limit) {
            if (!isComposite[i]) primes.add(i)
            var j = 0
            while (j < primes.size && i.toLong() * primes[j] <= limit) {
                isComposite[i * primes[j]] = true
                if (i % primes[j] == 0) break
                j += 1
            }
        }
        return primes.toIntArray()
    }

    fun smallestPrimeFactor(limit: Int): IntArray {
        require(limit >= 1) { "limit must be at least one" }
        val spf = IntArray(limit + 1)
        for (i in 2..limit) {
            if (spf[i] == 0) {
                spf[i] = i
                if (i.toLong() * i <= limit) {
                    var j = i * i
                    while (j <= limit) {
                        if (spf[j] == 0) spf[j] = i
                        j += i
                    }
                }
            }
        }
        return spf
    }
}
