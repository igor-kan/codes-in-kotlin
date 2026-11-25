package com.igorkan.modules.lru_cache_dlist_kt_d60

object PropertyTests {
    @JvmStatic
    fun main(args: Array<String>) {
        require(Concurrent.batchFold(4) != 0L)
        val c = LruIntCache(3)
        for (i in 1..10) c.put(i, i * 2)
        require(c.size() == 3 && c.get(8) == 16 && c.get(1) == -1)
    }
}
