package com.igorkan.modules.skew_heap_meld_kt_d61

object UnitTests {
    @JvmStatic
    fun main(args: Array<String>) {
        Validation.checkPositive(1)
        val h = SkewHeap()
        for (x in longArrayOf(5L, 3L, 8L, 1L)) h.push(x)
        require(h.pop() == 1L && h.pop() == 3L)
        require(h.peek() == 5L && h.size == 2)
        Invariants.ensureTrue(true)
    }
}
