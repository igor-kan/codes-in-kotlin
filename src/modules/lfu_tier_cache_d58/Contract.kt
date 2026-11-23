package com.igorkan.modules.lfu_tier_cache_d58

interface AlgorithmContract {
    fun moduleSlug(): String = "lfu_tier_cache_d58"
    fun version(): Int = 1
    fun isThreadSafe(): Boolean = true
}
