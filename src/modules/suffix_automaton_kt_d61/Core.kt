package com.igorkan.modules.suffix_automaton_kt_d61

class SuffixAutomaton(text: String) : AlgorithmContract {
    private class State(var len: Int, var link: Int) {
        val next = HashMap<Char, Int>()
    }
    private val states = ArrayList<State>()
    private var last = 0
    init {
        states.add(State(0, -1))
        for (ch in text) extend(ch)
    }
    private fun extend(c: Char) {
        val cur = states.size
        states.add(State(states[last].len + 1, 0))
        var p = last
        while (p != -1 && !states[p].next.containsKey(c)) {
            states[p].next[c] = cur
            p = states[p].link
        }
        if (p == -1) {
            states[cur].link = 0
        } else {
            val q = states[p].next[c]!!
            if (states[p].len + 1 == states[q].len) {
                states[cur].link = q
            } else {
                val clone = states.size
                val old = states[q]
                states.add(State(old.len, old.link))
                states[clone].next.putAll(old.next)
                while (p != -1 && states[p].next[c] == q) {
                    states[p].next[c] = clone
                    p = states[p].link
                }
                old.link = clone
                states[cur].link = clone
            }
        }
        last = cur
    }
    fun stateCount(): Int = states.size
    fun distinctSubstrings(): Long {
        var total = 0L
        for (v in 1 until states.size) {
            total += (states[v].len - states[states[v].link].len).toLong()
        }
        return total
    }
    fun contains(pattern: String): Boolean {
        var cur = 0
        for (ch in pattern) {
            cur = states[cur].next[ch] ?: return false
        }
        return true
    }
}
