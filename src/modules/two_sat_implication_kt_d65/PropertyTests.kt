package com.igorkan.modules.two_sat_implication_kt_d65

object PropertyTests {
    @JvmStatic
    fun main(args: Array<String>) {
        require(Concurrent.batchFold(4) != 0L)
        val xor = TwoSat(2)
        xor.addClause(0, true, 1, true)
        xor.addClause(0, false, 1, false)
        val ax = xor.solve()
        require(ax != null)
        require(ax!![0] != ax[1])
        require(xor.isSatisfied(ax))
        val unsat = TwoSat(1)
        unsat.addClause(0, true, 0, true)
        unsat.addClause(0, false, 0, false)
        require(unsat.solve() == null)
    }
}
