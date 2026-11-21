package com.igorkan.modules.rope_string_split_d56

object UnitTests {
    @JvmStatic
    fun main(args: Array<String>) {
        Validation.checkPositive(1)
        val r = RopeNode.Branch(RopeNode.Leaf("Hello, "), RopeNode.Leaf("Kotlin!"))
        require(ropeFlatten(r) == "Hello, Kotlin!")
        require(ropeCharAt(r, 7) == 'K')
        Invariants.ensureTrue(true)
    }
}
