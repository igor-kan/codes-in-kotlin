package com.igorkan.modules.move_to_front_codec_kt_d66

object UnitTests {
    @JvmStatic
    fun main(args: Array<String>) {
        Validation.checkPositive(1)
        val encoded = MoveToFrontCodec.encode("banana")
        require(MoveToFrontCodec.decode(encoded) == "banana")
        require(encoded.size == 6)
        require(encoded[0] == 'b'.code)
        require(MoveToFrontCodec.encode("aa").contentEquals(intArrayOf(97, 0)))
        require(MoveToFrontCodec.encode("").isEmpty())
        require(MoveToFrontCodec.decode(intArrayOf()) == "")
        Invariants.ensureTrue(true)
    }
}
