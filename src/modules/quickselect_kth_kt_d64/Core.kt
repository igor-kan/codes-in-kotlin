package com.igorkan.modules.quickselect_kth_kt_d64

class QuickSelector {
    fun kthSmallest(values: IntArray, k: Int): Int {
        require(values.isNotEmpty()) { "values must be non-empty" }
        require(k in 1..values.size) { "k out of range" }
        val work = values.copyOf()
        return select(work, 0, work.size - 1, k - 1)
    }

    private fun select(a: IntArray, lo0: Int, hi0: Int, target: Int): Int {
        var lo = lo0
        var hi = hi0
        while (true) {
            if (lo == hi) return a[lo]
            val pivot = a[(lo + hi) ushr 1]
            var i = lo
            var j = hi
            while (i <= j) {
                while (a[i] < pivot) i++
                while (a[j] > pivot) j--
                if (i <= j) {
                    val tmp = a[i]
                    a[i] = a[j]
                    a[j] = tmp
                    i++
                    j--
                }
            }
            if (target <= j) {
                hi = j
            } else if (target >= i) {
                lo = i
            } else {
                return a[target]
            }
        }
    }
}
