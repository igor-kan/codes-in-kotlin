package com.igorkan.modules.activity_selection_kt_d69

data class Activity(val start: Int, val end: Int)

object ActivitySelection {
    fun select(activities: List<Activity>): List<Activity> {
        require(activities.all { it.start <= it.end }) { "activity must not end before it starts" }
        val ordered = activities.sortedWith(compareBy({ it.end }, { it.start }))
        val chosen = ArrayList<Activity>()
        var lastEnd = Int.MIN_VALUE
        for (a in ordered) {
            if (a.start >= lastEnd) {
                chosen.add(a)
                lastEnd = a.end
            }
        }
        return chosen
    }
}
