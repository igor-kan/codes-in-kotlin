package com.igorkan.modules.union_rank_eq_d57

object UnitTests {
    @JvmStatic
    fun main(args: Array<String>) {
        Validation.checkPositive(1)
        require(!equationsSatisfiable(3, listOf(0 to 1, 1 to 2), listOf(0 to 2)))
        require(equationsSatisfiable(4, listOf(0 to 1, 2 to 3), listOf(0 to 2)))
        Invariants.ensureTrue(true)
    }
}
