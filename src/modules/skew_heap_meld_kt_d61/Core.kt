package com.igorkan.modules.skew_heap_meld_kt_d61

class SkewHeap : AlgorithmContract {
    private data class Node(val value: Long, var left: Node? = null, var right: Node? = null)
    private var root: Node? = null
    var size: Int = 0
        private set
    private fun merge(a: Node?, b: Node?): Node? {
        if (a == null) return b
        if (b == null) return a
        if (a.value > b.value) return merge(b, a)
        a.right = merge(a.right, b)
        val held = a.left
        a.left = a.right
        a.right = held
        return a
    }
    fun push(value: Long) {
        root = merge(root, Node(value))
        size += 1
    }
    fun peek(): Long? = root?.value
    fun pop(): Long? {
        val top = root ?: return null
        root = merge(top.left, top.right)
        size -= 1
        return top.value
    }
    fun meldWith(other: SkewHeap) {
        root = merge(root, other.root)
        size += other.size
    }
}
