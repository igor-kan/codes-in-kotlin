package com.igorkan.modules.dancing_links_exact_cover_kt_d61

class DancingLinksExactCover(private val columnCount: Int) : AlgorithmContract {
    private val left = ArrayList<Int>()
    private val right = ArrayList<Int>()
    private val up = ArrayList<Int>()
    private val down = ArrayList<Int>()
    private val col = ArrayList<Int>()
    private val rowOf = ArrayList<Int>()
    private val columnSize = IntArray(columnCount)
    private val rowColumns = ArrayList<IntArray>()
    private val header = 0

    init {
        require(columnCount > 0) { "column count must be positive" }
        for (c in 0..columnCount) {
            left.add(c - 1)
            right.add(c + 1)
            up.add(c)
            down.add(c)
            col.add(c)
            rowOf.add(-1)
        }
        left[header] = columnCount
        right[columnCount] = header
    }

    fun addRow(columns: IntArray): Int {
        require(columns.isNotEmpty()) { "row must cover at least one column" }
        for (c in columns) {
            require(c in 0 until columnCount) { "column out of range" }
        }
        val rid = rowColumns.size
        rowColumns.add(columns.copyOf())
        var first = -1
        var prev = -1
        for (c in columns) {
            val id = left.size
            left.add(id)
            right.add(id)
            up.add(id)
            down.add(id)
            col.add(c)
            rowOf.add(rid)
            if (prev == -1) {
                first = id
            } else {
                right[prev] = id
                left[id] = prev
                right[id] = first
                left[first] = id
            }
            prev = id
            val last = up[c]
            up[id] = last
            down[id] = c
            down[last] = id
            up[c] = id
            columnSize[c] += 1
        }
        return rid
    }

    private fun cover(c: Int) {
        right[left[c]] = right[c]
        left[right[c]] = left[c]
        var i = down[c]
        while (i != c) {
            var j = right[i]
            while (j != i) {
                down[up[j]] = down[j]
                up[down[j]] = up[j]
                columnSize[col[j]] -= 1
                j = right[j]
            }
            i = down[i]
        }
    }

    private fun uncover(c: Int) {
        var i = up[c]
        while (i != c) {
            var j = left[i]
            while (j != i) {
                columnSize[col[j]] += 1
                down[up[j]] = j
                up[down[j]] = j
                j = left[j]
            }
            i = up[i]
        }
        right[left[c]] = c
        left[right[c]] = c
    }

    fun solve(limit: Int = 1): List<List<Int>> {
        require(limit > 0) { "limit must be positive" }
        val solutions = ArrayList<List<Int>>()
        val chosen = ArrayList<Int>()
        fun search() {
            if (solutions.size >= limit) return
            if (right[header] == header) {
                solutions.add(chosen.toList())
                return
            }
            var c = right[header]
            var probe = right[header]
            while (probe != header) {
                if (columnSize[col[probe]] < columnSize[col[c]]) c = probe
                probe = right[probe]
            }
            cover(c)
            var r = down[c]
            while (r != c) {
                chosen.add(rowOf[r])
                var j = right[r]
                while (j != r) {
                    cover(col[j])
                    j = right[j]
                }
                search()
                var back = left[r]
                while (back != r) {
                    uncover(col[back])
                    back = left[back]
                }
                chosen.removeAt(chosen.size - 1)
                r = down[r]
            }
            uncover(c)
        }
        search()
        return solutions
    }

    fun coverageOf(row: Int): List<Int> = rowColumns[row].toList()
}
