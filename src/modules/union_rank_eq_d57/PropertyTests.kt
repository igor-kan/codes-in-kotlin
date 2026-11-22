package com.igorkan.modules.union_rank_eq_d57

object PropertyTests {
    @JvmStatic
    fun main(args: Array<String>) {
        require(Concurrent.batchFold(4) != 0L)
        require(!equationsSatisfiable(2, emptyList(), listOf(1 to 1)))
    }
}
