package com.igorkan.modules.lru_cache_dlist_kt_d60

object UnitTests {
    @JvmStatic
    fun main(args: Array<String>) {
        Validation.checkPositive(1)
        val c = LruIntCache(2)
        c.put(1, 10)
        c.put(2, 20)
        require(c.get(1) == 10)
        c.put(3, 30)
        require(c.get(2) == -1 && c.get(3) == 30)
        Invariants.ensureTrue(true)
    }
}
