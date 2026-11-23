package com.igorkan.modules.lfu_tier_cache_d58

class LfuTierCache(private val cap: Int) {
    private val vals = mutableMapOf<Int, Int>()
    private val freqs = mutableMapOf<Int, Int>()
    private val tiers = mutableMapOf<Int, LinkedHashSet<Int>>()
    private var minFreq = 0

    private fun touch(key: Int) {
        val f = freqs[key]!!
        tiers[f]!!.remove(key)
        if (tiers[f]!!.isEmpty() && f == minFreq) minFreq++
        freqs[key] = f + 1
        tiers.getOrPut(f + 1) { LinkedHashSet() }.add(key)
    }

    fun get(key: Int): Int {
        val v = vals[key] ?: return -1
        touch(key)
        return v
    }

    fun put(key: Int, value: Int) {
        if (cap <= 0) return
        if (vals.containsKey(key)) { vals[key] = value; touch(key); return }
        if (vals.size >= cap) {
            val evict = tiers[minFreq]!!.first()
            tiers[minFreq]!!.remove(evict)
            vals.remove(evict); freqs.remove(evict)
        }
        vals[key] = value; freqs[key] = 1
        tiers.getOrPut(1) { LinkedHashSet() }.add(key)
        minFreq = 1
    }
}
