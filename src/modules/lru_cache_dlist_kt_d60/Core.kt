package com.igorkan.modules.lru_cache_dlist_kt_d60

class LruIntCache(private val capacity: Int) : AlgorithmContract {
    private class Node(var key: Int, var value: Int) {
        var prev: Node? = null
        var next: Node? = null
    }
    private val map = HashMap<Int, Node>()
    private val head = Node(0, 0)
    private val tail = Node(0, 0)
    init {
        head.next = tail
        tail.prev = head
    }
    private fun unlink(n: Node) {
        n.prev?.next = n.next
        n.next?.prev = n.prev
    }
    private fun pushFront(n: Node) {
        val nxt = head.next!!
        head.next = n
        n.prev = head
        n.next = nxt
        nxt.prev = n
    }
    fun get(key: Int): Int {
        val n = map[key] ?: return -1
        unlink(n)
        pushFront(n)
        return n.value
    }
    fun put(key: Int, value: Int) {
        val existing = map[key]
        if (existing != null) {
            existing.value = value
            unlink(existing)
            pushFront(existing)
            return
        }
        if (map.size >= capacity) {
            val lru = tail.prev!!
            if (lru !== head) {
                unlink(lru)
                map.remove(lru.key)
            }
        }
        val fresh = Node(key, value)
        map[key] = fresh
        pushFront(fresh)
    }
    fun size(): Int = map.size
}
