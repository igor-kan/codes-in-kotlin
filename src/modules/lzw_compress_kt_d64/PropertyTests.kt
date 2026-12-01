package com.igorkan.modules.lzw_compress_kt_d64

object PropertyTests {
    @JvmStatic
    fun main(args: Array<String>) {
        require(Concurrent.batchFold(4) != 0L)
        val codec = LzwCodec()
        require(codec.compress("").isEmpty())
        require(codec.expand(codec.compress("")) == "")
        require(codec.expand(codec.compress("A")) == "A")
        val longText = (1..50).joinToString("") { "abcde"[it % 5].toString() }
        require(codec.expand(codec.compress(longText)) == longText)
    }
}
