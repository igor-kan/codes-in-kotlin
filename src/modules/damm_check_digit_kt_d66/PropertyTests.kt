package com.igorkan.modules.damm_check_digit_kt_d66

object PropertyTests {
    @JvmStatic
    fun main(args: Array<String>) {
        require(Concurrent.batchFold(4) != 0L)
        var checked = 0
        for (n in 0..99) {
            val payload = n.toString()
            val full = Damm.append(payload)
            require(Damm.validate(full))
            val head = if (full[0] == '9') '8' else (full[0] + 1)
            require(!Damm.validate(head + full.substring(1)))
            checked += 1
        }
        require(checked == 100)
        require(Damm.validate("0"))
    }
}
