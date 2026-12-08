package com.igorkan.modules.move_to_front_codec_kt_d66

object PropertyTests {
    @JvmStatic
    fun main(args: Array<String>) {
        require(Concurrent.batchFold(4) != 0L)
        val samples = listOf("", "a", "hello", "mississippi", "aaaaaaaa", "move to front")
        for (sample in samples) {
            val encoded = MoveToFrontCodec.encode(sample)
            require(MoveToFrontCodec.decode(encoded) == sample)
            require(encoded.all { it in 0 until 256 })
        }
        val first = MoveToFrontCodec.encode("abcabc")
        val second = MoveToFrontCodec.encode("abcabc")
        require(first.contentEquals(second))
        require(first.size == 6)
    }
}
