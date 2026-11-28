package org.fossify.keyboard.helpers

import org.junit.Assert.assertEquals
import org.junit.Assert.assertNull
import org.junit.Test

class BanglaPhoneticSelectionTest {

    @Test
    fun tapInsideEarlierTextFinishes() {
        assertEquals(
            BanglaPhoneticAction.FINISH,
            banglaPhoneticSelection(
                composing = true,
                candidatesStart = 6,
                candidatesEnd = 9,
                newSelStart = 2,
                newSelEnd = 2,
                renderedLength = 3,
                textBeforeCursor = "ab",
                lastRendered = "কখগ"
            )
        )
    }

    @Test
    fun outsideRegionWithMismatchedTextStillFinishes() {
        assertEquals(
            BanglaPhoneticAction.FINISH,
            banglaPhoneticSelection(
                composing = true,
                candidatesStart = 6,
                candidatesEnd = 9,
                newSelStart = 2,
                newSelEnd = 2,
                renderedLength = 3,
                textBeforeCursor = "different",
                lastRendered = "কখগ"
            )
        )
    }

    @Test
    fun externalClearResets() {
        assertEquals(
            BanglaPhoneticAction.RESET,
            banglaPhoneticSelection(
                composing = true,
                candidatesStart = -1,
                candidatesEnd = -1,
                newSelStart = 0,
                newSelEnd = 0,
                renderedLength = 3,
                textBeforeCursor = "",
                lastRendered = "কখগ"
            )
        )
    }

    @Test
    fun swipeDeleteResets() {
        assertEquals(
            BanglaPhoneticAction.RESET,
            banglaPhoneticSelection(
                composing = true,
                candidatesStart = -1,
                candidatesEnd = -1,
                newSelStart = 5,
                newSelEnd = 5,
                renderedLength = 3,
                textBeforeCursor = "hello",
                lastRendered = "কখগ"
            )
        )
    }

    @Test
    fun staleCallbackWithDifferentRegionLengthIsNone() {
        assertEquals(
            BanglaPhoneticAction.NONE,
            banglaPhoneticSelection(
                composing = true,
                candidatesStart = 0,
                candidatesEnd = 5,
                newSelStart = 2,
                newSelEnd = 2,
                renderedLength = 3,
                textBeforeCursor = "ab",
                lastRendered = "কখগ"
            )
        )
    }

    @Test
    fun normalTypingIsNone() {
        assertEquals(
            BanglaPhoneticAction.NONE,
            banglaPhoneticSelection(
                composing = true,
                candidatesStart = 6,
                candidatesEnd = 9,
                newSelStart = 9,
                newSelEnd = 9,
                renderedLength = 3,
                textBeforeCursor = "কখগ",
                lastRendered = "কখগ"
            )
        )
    }

    @Test
    fun notComposingIsNone() {
        assertEquals(
            BanglaPhoneticAction.NONE,
            banglaPhoneticSelection(
                composing = false,
                candidatesStart = 6,
                candidatesEnd = 9,
                newSelStart = 2,
                newSelEnd = 2,
                renderedLength = 3,
                textBeforeCursor = "ab",
                lastRendered = "কখগ"
            )
        )
    }

    @Test
    fun composingRangeAnchorsToCursorMidField() {
        assertEquals(6..9, banglaPhoneticComposingRange(cursorEnd = 9, renderedLength = 3))
    }

    @Test
    fun composingRangeReturnsNullWhenRenderedExceedsCursor() {
        assertNull(banglaPhoneticComposingRange(cursorEnd = 2, renderedLength = 3))
    }
}
