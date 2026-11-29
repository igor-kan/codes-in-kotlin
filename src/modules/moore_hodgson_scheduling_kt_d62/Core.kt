package com.igorkan.modules.moore_hodgson_scheduling_kt_d62

class MooreHodgson(private val processing: LongArray, private val due: LongArray) : AlgorithmContract {
    init {
        require(processing.size == due.size) { "processing and due arrays must match" }
    }

    fun minimumTardy(): Int {
        val n = processing.size
        val order = (0 until n).sortedBy { due[it] }
        val kept = java.util.PriorityQueue<Long>(compareByDescending { it })
        var elapsed = 0L
        var tardy = 0
        for (i in order) {
            kept.add(processing[i])
            elapsed += processing[i]
            if (elapsed > due[i]) {
                elapsed -= kept.poll()
                tardy += 1
            }
        }
        return tardy
    }
}
