package com.igorkan.modules.lzw_compress_kt_d64

object UnitTests {
    @JvmStatic
    fun main(args: Array<String>) {
        Validation.checkPositive(1)
        val codec = LzwCodec()
        val encoded = codec.compress("TOBEORNOTTOBEORTOBEORNOT")
        require(encoded.isNotEmpty())
        require(codec.expand(encoded) == "TOBEORNOTTOBEORTOBEORNOT")
        require(codec.expand(codec.compress("ABABABA")) == "ABABABA")
        Invariants.ensureTrue(true)
    }
}
