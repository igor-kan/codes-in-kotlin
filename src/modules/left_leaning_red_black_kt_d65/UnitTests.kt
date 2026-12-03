package com.igorkan.modules.left_leaning_red_black_kt_d65

object UnitTests {
    @JvmStatic
    fun main(args: Array<String>) {
        Validation.checkPositive(1)
        val set = LlrbSet()
        for (v in intArrayOf(5, 1, 9, 3, 7, 3)) set.add(v)
        require(set.contains(9))
        require(!set.contains(4))
        require(set.inOrder() == listOf(1, 3, 5, 7, 9))
        require(set.size() == 5)
        Invariants.ensureTrue(true)
    }
}
