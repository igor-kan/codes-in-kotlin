package com.igorkan.modules.merge_sort_inversions_kt_d69

object MergeSortInversions {
    fun count(values: IntArray): Long {
        val work = values.copyOf()
        val buffer = IntArray(values.size)
        return sortCount(work, buffer, 0, values.size)
    }

    private fun sortCount(a: IntArray, buf: IntArray, lo: Int, hi: Int): Long {
        if (hi - lo <= 1) return 0L
        val mid = (lo + hi) ushr 1
        var inversions = sortCount(a, buf, lo, mid) + sortCount(a, buf, mid, hi)
        var i = lo
        var j = mid
        var k = lo
        while (i < mid && j < hi) {
            if (a[i] <= a[j]) {
                buf[k++] = a[i++]
            } else {
                buf[k++] = a[j++]
                inversions += (mid - i).toLong()
            }
        }
        while (i < mid) buf[k++] = a[i++]
        while (j < hi) buf[k++] = a[j++]
        for (t in lo until hi) a[t] = buf[t]
        return inversions
    }
}
