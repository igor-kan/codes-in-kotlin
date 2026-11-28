package com.igorkan.modules.stable_marriage_gale_kt_d61

object UnitTests {
    @JvmStatic
    fun main(args: Array<String>) {
        Validation.checkPositive(1)
        val sm = StableMarriage(3)
        val proposers = arrayOf(intArrayOf(0, 1, 2), intArrayOf(0, 1, 2), intArrayOf(1, 0, 2))
        val receivers = arrayOf(intArrayOf(1, 0, 2), intArrayOf(0, 1, 2), intArrayOf(0, 1, 2))
        val matching = sm.match(proposers, receivers)
        require(matching.contentEquals(intArrayOf(1, 0, 2)))
        require(matching.toSet().size == 3)
        require(sm.isStable(proposers, receivers, matching))
        Invariants.ensureTrue(true)
    }
}
