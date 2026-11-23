package com.igorkan.modules.sliding_win_dq_d58

fun maxWindowKt(nums: IntArray, k: Int): IntArray {
    if (k <= 0 || k > nums.size) return IntArray(0)
    val dq = ArrayDeque<Int>()
    val out = IntArray(nums.size - k + 1)
    for (i in nums.indices) {
        if (dq.isNotEmpty() && dq.first() <= i - k) dq.removeFirst()
        while (dq.isNotEmpty() && nums[dq.last()] <= nums[i]) dq.removeLast()
        dq.addLast(i)
        if (i >= k - 1) out[i - k + 1] = nums[dq.first()]
    }
    return out
}
