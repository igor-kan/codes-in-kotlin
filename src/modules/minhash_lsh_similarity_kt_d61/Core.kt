package com.igorkan.modules.minhash_lsh_similarity_kt_d61

class MinHashLsh(private val numHashes: Int, private val bands: Int) : AlgorithmContract {
    init {
        require(numHashes > 0 && bands > 0) { "hash and band counts must be positive" }
        require(numHashes % bands == 0) { "hash count must be divisible by band count" }
    }

    private val rows: Int = numHashes / bands

    private fun tokenHash(token: String, seed: Long): Long {
        var h = seed xor 0x3C6EF372FE94F82BL
        for (ch in token) {
            h = h xor ch.code.toLong()
            h *= 1099511628211L
        }
        return h
    }

    fun signature(shingles: Set<String>): LongArray {
        val sig = LongArray(numHashes) { Long.MAX_VALUE }
        for (token in shingles) {
            for (i in 0 until numHashes) {
                val value = tokenHash(token, 0x100000001B3L * (i + 1))
                if (value < sig[i]) sig[i] = value
            }
        }
        return sig
    }

    fun estimateJaccard(a: Set<String>, b: Set<String>): Double {
        if (a.isEmpty() && b.isEmpty()) return 1.0
        val sa = signature(a)
        val sb = signature(b)
        var same = 0
        for (i in 0 until numHashes) {
            if (sa[i] == sb[i]) same += 1
        }
        return same.toDouble() / numHashes.toDouble()
    }

    fun candidatePairs(items: List<Set<String>>): List<Pair<Int, Int>> {
        val buckets = HashMap<Long, MutableList<Int>>()
        val found = LinkedHashSet<Pair<Int, Int>>()
        for ((index, item) in items.withIndex()) {
            val sig = signature(item)
            for (band in 0 until bands) {
                var mixed = 0x100000001B3L
                for (r in 0 until rows) {
                    mixed = mixed * 31L + sig[band * rows + r]
                }
                val key = (band.toLong() shl 48) xor mixed
                val bucket = buckets.getOrPut(key) { ArrayList() }
                for (other in bucket) {
                    if (other < index) found.add(other to index) else found.add(index to other)
                }
                bucket.add(index)
            }
        }
        return found.toList()
    }
}
