package com.igorkan.modules.skip_list_level_d56

class ExpressList(sortedItems: IntArray, private val stride: Int = 4) {
    private val items = sortedItems.sortedArray()
    private val laneIdx = IntArray((items.size + stride - 1) / stride) { it * stride }

    fun contains(target: Int): Boolean {
        if (items.isEmpty()) return false
        var pos = 0
        for (i in laneIdx.indices) {
            if (items[laneIdx[i]] <= target) pos = laneIdx[i] else break
        }
        val limit = minOf(items.size, pos + stride)
        for (j in pos until limit) {
            if (items[j] == target) return true
        }
        return false
    }
}
