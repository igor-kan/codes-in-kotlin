package com.igorkan.modules.matrix_fib_kt_d59

fun fibModKt(n: Long): Long {
    if (n <= 1L) return n
    val mod = 1_000_000_007L
    fun mul(a: Array<LongArray>, b: Array<LongArray>): Array<LongArray> {
        val c = Array(2) { LongArray(2) }
        for (i in 0..1) for (k in 0..1) for (j in 0..1) {
            c[i][j] = (c[i][j] + a[i][k] * b[k][j]) % mod
        }
        return c
    }
    var res = arrayOf(longArrayOf(1L, 0L), longArrayOf(0L, 1L))
    var base = arrayOf(longArrayOf(1L, 1L), longArrayOf(1L, 0L))
    var e = n - 1L
    while (e > 0L) {
        if ((e and 1L) != 0L) res = mul(res, base)
        base = mul(base, base)
        e = e shr 1
    }
    return res[0][0]
}
