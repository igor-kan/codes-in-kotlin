package com.igorkan.modules.ternary_search_tree_map_kt_d65

class TernarySearchTree {
    private class Node(val ch: Char) {
        var value: Long? = null
        var lo: Node? = null
        var eq: Node? = null
        var hi: Node? = null
    }

    private var root: Node? = null
    private var sz = 0

    fun size(): Int = sz

    fun put(key: String, value: Long) {
        require(key.isNotEmpty()) { "key must be non-empty" }
        val existing = get(key)
        root = putNode(root, key, 0, value)
        if (existing == null) sz += 1
    }

    private fun putNode(node0: Node?, key: String, depth: Int, value: Long): Node {
        val ch = key[depth]
        val node = node0 ?: Node(ch)
        when {
            ch < node.ch -> node.lo = putNode(node.lo, key, depth, value)
            ch > node.ch -> node.hi = putNode(node.hi, key, depth, value)
            depth + 1 == key.length -> node.value = value
            else -> node.eq = putNode(node.eq, key, depth + 1, value)
        }
        return node
    }

    fun get(key: String): Long? {
        if (key.isEmpty()) return null
        var node = root
        var depth = 0
        while (true) {
            val cur = node ?: return null
            val ch = key[depth]
            when {
                ch < cur.ch -> node = cur.lo
                ch > cur.ch -> node = cur.hi
                depth + 1 == key.length -> return cur.value
                else -> {
                    depth += 1
                    node = cur.eq
                }
            }
        }
    }

    fun keys(): List<String> {
        val out = ArrayList<String>()
        val buffer = StringBuilder()
        fun walk(node: Node?) {
            val cur = node ?: return
            walk(cur.lo)
            buffer.append(cur.ch)
            if (cur.value != null) out.add(buffer.toString())
            walk(cur.eq)
            buffer.setLength(buffer.length - 1)
            walk(cur.hi)
        }
        walk(root)
        return out
    }
}
