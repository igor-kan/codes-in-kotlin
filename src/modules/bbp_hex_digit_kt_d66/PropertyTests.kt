package com.igorkan.modules.bbp_hex_digit_kt_d66

object PropertyTests {
    @JvmStatic
    fun main(args: Array<String>) {
        require(Concurrent.batchFold(4) != 0L)
        for (n in 0..15) {
            val d = BbpHexDigit.digit(n)
            require(d in 0..15)
        }
        val prefix = (0..5).map { BbpHexDigit.digit(it).toString(16).uppercase() }.joinToString("")
        require(prefix == "243F6A")
        require(BbpHexDigit.digit(0) != BbpHexDigit.digit(1))
    }
}
