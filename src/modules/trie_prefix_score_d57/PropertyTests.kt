package com.igorkan.modules.trie_prefix_score_d57

object PropertyTests {
    @JvmStatic
    fun main(args: Array<String>) {
        require(Concurrent.batchFold(4) != 0L)
        val ms = MapSumTrie()
        ms.insert("kotlin", 7)
        require(ms.sumPrefix("java") == 0 && ms.sumPrefix("") == 7)
    }
}
