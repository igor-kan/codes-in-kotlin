package com.igorkan.modules.huffman_coding_kt_d68

object UnitTests {
    @JvmStatic
    fun main(args: Array<String>) {
        Validation.checkPositive(1)
        val freqs = mapOf('a' to 5, 'b' to 9, 'c' to 12, 'd' to 13, 'e' to 16, 'f' to 45)
        val root = Huffman.build(freqs)
        require(root != null)
        val table = Huffman.codes(root)
        require(table.keys == freqs.keys)
        require(Huffman.encodedLength(freqs) == 224)
        Invariants.ensureTrue(true)
    }
}
