package com.igorkan.modules.bloom_filter_membership_kt_d63

class BloomFilter(private val bits: Int = 1024, private val hashes: Int = 3) {
    init {
        require(bits > 0) { "bits must be positive" }
        require(hashes > 0) { "hashes must be positive" }
    }

    private val table = BooleanArray(bits)
    private var inserted = 0

    private fun index(value: String, seed: Int): Int {
        var h = seed * -0x61c88647
        for (ch in value) {
            h = h * 31 + ch.code
        }
        return Math.floorMod(h, bits)
    }

    fun add(value: String) {
        for (s in 0 until hashes) {
            table[index(value, s)] = true
        }
        inserted += 1
    }

    fun mightContain(value: String): Boolean {
        for (s in 0 until hashes) {
            if (!table[index(value, s)]) {
                return false
            }
        }
        return true
    }

    fun size(): Int = inserted
}
