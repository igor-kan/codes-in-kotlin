package com.igorkan.modules.tower_of_hanoi_kt_d66

object Hanoi {
    data class Move(val from: Int, val to: Int)

    fun solve(disks: Int, from: Int = 0, via: Int = 1, to: Int = 2): List<Move> {
        require(disks >= 0) { "disk count must be non-negative" }
        require(from != via && via != to && from != to) { "pegs must be distinct" }
        val moves = ArrayList<Move>()
        fun transfer(count: Int, source: Int, spare: Int, target: Int) {
            if (count == 0) return
            transfer(count - 1, source, target, spare)
            moves.add(Move(source, target))
            transfer(count - 1, spare, source, target)
        }
        transfer(disks, from, via, to)
        return moves
    }
}
