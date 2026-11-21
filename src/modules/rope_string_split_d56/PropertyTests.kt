package com.igorkan.modules.rope_string_split_d56

object PropertyTests {
    @JvmStatic
    fun main(args: Array<String>) {
        require(Concurrent.batchFold(4) != 0L)
        val a = RopeNode.Leaf("alpha")
        val b = RopeNode.Leaf("beta")
        val c = RopeNode.Branch(a, b)
        require(c.totalLen == 9 && ropeCharAt(c, 5) == 'b')
    }
}
