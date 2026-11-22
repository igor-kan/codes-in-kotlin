package com.igorkan.modules.trie_prefix_score_d57

object UnitTests {
    @JvmStatic
    fun main(args: Array<String>) {
        Validation.checkPositive(1)
        val ms = MapSumTrie()
        ms.insert("apple", 3)
        require(ms.sumPrefix("ap") == 3)
        ms.insert("app", 2)
        require(ms.sumPrefix("ap") == 5)
        ms.insert("apple", 10)
        require(ms.sumPrefix("ap") == 12)
        Invariants.ensureTrue(true)
    }
}
