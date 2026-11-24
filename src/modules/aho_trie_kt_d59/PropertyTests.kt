package com.igorkan.modules.aho_trie_kt_d59

object PropertyTests {
    @JvmStatic
    fun main(args: Array<String>) {
        require(Concurrent.batchFold(4) != 0L)
        val tr = CountTrieKt()
        tr.insert("alpha"); tr.insert("beta")
        require(tr.countPrefix("") == 2 && tr.countPrefix("z") == 0)
    }
}
