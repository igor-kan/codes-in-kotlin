package com.igorkan.modules.aho_trie_kt_d59

class CountTrieKt {
    private class N { val ch = arrayOfNulls<N>(26); var pfx = 0; var end = 0 }
    private val root = N()

    fun insert(w: String) {
        var cur = root; cur.pfx++
        for (c in w) {
            val idx = c - 'a'
            var nxt = cur.ch[idx]
            if (nxt == null) { nxt = N(); cur.ch[idx] = nxt }
            cur = nxt; cur.pfx++
        }
        cur.end++
    }

    fun countPrefix(p: String): Int {
        var cur: N? = root
        for (c in p) {
            cur = cur?.ch?.get(c - 'a') ?: return 0
        }
        return cur?.pfx ?: 0
    }
}
