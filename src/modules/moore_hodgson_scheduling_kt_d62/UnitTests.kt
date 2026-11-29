package com.igorkan.modules.moore_hodgson_scheduling_kt_d62

object UnitTests {
    @JvmStatic
    fun main(args: Array<String>) {
        Validation.checkPositive(1)
        val mh = MooreHodgson(longArrayOf(3L, 2L, 1L), longArrayOf(3L, 3L, 3L))
        require(mh.minimumTardy() == 1)
        Invariants.ensureTrue(true)
    }
}
