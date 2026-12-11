package com.igorkan.modules.activity_selection_kt_d69

object UnitTests {
    @JvmStatic
    fun main(args: Array<String>) {
        Validation.checkPositive(1)
        val sample = listOf(
            Activity(1, 4), Activity(3, 5), Activity(0, 6), Activity(5, 7), Activity(3, 9),
            Activity(5, 9), Activity(6, 10), Activity(8, 11), Activity(8, 12), Activity(2, 14), Activity(12, 16))
        require(ActivitySelection.select(sample).size == 4)
        require(ActivitySelection.select(emptyList()).isEmpty())
        require(ActivitySelection.select(listOf(Activity(2, 3))).size == 1)
        Invariants.ensureTrue(true)
    }
}
