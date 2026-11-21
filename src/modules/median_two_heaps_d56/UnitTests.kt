package com.igorkan.modules.median_two_heaps_d56

object UnitTests {
    @JvmStatic
    fun main(args: Array<String>) {
        Validation.checkPositive(1)
        val dm = DualHeapMedian()
        dm.add(5); dm.add(15); dm.add(1); dm.add(3)
        require(kotlin.math.abs(dm.median() - 4.0) < 1e-9)
        dm.add(2)
        require(kotlin.math.abs(dm.median() - 3.0) < 1e-9)
        Invariants.ensureTrue(true)
    }
}
