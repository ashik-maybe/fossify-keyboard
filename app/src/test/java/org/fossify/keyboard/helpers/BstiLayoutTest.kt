package org.fossify.keyboard.helpers

import org.junit.Assert.assertEquals
import org.junit.Assert.assertTrue
import org.junit.Test

class BstiLayoutTest {

    @Test
    fun shiftOfHas26EntriesAndIncludesYaPhalaIdentity() {
        assertEquals(26, BstiLayout.SHIFT_OF.size)
        assertEquals("্য", BstiLayout.SHIFT_OF["্য"])
    }

    @Test
    fun altOfHas23EntriesIncludingExpectedConjuncts() {
        assertEquals(23, BstiLayout.ALT_OF.size)
        assertEquals("ঙ্ক", BstiLayout.ALT_OF["ং"])
        assertEquals("ব়্য", BstiLayout.ALT_OF["ল"])
    }

    @Test
    fun outputRespectsShiftStateAndMultiCodepointValues() {
        assertEquals("ং", BstiLayout.output("ঙ", true))
        assertEquals("ঙ", BstiLayout.output("ঙ", false))
        assertEquals("্য", BstiLayout.output("্য", true))

        val raHasanta = BstiLayout.output("ৃ", true)
        assertEquals("র্", raHasanta)
        assertEquals(2, raHasanta.codePointCount(0, raHasanta.length))
    }

    @Test
    fun popupsForIncludesShiftAndShiftLayerOverlays() {
        assertEquals("ং\uE000ঙ্ক", BstiLayout.popupsFor("ঙ"))
        assertEquals("ৎ\uE000থ", BstiLayout.popupsFor("ত"))
        assertEquals("ও\uE000ৌ\uE000ঔ", BstiLayout.popupsFor("ো"))
        assertTrue(BstiLayout.popupsFor("্য").isEmpty())

        val ngaSegments = BstiLayout.popupsFor("ঙ").split("\uE000")
        assertEquals(listOf("ং", "ঙ্ক"), ngaSegments)
        assertEquals(2, ngaSegments.size)
        assertEquals("ঙ্ক", ngaSegments[1])
    }

    @Test
    fun precomposedBengaliCodepointsAreUsed() {
        val topRowKeys = BstiLayout.SHIFT_OF.keys.toList()
        // 10th top-row key base label is U+09DC (ড়)
        val tenthBase = topRowKeys[9]
        assertEquals(1, tenthBase.length)
        assertEquals(0x09DC, tenthBase[0].code)

        // 2nd top-row key SHIFT_OF value is exactly one char U+09DF (য়)
        val secondShift = BstiLayout.SHIFT_OF[topRowKeys[1]]
        assertEquals(1, secondShift!!.length)
        assertEquals(0x09DF, secondShift[0].code)

        // 10th top-row key SHIFT_OF value is exactly one char U+09DD (ঢ়)
        val tenthShift = BstiLayout.SHIFT_OF[topRowKeys[9]]
        assertEquals(1, tenthShift!!.length)
        assertEquals(0x09DD, tenthShift[0].code)

        // ALT_OF has a key whose single char is U+09DF
        assertTrue(BstiLayout.ALT_OF.keys.any { it.length == 1 && it[0].code == 0x09DF })
    }
}
