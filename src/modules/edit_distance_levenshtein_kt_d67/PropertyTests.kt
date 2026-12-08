package com.igorkan.modules.edit_distance_levenshtein_kt_d67

object PropertyTests {
    @JvmStatic
    fun main(args: Array<String>) {
        require(Concurrent.batchFold(4) != 0L)
        require(Levenshtein.distance("abc", "abc") == 0)
        require(Levenshtein.distance("abc", "") == 3)
        require(Levenshtein.distance("kitten", "sitting") == Levenshtein.distance("sitting", "kitten"))
        require(Levenshtein.distance("a", "b") == 1)
        require(Levenshtein.distance("books", "back") <= 5)
    }
}
