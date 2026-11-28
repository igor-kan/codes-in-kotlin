package com.igorkan.modules.stable_marriage_gale_kt_d61

class StableMarriage(private val n: Int) : AlgorithmContract {
    init {
        require(n >= 0) { "size must be non-negative" }
    }

    fun match(proposers: Array<IntArray>, receivers: Array<IntArray>): IntArray {
        require(proposers.size == n && receivers.size == n) { "preference matrix size mismatch" }
        for (row in proposers) require(row.size == n) { "proposer preferences must be complete" }
        for (row in receivers) require(row.size == n) { "receiver preferences must be complete" }
        val rank = Array(n) { IntArray(n) }
        for (r in 0 until n) {
            for (pos in 0 until n) {
                rank[r][receivers[r][pos]] = pos
            }
        }
        val next = IntArray(n)
        val proposerPartner = IntArray(n) { -1 }
        val receiverPartner = IntArray(n) { -1 }
        val free = ArrayDeque<Int>()
        for (p in 0 until n) free.addLast(p)
        while (free.isNotEmpty()) {
            val p = free.removeFirst()
            if (proposerPartner[p] != -1) continue
            while (next[p] < n) {
                val r = proposers[p][next[p]]
                next[p] += 1
                val holder = receiverPartner[r]
                if (holder == -1) {
                    receiverPartner[r] = p
                    proposerPartner[p] = r
                    break
                }
                if (rank[r][p] < rank[r][holder]) {
                    receiverPartner[r] = p
                    proposerPartner[p] = r
                    proposerPartner[holder] = -1
                    free.addLast(holder)
                    break
                }
            }
        }
        return proposerPartner
    }

    fun isStable(proposers: Array<IntArray>, receivers: Array<IntArray>, matching: IntArray): Boolean {
        require(matching.size == n) { "matching size mismatch" }
        val rank = Array(n) { IntArray(n) }
        for (r in 0 until n) {
            for (pos in 0 until n) {
                rank[r][receivers[r][pos]] = pos
            }
        }
        val receiverPartner = IntArray(n) { -1 }
        for (p in 0 until n) {
            val r = matching[p]
            if (r >= 0) receiverPartner[r] = p
        }
        for (p in 0 until n) {
            val current = matching[p]
            for (r in proposers[p]) {
                if (r == current) break
                val holder = receiverPartner[r]
                if (holder == -1) return false
                if (rank[r][p] < rank[r][holder]) return false
            }
        }
        return true
    }
}
