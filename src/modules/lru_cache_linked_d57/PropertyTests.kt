package com.igorkan.modules.lru_cache_linked_d57

object PropertyTests {
    @JvmStatic
    fun main(args: Array<String>) {
        require(Concurrent.batchFold(4) != 0L)
        val c = BoundedLru<Int, Int>(3)
        for (i in 0 until 15) c.put(i % 6, i)
        require(c.size() <= 3)
    }
}
