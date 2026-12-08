package com.igorkan.modules.egyptian_fraction_kt_d66

object PropertyTests {
    @JvmStatic
    fun main(args: Array<String>) {
        require(Concurrent.batchFold(4) != 0L)
        var checked = 0
        for (num in 1..9) {
            for (den in (num + 1)..15) {
                val parts = EgyptianFraction.decompose(num.toLong(), den.toLong())
                require(parts.isNotEmpty())
                for (i in 1 until parts.size) {
                    require(parts[i] > parts[i - 1])
                }
                var sumNum = 0L
                var sumDen = 1L
                for (q in parts) {
                    sumNum = sumNum * q + sumDen
                    sumDen *= q
                }
                require(sumNum * den.toLong() == sumDen * num.toLong())
                checked += 1
            }
        }
        require(checked > 0)
    }
}
