package com.igorkan.modules.reservoir_sampling_kt_d61

class ReservoirSampler(private val capacity: Int) : AlgorithmContract {
    private val reservoir = ArrayList<Long>(capacity)
    private var seen = 0L
    init {
        require(capacity > 0) { "capacity must be positive" }
    }
    fun offer(value: Long, rnd: kotlin.random.Random) {
        seen += 1L
        if (reservoir.size < capacity) {
            reservoir.add(value)
            return
        }
        val slot = (rnd.nextDouble() * seen.toDouble()).toLong()
        if (slot < capacity) {
            reservoir[slot.toInt()] = value
        }
    }
    fun sample(): List<Long> = reservoir.toList()
    fun seenCount(): Long = seen
}
