package com.igorkan.modules.persistent_stack_d56

object PropertyTests {
    @JvmStatic
    fun main(args: Array<String>) {
        require(Concurrent.batchFold(4) != 0L)
        val base = PStack.Empty.push(1).push(2)
        val bA = base.push(9)
        val bB = base.push(8)
        require(base.len() == 2 && bA.pop().first == 9 && bB.pop().first == 8)
    }
}
