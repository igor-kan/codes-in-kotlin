package com.igorkan.modules.egyptian_fraction_kt_d66

object EgyptianFraction {
    fun decompose(numerator: Long, denominator: Long): List<Long> {
        require(numerator > 0L) { "numerator must be positive" }
        require(denominator > 0L) { "denominator must be positive" }
        var n = numerator
        var d = denominator
        val parts = ArrayList<Long>()
        while (n != 0L) {
            val unit = (d + n - 1L) / n
            parts.add(unit)
            n = n * unit - d
            d = d * unit
            val g = gcd(n, d)
            if (g > 1L) {
                n /= g
                d /= g
            }
        }
        return parts
    }

    private fun gcd(a: Long, b: Long): Long {
        var x = if (a < 0L) -a else a
        var y = if (b < 0L) -b else b
        while (y != 0L) {
            val t = x % y
            x = y
            y = t
        }
        return if (x == 0L) 1L else x
    }
}
