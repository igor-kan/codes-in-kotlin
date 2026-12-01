package com.igorkan.modules.lzw_compress_kt_d64

class LzwCodec {
    fun compress(text: String): IntArray {
        val dictionary = HashMap<String, Int>()
        for (i in 0 until 256) {
            dictionary[i.toChar().toString()] = i
        }
        var nextCode = 256
        var current = ""
        val output = ArrayList<Int>()
        for (ch in text) {
            val candidate = current + ch
            if (dictionary.containsKey(candidate)) {
                current = candidate
            } else {
                output.add(dictionary[current]!!)
                dictionary[candidate] = nextCode++
                current = ch.toString()
            }
        }
        if (current.isNotEmpty()) {
            output.add(dictionary[current]!!)
        }
        return output.toIntArray()
    }

    fun expand(codes: IntArray): String {
        if (codes.isEmpty()) {
            return ""
        }
        val dictionary = HashMap<Int, String>()
        for (i in 0 until 256) {
            dictionary[i] = i.toChar().toString()
        }
        var nextCode = 256
        val first = dictionary[codes[0]] ?: return ""
        val out = StringBuilder(first)
        var previous = first
        for (idx in 1 until codes.size) {
            val code = codes[idx]
            val entry = when {
                dictionary.containsKey(code) -> dictionary[code]!!
                code == nextCode -> previous + previous[0]
                else -> throw IllegalArgumentException("invalid LZW code")
            }
            out.append(entry)
            dictionary[nextCode++] = previous + entry[0]
            previous = entry
        }
        return out.toString()
    }
}
