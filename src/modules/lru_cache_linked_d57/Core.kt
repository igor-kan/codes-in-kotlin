package com.igorkan.modules.lru_cache_linked_d57

class BoundedLru<K, V>(private val cap: Int) {
    private val map = object : java.util.LinkedHashMap<K, V>(cap + 1, 0.75f, true) {
        override fun removeEldestEntry(eldest: MutableMap.MutableEntry<K, V>): Boolean = size > cap
    }

    fun get(key: K): V? = map[key]
    fun put(key: K, value: V) { map[key] = value }
    fun size(): Int = map.size
}
