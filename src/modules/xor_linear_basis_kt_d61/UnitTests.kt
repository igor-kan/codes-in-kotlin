package com.igorkan.modules.xor_linear_basis_kt_d61

object UnitTests {
    @JvmStatic
    fun main(args: Array<String>) {
        Validation.checkPositive(1)
        val basis = XorLinearBasis()
        require(basis.insert(1L) && basis.insert(2L) && basis.insert(4L))
        require(!basis.insert(3L))
        require(basis.rank() == 3)
        require(basis.maxXor() == 7L)
        require(basis.minimize(7L) == 0L)
        Invariants.ensureTrue(true)
    }
}
