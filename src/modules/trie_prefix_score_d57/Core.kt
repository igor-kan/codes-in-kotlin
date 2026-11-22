package com.igorkan.modules.trie_prefix_score_d57

class MapSumTrie {
    private class Node {
        val children = mutableMapOf<Char, Node>()
        var sum = 0
    }
    private val root = Node()
    private val prevVals = mutableMapOf<String, Int>()

    fun insert(key: String, value: Int) {
        val delta = value - (prevVals[key] ?: 0)
        prevVals[key] = value
        var cur = root
        cur.sum += delta
        for (ch in key) {
            cur = cur.children.getOrPut(ch) { Node() }
            cur.sum += delta
        }
    }

    fun sumPrefix(prefix: String): Int {
        var cur: Node? = root
        for (ch in prefix) {
            cur = cur?.children?.get(ch) ?: return 0
        }
        return cur?.sum ?: 0
    }
}
