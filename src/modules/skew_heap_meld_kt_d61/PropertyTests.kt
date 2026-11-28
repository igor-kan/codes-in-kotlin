package com.igorkan.modules.skew_heap_meld_kt_d61

object PropertyTests {
    @JvmStatic
    fun main(args: Array<String>) {
        require(Concurrent.batchFold(4) != 0L)
        val a = SkewHeap()
        val b = SkewHeap()
        for (x in 1..5) a.push(x.toLong())
        for (x in 6..10) b.push(x.toLong())
        a.meldWith(b)
        require(a.size == 10)
        var last = 0L
        while (true) {
            val v = a.pop() ?: break
            require(v > last)
            last = v
        }
        require(last == 10L)
    }
}
