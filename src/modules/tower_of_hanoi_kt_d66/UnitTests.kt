package com.igorkan.modules.tower_of_hanoi_kt_d66

object UnitTests {
    @JvmStatic
    fun main(args: Array<String>) {
        Validation.checkPositive(1)
        val moves = Hanoi.solve(3)
        require(moves.size == 7)
        require(moves.first() == Hanoi.Move(0, 2))
        val pegs = Array(3) { ArrayDeque<Int>() }
        for (d in 3 downTo 1) pegs[0].addLast(d)
        for (m in moves) {
            require(pegs[m.from].isNotEmpty())
            val disk = pegs[m.from].removeLast()
            require(pegs[m.to].isEmpty() || pegs[m.to].last() > disk)
            pegs[m.to].addLast(disk)
        }
        require(pegs[2].size == 3)
        require(pegs[2].last() == 1)
        require(Hanoi.solve(0).isEmpty())
        Invariants.ensureTrue(true)
    }
}
