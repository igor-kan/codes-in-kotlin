package com.igorkan.modules.ternary_search_tree_map_kt_d65

object UnitTests {
    @JvmStatic
    fun main(args: Array<String>) {
        Validation.checkPositive(1)
        val tst = TernarySearchTree()
        tst.put("cat", 1L)
        tst.put("dog", 2L)
        tst.put("car", 3L)
        tst.put("cart", 4L)
        tst.put("do", 5L)
        require(tst.get("cat") == 1L)
        require(tst.get("cart") == 4L)
        require(tst.get("do") == 5L)
        require(tst.get("ca") == null)
        require(tst.keys() == listOf("car", "cart", "cat", "do", "dog"))
        require(tst.size() == 5)
        Invariants.ensureTrue(true)
    }
}
