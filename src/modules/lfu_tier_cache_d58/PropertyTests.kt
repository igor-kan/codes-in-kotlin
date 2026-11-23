package com.igorkan.modules.lfu_tier_cache_d58

object PropertyTests {
    @JvmStatic
    fun main(args: Array<String>) {
        require(Concurrent.batchFold(4) != 0L)
        val c = LfuTierCache(1)
        c.put(5, 50); c.put(6, 60)
        require(c.get(5) == -1 && c.get(6) == 60)
    }
}
