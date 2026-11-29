package com.igorkan.modules.hyperloglog_estimator_kt_d62

interface AlgorithmContract {
    fun moduleSlug(): String = "hyperloglog_estimator_kt_d62"
    fun version(): Int = 1
    fun isThreadSafe(): Boolean = true
}
