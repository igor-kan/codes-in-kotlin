package com.igorkan.modules.rope_string_split_d56

sealed class RopeNode {
    abstract val weight: Int
    abstract val totalLen: Int
    data class Leaf(val text: String) : RopeNode() {
        override val weight: Int get() = text.length
        override val totalLen: Int get() = text.length
    }
    data class Branch(val left: RopeNode, val right: RopeNode) : RopeNode() {
        override val weight: Int = left.totalLen
        override val totalLen: Int = left.totalLen + right.totalLen
    }
}

fun ropeCharAt(node: RopeNode, idx: Int): Char = when (node) {
    is RopeNode.Leaf -> node.text[idx]
    is RopeNode.Branch -> if (idx < node.weight) ropeCharAt(node.left, idx) else ropeCharAt(node.right, idx - node.weight)
}

fun ropeFlatten(node: RopeNode, sb: StringBuilder = StringBuilder()): String {
    when (node) {
        is RopeNode.Leaf -> sb.append(node.text)
        is RopeNode.Branch -> {
            ropeFlatten(node.left, sb)
            ropeFlatten(node.right, sb)
        }
    }
    return sb.toString()
}
