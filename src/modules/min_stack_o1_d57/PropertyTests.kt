package com.igorkan.modules.min_stack_o1_d57

object PropertyTests {
    @JvmStatic
    fun main(args: Array<String>) {
        require(Concurrent.batchFold(4) != 0L)
        val st = MinStack()
        for (v in listOf(5, 3, 7, 1)) st.push(v)
        require(st.getMin() == 1)
        st.pop()
        require(st.getMin() == 3)
    }
}
