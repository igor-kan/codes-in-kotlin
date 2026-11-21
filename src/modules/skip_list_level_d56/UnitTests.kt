package com.igorkan.modules.skip_list_level_d56

object UnitTests {
    @JvmStatic
    fun main(args: Array<String>) {
        Validation.checkPositive(1)
        val el = ExpressList(intArrayOf(3, 11, 17, 25, 42, 61, 88, 99), 3)
        require(el.contains(42) && el.contains(3) && !el.contains(50))
        Invariants.ensureTrue(true)
    }
}
