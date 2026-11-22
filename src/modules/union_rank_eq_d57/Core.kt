package com.igorkan.modules.union_rank_eq_d57

fun equationsSatisfiable(vars: Int, eq: List<Pair<Int, Int>>, neq: List<Pair<Int, Int>>): Boolean {
    val p = IntArray(vars) { it }
    fun find(x: Int): Int {
        var cur = x
        while (p[cur] != cur) { p[cur] = p[p[cur]]; cur = p[cur] }
        return cur
    }
    for ((a, b) in eq) {
        val ra = find(a); val rb = find(b)
        if (ra != rb) p[rb] = ra
    }
    for ((a, b) in neq) {
        if (find(a) == find(b)) return false
    }
    return true
}
