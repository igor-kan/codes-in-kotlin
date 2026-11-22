package com.igorkan.modules.min_stack_o1_d57

object UnitTests {
    @JvmStatic
    fun main(args: Array<String>) {
        Validation.checkPositive(1)
        val st = MinStack()
        st.push(-2); st.push(0); st.push(-3)
        require(st.getMin() == -3)
        st.pop()
        require(st.getMin() == -2)
        Invariants.ensureTrue(true)
    }
}
