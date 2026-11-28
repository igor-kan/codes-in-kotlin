package com.igorkan.modules.reservoir_sampling_kt_d61

interface AlgorithmContract {
    fun moduleSlug(): String = "reservoir_sampling_kt_d61"
    fun version(): Int = 1
    fun isThreadSafe(): Boolean = true
}
