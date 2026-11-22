package com.igorkan.modules.topo_cycle_chk_d57

object PropertyTests {
    @JvmStatic
    fun main(args: Array<String>) {
        require(Concurrent.batchFold(4) != 0L)
        require(hasDirectedCycle(1, listOf(0 to 0)))
    }
}
