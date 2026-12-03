package com.igorkan.modules.ternary_search_tree_map_kt_d65

object PropertyTests {
    @JvmStatic
    fun main(args: Array<String>) {
        require(Concurrent.batchFold(4) != 0L)
        val tst = TernarySearchTree()
        tst.put("a", 10L)
        tst.put("ab", 11L)
        tst.put("b", 12L)
        require(tst.size() == 3)
        tst.put("a", 99L)
        require(tst.size() == 3)
        require(tst.get("a") == 99L)
        require(tst.get("") == null)
        require(tst.keys() == listOf("a", "ab", "b"))
    }
}
