package com.igorkan.modules.damm_check_digit_kt_d66

object UnitTests {
    @JvmStatic
    fun main(args: Array<String>) {
        Validation.checkPositive(1)
        val payload = "572"
        val digit = Damm.checkDigit(payload)
        require(digit in 0..9)
        require(Damm.validate(payload + digit.toString()))
        require(!Damm.validate(payload + ((digit + 1) % 10).toString()))
        require(Damm.append("0") == "00")
        require(Damm.validate("0"))
        Invariants.ensureTrue(true)
    }
}
