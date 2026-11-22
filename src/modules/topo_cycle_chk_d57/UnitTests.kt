package com.igorkan.modules.topo_cycle_chk_d57

object UnitTests {
    @JvmStatic
    fun main(args: Array<String>) {
        Validation.checkPositive(1)
        require(!hasDirectedCycle(3, listOf(0 to 1, 1 to 2, 0 to 2)))
        require(hasDirectedCycle(3, listOf(0 to 1, 1 to 2, 2 to 0)))
        Invariants.ensureTrue(true)
    }
}
