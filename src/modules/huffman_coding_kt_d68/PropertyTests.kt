package com.igorkan.modules.huffman_coding_kt_d68

object PropertyTests {
    @JvmStatic
    fun main(args: Array<String>) {
        require(Concurrent.batchFold(4) != 0L)
        val single = Huffman.build(mapOf('x' to 3))
        require(single != null)
        val oneTable = Huffman.codes(single)
        require(oneTable['x'] == "0")
        val two = Huffman.build(mapOf('p' to 1, 'q' to 1))
        require(two != null)
        val twoTable = Huffman.codes(two)
        require(twoTable['p']!!.length == 1 && twoTable['q']!!.length == 1)
        require(twoTable['p'] != twoTable['q'])
        require(Huffman.encodedLength(mapOf('a' to 1)) == 1)
    }
}
