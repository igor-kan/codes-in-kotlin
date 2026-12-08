package com.igorkan.modules.subset_sum_bitset_kt_d67

object SubsetSumBitset {
    fun reachable(values: IntArray, target: Int): Boolean {
        require(target in 0..62) { "target must be between 0 and 62" }
        var bits = 1L
        val mask = (1L shl (target + 1)) - 1L
        for (value in values) {
            require(value >= 0) { "values must be non-negative" }
            if (value <= target) {
                bits = bits or (bits shl value)
            }
            bits = bits and mask
        }
        return ((bits ushr target) and 1L) == 1L
    }

    fun reachableCount(values: IntArray, target: Int): Int {
        require(target in 0..62) { "target out of range" }
        var bits = 1L
        val mask = (1L shl (target + 1)) - 1L
        for (value in values) {
            if (value in 0..target) {
                bits = bits or (bits shl value)
            }
            bits = bits and mask
        }
        return java.lang.Long.bitCount(bits)
    }
}
