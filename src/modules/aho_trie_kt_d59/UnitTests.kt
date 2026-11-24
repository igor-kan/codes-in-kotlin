package com.igorkan.modules.aho_trie_kt_d59

object UnitTests {
    @JvmStatic
    fun main(args: Array<String>) {
        Validation.checkPositive(1)
        val tr = CountTrieKt()
        tr.insert("apple"); tr.insert("app"); tr.insert("apricot")
        require(tr.countPrefix("ap") == 3 && tr.countPrefix("app") == 2)
        Invariants.ensureTrue(true)
    }
}
