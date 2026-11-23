package com.igorkan.modules.bin_search_rot_d58

fun searchRotated(nums: IntArray, target: Int): Int {
    var lo = 0; var hi = nums.size - 1
    while (lo <= hi) {
        val mid = (lo + hi) ushr 1
        if (nums[mid] == target) return mid
        if (nums[lo] <= nums[mid]) {
            if (target in nums[lo] until nums[mid]) hi = mid - 1 else lo = mid + 1
        } else {
            if (target > nums[mid] && target <= nums[hi]) lo = mid + 1 else hi = mid - 1
        }
    }
    return -1
}
