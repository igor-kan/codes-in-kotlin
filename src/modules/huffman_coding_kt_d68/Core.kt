package com.igorkan.modules.huffman_coding_kt_d68

import java.util.PriorityQueue

object Huffman {
    data class Node(val weight: Int, val symbol: Char?, val left: Node?, val right: Node?)

    fun build(freqs: Map<Char, Int>): Node? {
        require(freqs.isNotEmpty()) { "frequency map must be non-empty" }
        require(freqs.values.all { it > 0 }) { "frequencies must be positive" }
        val pq = PriorityQueue<Node>(compareBy({ it.weight }, { it.symbol ?: '\u0000' }))
        for ((symbol, weight) in freqs) pq.add(Node(weight, symbol, null, null))
        while (pq.size > 1) {
            val a = pq.poll()
            val b = pq.poll()
            pq.add(Node(a.weight + b.weight, null, a, b))
        }
        return pq.poll()
    }

    fun codes(root: Node?): Map<Char, String> {
        val out = HashMap<Char, String>()
        fun walk(node: Node?, prefix: String) {
            if (node == null) return
            val sym = node.symbol
            if (sym != null) {
                out[sym] = if (prefix.isEmpty()) "0" else prefix
                return
            }
            walk(node.left, prefix + "0")
            walk(node.right, prefix + "1")
        }
        walk(root, "")
        return out
    }

    fun encodedLength(freqs: Map<Char, Int>): Int {
        val table = codes(build(freqs))
        return freqs.entries.sumOf { (symbol, weight) -> weight * (table[symbol]?.length ?: 0) }
    }
}
