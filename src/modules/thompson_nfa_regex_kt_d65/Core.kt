package com.igorkan.modules.thompson_nfa_regex_kt_d65

class ThompsonRegex {
    private data class Fragment(val start: Int, val accept: Int)

    fun matches(postfix: String, text: String): Boolean {
        val eps = ArrayList<MutableList<Int>>()
        val trans = ArrayList<MutableMap<Char, MutableList<Int>>>()
        fun newState(): Int {
            eps.add(ArrayList<Int>())
            trans.add(HashMap<Char, MutableList<Int>>())
            return eps.size - 1
        }
        val stack = ArrayDeque<Fragment>()
        for (token in postfix) {
            when (token) {
                '#' -> {
                    val b = stack.removeLast()
                    val a = stack.removeLast()
                    val s = newState()
                    eps[s].add(a.start)
                    eps[a.accept].add(b.start)
                    stack.addLast(Fragment(s, b.accept))
                }
                '|' -> {
                    val b = stack.removeLast()
                    val a = stack.removeLast()
                    val s = newState()
                    val e = newState()
                    eps[s].add(a.start)
                    eps[s].add(b.start)
                    eps[a.accept].add(e)
                    eps[b.accept].add(e)
                    stack.addLast(Fragment(s, e))
                }
                '*' -> {
                    val a = stack.removeLast()
                    val s = newState()
                    val e = newState()
                    eps[s].add(a.start)
                    eps[s].add(e)
                    eps[a.accept].add(a.start)
                    eps[a.accept].add(e)
                    stack.addLast(Fragment(s, e))
                }
                else -> {
                    val s = newState()
                    val e = newState()
                    trans[s].getOrPut(token) { ArrayList<Int>() }.add(e)
                    stack.addLast(Fragment(s, e))
                }
            }
        }
        if (stack.isEmpty()) return text.isEmpty()
        val frag = stack.removeLast()
        fun closure(seed: Set<Int>): Set<Int> {
            val seen = HashSet<Int>()
            val work = ArrayDeque<Int>()
            for (s in seed) if (seen.add(s)) work.addLast(s)
            while (work.isNotEmpty()) {
                val u = work.removeLast()
                for (v in eps[u]) if (seen.add(v)) work.addLast(v)
            }
            return seen
        }
        var current = closure(setOf(frag.start))
        for (ch in text) {
            val next = HashSet<Int>()
            for (s in current) {
                trans[s][ch]?.let { next.addAll(it) }
                if (ch != '.') trans[s]['.']?.let { next.addAll(it) }
            }
            if (next.isEmpty()) return false
            current = closure(next)
        }
        return frag.accept in current
    }
}
