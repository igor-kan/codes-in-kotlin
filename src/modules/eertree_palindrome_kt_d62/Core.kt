package com.igorkan.modules.eertree_palindrome_kt_d62

class PalindromicTree(text: String) : AlgorithmContract {
    private class Node(val length: Int) {
        val next = HashMap<Char, Int>()
        var link: Int = 0
    }

    private val nodes = ArrayList<Node>()
    private val chars = ArrayList<Char>()
    private var last = 1

    init {
        nodes.add(Node(-1))
        nodes.add(Node(0))
        nodes[0].link = 0
        nodes[1].link = 0
        for (ch in text) append(ch)
    }

    private fun extendable(at: Int): Int {
        var cur = last
        while (true) {
            val curLen = nodes[cur].length
            if (at - 1 - curLen >= 0 && chars[at - 1 - curLen] == chars[at]) return cur
            cur = nodes[cur].link
        }
    }

    private fun append(ch: Char) {
        chars.add(ch)
        val pos = chars.size - 1
        val base = extendable(pos)
        val existing = nodes[base].next[ch]
        if (existing != null) {
            last = existing
            return
        }
        val created = nodes.size
        nodes.add(Node(nodes[base].length + 2))
        nodes[base].next[ch] = created
        if (nodes[created].length == 1) {
            nodes[created].link = 1
            last = created
            return
        }
        var linkCur = nodes[base].link
        while (true) {
            val curLen = nodes[linkCur].length
            if (pos - 1 - curLen >= 0 && chars[pos - 1 - curLen] == ch) break
            linkCur = nodes[linkCur].link
        }
        nodes[created].link = nodes[linkCur].next[ch] ?: 1
        last = created
    }

    fun distinctPalindromes(): Int = nodes.size - 2
}
