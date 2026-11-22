package com.igorkan.modules.lru_cache_linked_d57

object UnitTests {
    @JvmStatic
    fun main(args: Array<String>) {
        Validation.checkPositive(1)
        val c = BoundedLru<Int, String>(2)
        c.put(1, "one"); c.put(2, "two")
        require(c.get(1) == "one")
        c.put(3, "three")
        require(c.get(2) == null && c.get(3) == "three")
        Invariants.ensureTrue(true)
    }
}
