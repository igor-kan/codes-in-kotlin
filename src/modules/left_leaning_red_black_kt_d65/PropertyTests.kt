package com.igorkan.modules.left_leaning_red_black_kt_d65

object PropertyTests {
    @JvmStatic
    fun main(args: Array<String>) {
        require(Concurrent.batchFold(4) != 0L)
        val set = LlrbSet()
        for (v in 1..32) set.add(v)
        require(set.size() == 32)
        require(set.inOrder() == (1..32).toList())
        require(!set.contains(0))
        require(!set.contains(33))
        set.add(32)
        require(set.size() == 32)
    }
}
