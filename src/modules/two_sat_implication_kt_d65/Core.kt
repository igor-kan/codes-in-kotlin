package com.igorkan.modules.two_sat_implication_kt_d65

class TwoSat(private val n: Int) {
    private data class Clause(val a: Int, val av: Boolean, val b: Int, val bv: Boolean)
    private val adj = Array(2 * n) { ArrayList<Int>() }
    private val clauses = ArrayList<Clause>()

    private fun literal(variable: Int, value: Boolean): Int = 2 * variable + (if (value) 1 else 0)
    private fun negate(lit: Int): Int = lit xor 1

    fun addClause(v1: Int, b1: Boolean, v2: Int, b2: Boolean) {
        require(v1 in 0 until n && v2 in 0 until n) { "variable out of range" }
        clauses.add(Clause(v1, b1, v2, b2))
        val a = literal(v1, b1)
        val b = literal(v2, b2)
        adj[negate(a)].add(b)
        adj[negate(b)].add(a)
    }

    fun solve(): BooleanArray? {
        val nodes = 2 * n
        val seen = BooleanArray(nodes)
        val order = ArrayList<Int>()
        fun dfsForward(u: Int) {
            seen[u] = true
            for (w in adj[u]) if (!seen[w]) dfsForward(w)
            order.add(u)
        }
        for (u in 0 until nodes) if (!seen[u]) dfsForward(u)
        val radj = Array(nodes) { ArrayList<Int>() }
        for (u in 0 until nodes) for (w in adj[u]) radj[w].add(u)
        val comp = IntArray(nodes) { -1 }
        var id = 0
        fun dfsReverse(u: Int) {
            comp[u] = id
            for (w in radj[u]) if (comp[w] == -1) dfsReverse(w)
        }
        for (u in order.asReversed()) {
            if (comp[u] == -1) {
                dfsReverse(u)
                id += 1
            }
        }
        val assign = BooleanArray(n)
        for (v in 0 until n) {
            val f = comp[literal(v, false)]
            val t = comp[literal(v, true)]
            if (f == t) return null
            assign[v] = t > f
        }
        return assign
    }

    fun isSatisfied(assign: BooleanArray): Boolean =
        clauses.all { (assign[it.a] == it.av) || (assign[it.b] == it.bv) }
}
