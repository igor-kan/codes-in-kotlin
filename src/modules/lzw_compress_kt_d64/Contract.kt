package com.igorkan.modules.lzw_compress_kt_d64

interface AlgorithmContract {
    fun moduleSlug(): String = "lzw_compress_kt_d64"
    fun version(): Int = 1
    fun isThreadSafe(): Boolean = true
}
