package com.igorkan.modules.sliding_log_rate_kt_d60

class SlidingWindowLimiter(
    private val maxReqs: Int,
    private val windowMs: Long
) : AlgorithmContract {
    private val q = ArrayDeque<Long>()
    fun allow(nowMs: Long): Boolean {
        val cutoff = nowMs - windowMs
        while (q.isNotEmpty() && q.first() <= cutoff) {
            q.removeFirst()
        }
        if (q.size >= maxReqs) return false
        q.addLast(nowMs)
        return true
    }
    fun activeCount(): Int = q.size
}
