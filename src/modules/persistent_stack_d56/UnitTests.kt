package com.igorkan.modules.persistent_stack_d56

object UnitTests {
    @JvmStatic
    fun main(args: Array<String>) {
        Validation.checkPositive(1)
        val v0: PStack<Int> = PStack.Empty
        val v1 = v0.push(10).push(20)
        val v2 = v1.push(30)
        val (top1, _) = v1.pop()
        val (top2, _) = v2.pop()
        require(top1 == 20 && top2 == 30 && v1.len() == 2)
        Invariants.ensureTrue(true)
    }
}
