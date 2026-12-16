package com.example.util

data class RubyToken(
    val base: String,
    val furigana: String? = null
)

object FuriganaParser {
    private val rubyRegex = Regex("""([^\s\[\]]+)\[([^\[\]]+)]""")

    /**
     * Parses Japanese text with inline [furigana] annotations, e.g.:
     * "私[わたし]は マイク・ミラーです。" -> [RubyToken("私", "わたし"), RubyToken("は "), ...]
     * Also splits multi-token chunks cleanly for line wrapping in FlowRow.
     */
    fun parse(input: String): List<RubyToken> {
        if (input.isEmpty()) return emptyList()
        val result = mutableListOf<RubyToken>()
        var lastIndex = 0

        for (match in rubyRegex.findAll(input)) {
            if (match.range.first > lastIndex) {
                val plain = input.substring(lastIndex, match.range.first)
                addPlainSegments(plain, result)
            }
            val rawBase = match.groupValues[1]
            val reading = match.groupValues[2]
            // Separate leading punctuation/kana if attached before kanji in a single non-space run
            val splitIndex = rawBase.indexOfFirst { isKanji(it) || it == '々' }
            if (splitIndex > 0) {
                addPlainSegments(rawBase.substring(0, splitIndex), result)
                result.add(RubyToken(base = rawBase.substring(splitIndex), furigana = reading))
            } else {
                result.add(RubyToken(base = rawBase, furigana = reading))
            }
            lastIndex = match.range.last + 1
        }

        if (lastIndex < input.length) {
            addPlainSegments(input.substring(lastIndex), result)
        }
        return result
    }

    fun stripFurigana(input: String): String {
        return input.replace(Regex("""\[[^\[\]]+]"""), "")
    }

    private fun addPlainSegments(text: String, out: MutableList<RubyToken>) {
        // Split into small wrap-friendly pieces so FlowRow wraps naturally at spaces, punctuation, or characters
        var i = 0
        while (i < text.length) {
            val c = text[i]
            if (c == '\n') {
                out.add(RubyToken(base = "\n"))
                i++
            } else if (c.isWhitespace()) {
                out.add(RubyToken(base = c.toString()))
                i++
            } else {
                out.add(RubyToken(base = c.toString()))
                i++
            }
        }
    }

    private fun isKanji(ch: Char): Boolean {
        val block = Character.UnicodeBlock.of(ch)
        return block == Character.UnicodeBlock.CJK_UNIFIED_IDEOGRAPHS ||
            block == Character.UnicodeBlock.CJK_UNIFIED_IDEOGRAPHS_EXTENSION_A ||
            block == Character.UnicodeBlock.CJK_COMPATIBILITY_IDEOGRAPHS
    }
}
