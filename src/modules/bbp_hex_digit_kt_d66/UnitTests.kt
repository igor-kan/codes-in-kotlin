package com.igorkan.modules.bbp_hex_digit_kt_d66

object UnitTests {
    @JvmStatic
    fun main(args: Array<String>) {
        Validation.checkPositive(1)
        require(BbpHexDigit.digit(0) == 2)
        require(BbpHexDigit.digit(1) == 4)
        require(BbpHexDigit.digit(2) == 3)
        require(BbpHexDigit.digit(3) == 15)
        require(BbpHexDigit.digit(4) == 6)
        require(BbpHexDigit.digit(5) == 10)
        Invariants.ensureTrue(true)
    }
}
