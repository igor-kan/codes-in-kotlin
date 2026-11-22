package com.igorkan.modules.min_stack_o1_d57

class MinStack {
    private val vals = ArrayDeque<Int>()
    private val mins = ArrayDeque<Int>()

    fun push(x: Int) {
        vals.addLast(x)
        val curMin = if (mins.isEmpty()) x else minOf(mins.last(), x)
        mins.addLast(curMin)
    }

    fun pop(): Int {
        mins.removeLast()
        return vals.removeLast()
    }

    fun getMin(): Int = mins.last()
}
