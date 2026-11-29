package com.igorkan.modules.hyperloglog_estimator_kt_d62

class HyperLogLog(private val p: Int = 10) : AlgorithmContract {
    init {
        require(p in 4..16) { "precision p must be within 4..16" }
    }

    private val m: Int = 1 shl p
    private val registers: IntArray = IntArray(m)

    private fun hash64(value: Long): Long {
        var z = value + -0x61c8864680b583ebL
        z = (z xor (z ushr 33)) * -0xae502812aa7333L
        z = (z xor (z ushr 33)) * -0x3b314601e57a13adL
        return z xor (z ushr 33)
    }

    fun add(value: Long) {
        val h = hash64(value)
        val idx = (h ushr (64 - p)).toInt() and (m - 1)
        val remaining = h shl p
        val rank = java.lang.Long.numberOfLeadingZeros(remaining) - p + 1
        if (rank > registers[idx]) {
            registers[idx] = rank
        }
    }

    fun estimate(): Double {
        val alpha = when (m) {
            16 -> 0.673
            32 -> 0.697
            64 -> 0.709
            else -> 0.7213 / (1.0 + 1.079 / m.toDouble())
        }
        var harmonic = 0.0
        var zeros = 0
        for (r in registers) {
            harmonic += Math.pow(2.0, -r.toDouble())
            if (r == 0) zeros += 1
        }
        val raw = alpha * m.toDouble() * m.toDouble() / harmonic
        if (raw <= 2.5 * m && zeros > 0) {
            return m.toDouble() * Math.log(m.toDouble() / zeros.toDouble())
        }
        return raw
    }
}
