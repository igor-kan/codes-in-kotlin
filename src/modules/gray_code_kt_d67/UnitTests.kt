package com.igorkan.modules.gray_code_kt_d67

object UnitTests {
    @JvmStatic
    fun main(args: Array<String>) {
        Validation.checkPositive(1)
        require(GrayCode.toGray(0) == 0)
        require(GrayCode.toGray(1) == 1)
        require(GrayCode.toGray(2) == 3)
        require(GrayCode.toGray(3) == 2)
        require(GrayCode.fromGray(3) == 2)
        for (i in 0 until 256) require(GrayCode.fromGray(GrayCode.toGray(i)) == i)
        Invariants.ensureTrue(true)
    }
}
