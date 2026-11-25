package com.igorkan.modules.sliding_log_rate_kt_d60

interface AlgorithmContract {
    fun moduleSlug(): String = "sliding_log_rate_kt_d60"
    fun version(): Int = 1
    fun isThreadSafe(): Boolean = true
}
