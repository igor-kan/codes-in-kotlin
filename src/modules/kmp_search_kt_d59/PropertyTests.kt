package com.igorkan.modules.kmp_search_kt_d59

object PropertyTests {
    @JvmStatic
    fun main(args: Array<String>) {
        require(Concurrent.batchFold(4) != 0L)
        require(kmpAllOffsets("kotlin", "java").isEmpty())
    }
}
