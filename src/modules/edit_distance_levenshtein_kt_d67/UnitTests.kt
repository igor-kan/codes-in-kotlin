package com.igorkan.modules.edit_distance_levenshtein_kt_d67

object UnitTests {
    @JvmStatic
    fun main(args: Array<String>) {
        Validation.checkPositive(1)
        require(Levenshtein.distance("kitten", "sitting") == 3)
        require(Levenshtein.distance("flaw", "lawn") == 2)
        require(Levenshtein.distance("", "abc") == 3)
        require(Levenshtein.distance("same", "same") == 0)
        Invariants.ensureTrue(true)
    }
}
