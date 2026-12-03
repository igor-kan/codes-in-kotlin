package com.igorkan.modules.bron_kerbosch_cliques_kt_d65

class BronKerbosch(private val n: Int) {
    private val adj = Array(n) { BooleanArray(n) }

    fun addEdge(u: Int, v: Int) {
        require(u in 0 until n && v in 0 until n) { "edge endpoint out of range" }
        if (u != v) {
            adj[u][v] = true
            adj[v][u] = true
        }
    }

    private fun neighbors(v: Int): Set<Int> {
        val res = HashSet<Int>()
        for (w in 0 until n) if (adj[v][w]) res.add(w)
        return res
    }

    fun maximalCliques(): List<List<Int>> {
        if (n == 0) return emptyList()
        val out = ArrayList<List<Int>>()
        val r = ArrayList<Int>()
        val p = HashSet<Int>()
        val x = HashSet<Int>()
        for (i in 0 until n) p.add(i)
        fun search(r: MutableList<Int>, p: MutableSet<Int>, x: MutableSet<Int>) {
            if (p.isEmpty() && x.isEmpty()) {
                out.add(r.sorted())
                return
            }
            val pivot = (p + x).firstOrNull() ?: -1
            val candidates = if (pivot == -1) p.toList() else p.filter { !adj[pivot][it] }
            for (v in candidates) {
                val nv = neighbors(v)
                r.add(v)
                search(r, p.filter { it in nv }.toMutableSet(), x.filter { it in nv }.toMutableSet())
                r.removeAt(r.size - 1)
                p.remove(v)
                x.add(v)
            }
        }
        search(r, p, x)
        return out.sortedBy { it.toString() }
    }
}
