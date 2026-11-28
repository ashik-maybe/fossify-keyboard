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
        assertEquals("ং|ঙ্ক", BstiLayout.popupsFor("ঙ"))
        assertEquals("ৎ|থ", BstiLayout.popupsFor("ত"))
        assertEquals("ও|ৌ|ঔ", BstiLayout.popupsFor("ো"))
        assertTrue(BstiLayout.popupsFor("্য").isEmpty())

        val ngaSegments = BstiLayout.popupsFor("ঙ").split("|")
        assertEquals(listOf("ং", "ঙ্ক"), ngaSegments)
        assertEquals(2, ngaSegments.size)
        assertEquals("ঙ্ক", ngaSegments[1])
    }
}
