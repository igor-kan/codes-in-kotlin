package com.igorkan.modules.graham_scan_hull_kt_d64

data class HullPoint(val x: Long, val y: Long)

class GrahamHull {
    private fun cross(o: HullPoint, a: HullPoint, b: HullPoint): Long =
        (a.x - o.x) * (b.y - o.y) - (a.y - o.y) * (b.x - o.x)

    fun hull(points: List<HullPoint>): List<HullPoint> {
        if (points.size < 3) {
            return points.sortedWith(compareBy({ it.x }, { it.y }))
        }
        val pivot = points.minWithOrNull(compareBy({ it.y }, { it.x }))!!
        val ordered = points
            .filter { it != pivot }
            .sortedWith(Comparator { a, b ->
                val turn = cross(pivot, a, b)
                when {
                    turn > 0 -> -1
                    turn < 0 -> 1
                    else -> {
                        val da = (a.x - pivot.x) * (a.x - pivot.x) + (a.y - pivot.y) * (a.y - pivot.y)
                        val db = (b.x - pivot.x) * (b.x - pivot.x) + (b.y - pivot.y) * (b.y - pivot.y)
                        da.compareTo(db)
                    }
                }
            })
        val stack = ArrayList<HullPoint>()
        stack.add(pivot)
        for (p in ordered) {
            while (stack.size >= 2 && cross(stack[stack.size - 2], stack[stack.size - 1], p) <= 0) {
                stack.removeAt(stack.size - 1)
            }
            stack.add(p)
        }
        return stack
    }
}
