package com.igorkan.modules.left_leaning_red_black_kt_d65

class LlrbSet {
    private class Node(val key: Int) {
        var left: Node? = null
        var right: Node? = null
        var red = false
    }

    private var root: Node? = null
    private var sz = 0

    private fun isRed(node: Node?): Boolean = node?.red ?: false

    private fun rotateLeft(h: Node): Node {
        val x = h.right!!
        h.right = x.left
        x.left = h
        x.red = h.red
        h.red = true
        return x
    }

    private fun rotateRight(h: Node): Node {
        val x = h.left!!
        h.left = x.right
        x.right = h
        x.red = h.red
        h.red = true
        return x
    }

    private fun flip(h: Node) {
        h.red = !h.red
        h.left?.let { it.red = !it.red }
        h.right?.let { it.red = !it.red }
    }

    private fun fix(h0: Node): Node {
        var h = h0
        if (isRed(h.right) && !isRed(h.left)) h = rotateLeft(h)
        if (isRed(h.left) && isRed(h.left?.left)) h = rotateRight(h)
        if (isRed(h.left) && isRed(h.right)) flip(h)
        return h
    }

    fun contains(key: Int): Boolean {
        var node = root
        while (node != null) {
            val cur = node
            when {
                key < cur.key -> node = cur.left
                key > cur.key -> node = cur.right
                else -> return true
            }
        }
        return false
    }

    fun add(key: Int) {
        if (contains(key)) return
        root = insert(root, key)
        root?.red = false
        sz += 1
    }

    private fun insert(node: Node?, key: Int): Node {
        val cur = node ?: return Node(key).also { it.red = true }
        when {
            key < cur.key -> cur.left = insert(cur.left, key)
            key > cur.key -> cur.right = insert(cur.right, key)
            else -> return cur
        }
        return fix(cur)
    }

    fun size(): Int = sz

    fun inOrder(): List<Int> {
        val out = ArrayList<Int>()
        fun walk(node: Node?) {
            val cur = node ?: return
            walk(cur.left)
            out.add(cur.key)
            walk(cur.right)
        }
        walk(root)
        return out
    }
}
