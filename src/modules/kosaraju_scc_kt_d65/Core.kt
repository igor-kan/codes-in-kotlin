package com.igorkan.modules.kosaraju_scc_kt_d65

class KosarajuScc(private val n: Int) {
    private val adj = Array(n) { ArrayList<Int>() }
    private val radj = Array(n) { ArrayList<Int>() }

    fun addEdge(u: Int, v: Int) {
        require(u in 0 until n && v in 0 until n) { "edge endpoint out of range" }
        adj[u].add(v)
        radj[v].add(u)
    }

    fun components(): List<List<Int>> {
        val seen = BooleanArray(n)
        val order = ArrayList<Int>()
        fun dfsForward(v: Int) {
            seen[v] = true
            for (w in adj[v]) if (!seen[w]) dfsForward(w)
            order.add(v)
        }
        for (v in 0 until n) if (!seen[v]) dfsForward(v)
        val comp = IntArray(n) { -1 }
        val out = ArrayList<ArrayList<Int>>()
        fun dfsReverse(v: Int, id: Int) {
            comp[v] = id
            out[id].add(v)
            for (w in radj[v]) if (comp[w] == -1) dfsReverse(w, id)
        }
        for (v in order.asReversed()) {
            if (comp[v] == -1) {
                out.add(ArrayList())
                dfsReverse(v, out.size - 1)
            }
        }
        return out
    }
}
