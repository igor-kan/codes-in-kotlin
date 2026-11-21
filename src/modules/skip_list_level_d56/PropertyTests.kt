package com.igorkan.modules.skip_list_level_d56

object PropertyTests {
    @JvmStatic
    fun main(args: Array<String>) {
        require(Concurrent.batchFold(4) != 0L)
        val raw = intArrayOf(10, 2, 8, 4, 6)
        val el = ExpressList(raw, 2)
        for (v in raw) require(el.contains(v))
    }
}
