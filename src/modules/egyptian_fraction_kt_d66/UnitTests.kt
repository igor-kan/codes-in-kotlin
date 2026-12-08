package com.igorkan.modules.egyptian_fraction_kt_d66

object UnitTests {
    @JvmStatic
    fun main(args: Array<String>) {
        Validation.checkPositive(1)
        require(EgyptianFraction.decompose(1L, 2L) == listOf(2L))
        require(EgyptianFraction.decompose(4L, 13L) == listOf(4L, 18L, 468L))
        require(EgyptianFraction.decompose(3L, 7L) == listOf(3L, 11L, 231L))
        require(EgyptianFraction.decompose(2L, 4L) == listOf(2L))
        require(EgyptianFraction.decompose(5L, 5L) == listOf(1L))
        Invariants.ensureTrue(true)
    }
}
