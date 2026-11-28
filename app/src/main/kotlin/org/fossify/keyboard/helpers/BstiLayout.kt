package org.fossify.keyboard.helpers

/**
 * Bangla BSTI (Jatiya) keyboard layout data, derived from Ekushey's
 * Bangla BSTI Mobile layout (CC-BY-4.0, BDS 1738:2018).
 *
 * Pure JVM-testable: no Android imports.
 */
object BstiLayout {

    /** Base label -> shifted label for all 26 letter keys. */
    val SHIFT_OF: Map<String, String> = linkedMapOf(
        // Row 1
        "ঙ" to "ং",
        "য" to "\u09DF",
        "ড" to "ঢ",
        "প" to "ফ",
        "ট" to "ঠ",
        "চ" to "ছ",
        "জ" to "ঝ",
        "হ" to "ঞ",
        "গ" to "ঘ",
        "\u09DC" to "\u09DD",
        // Row 2
        "ৃ" to "র্",
        "ু" to "ূ",
        "ি" to "ী",
        "া" to "অ",
        "্" to "ঁ",
        "ব" to "ভ",
        "ক" to "খ",
        "ত" to "থ",
        "দ" to "ধ",
        // Row 3
        "্য" to "্য",
        "ো" to "ৌ",
        "ে" to "ৈ",
        "র" to "ল",
        "ন" to "ণ",
        "স" to "ষ",
        "ম" to "শ",
    )

    /** Typed label -> long-press overlay string (may be multi-codepoint). */
    val ALT_OF: Map<String, String> = linkedMapOf(
        // Normal layer: independent vowels on their kar, khanda-ta on ta, visarga on ma.
        "ৃ" to "ঋ",
        "ু" to "উ",
        "ি" to "ই",
        "া" to "আ",
        "ত" to "ৎ",
        "ো" to "ও",
        "ে" to "এ",
        "ম" to "ঃ",
        // Shift layer: remaining independent vowels and high-frequency conjuncts.
        "ং" to "ঙ্ক",
        "\u09DF" to "ঞ্ঝ",
        "ছ" to "ঞ্ছ",
        "ঝ" to "জ্ঞ",
        "ঞ" to "ঞ্জ",
        "ঘ" to "ঙ্গ",
        "ূ" to "ঊ",
        "ী" to "ঈ",
        "খ" to "ক্ষ",
        "ৌ" to "ঔ",
        "ৈ" to "ঐ",
        "ল" to "ব়্য",
        "ণ" to "ঞ্চ",
        "ষ" to "ষ্ণ",
        "শ" to "হ্ম",
    )

    fun output(label: String, shifted: Boolean): String {
        return if (shifted) SHIFT_OF[label] ?: label else label
    }

    fun popupsFor(baseLabel: String): String {
        val result = mutableListOf<String>()
        val seen = HashSet<String>()

        fun appendUnique(s: String) {
            if (seen.add(s)) {
                result.add(s)
            }
        }

        ALT_OF[baseLabel]?.let { appendUnique(it) }
        val shifted = SHIFT_OF[baseLabel]
        if (shifted != null && shifted != baseLabel) {
            appendUnique(shifted)
            ALT_OF[shifted]?.let { appendUnique(it) }
        }
        return result.joinToString("\uE000")
    }
}
