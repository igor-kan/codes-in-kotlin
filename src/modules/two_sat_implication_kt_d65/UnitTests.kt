package com.igorkan.modules.two_sat_implication_kt_d65

object UnitTests {
    @JvmStatic
    fun main(args: Array<String>) {
        Validation.checkPositive(1)
        val sat = TwoSat(2)
        sat.addClause(0, true, 0, true)
        sat.addClause(1, false, 1, false)
        val assignment = sat.solve()
        require(assignment != null)
        val a = assignment!!
        require(a[0] && !a[1])
        require(sat.isSatisfied(a))
        Invariants.ensureTrue(true)
    }
}
