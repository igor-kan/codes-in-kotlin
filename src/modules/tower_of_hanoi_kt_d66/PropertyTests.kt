package com.igorkan.modules.tower_of_hanoi_kt_d66

object PropertyTests {
    @JvmStatic
    fun main(args: Array<String>) {
        require(Concurrent.batchFold(4) != 0L)
        for (n in 0..10) {
            require(Hanoi.solve(n).size == (1 shl n) - 1)
        }
        require(Hanoi.solve(1) == listOf(Hanoi.Move(0, 2)))
        val pegs = Array(3) { ArrayDeque<Int>() }
        for (d in 7 downTo 1) pegs[0].addLast(d)
        for (m in Hanoi.solve(7)) {
            require(pegs[m.from].isNotEmpty())
            val disk = pegs[m.from].removeLast()
            require(pegs[m.to].isEmpty() || pegs[m.to].last() > disk)
            pegs[m.to].addLast(disk)
        }
        require(pegs[0].isEmpty() && pegs[1].isEmpty() && pegs[2].size == 7)
    }
}
