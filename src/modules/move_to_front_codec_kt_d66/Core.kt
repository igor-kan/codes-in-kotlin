package com.igorkan.modules.move_to_front_codec_kt_d66

object MoveToFrontCodec {
    private const val ALPHABET_SIZE = 256

    private fun freshAlphabet(): MutableList<Char> = MutableList(ALPHABET_SIZE) { it.toChar() }

    fun encode(text: String): IntArray {
        val alphabet = freshAlphabet()
        val bytes = text.toByteArray(Charsets.UTF_8)
        val out = IntArray(bytes.size)
        for (i in bytes.indices) {
            val symbol = (bytes[i].toInt() and 0xff).toChar()
            val index = alphabet.indexOf(symbol)
            out[i] = index
            alphabet.removeAt(index)
            alphabet.add(0, symbol)
        }
        return out
    }

    fun decode(indices: IntArray): String {
        val alphabet = freshAlphabet()
        val out = ByteArray(indices.size)
        for (i in indices.indices) {
            val index = indices[i]
            require(index in 0 until ALPHABET_SIZE) { "index outside alphabet" }
            val symbol = alphabet.removeAt(index)
            alphabet.add(0, symbol)
            out[i] = symbol.code.toByte()
        }
        return String(out, Charsets.UTF_8)
    }
}
