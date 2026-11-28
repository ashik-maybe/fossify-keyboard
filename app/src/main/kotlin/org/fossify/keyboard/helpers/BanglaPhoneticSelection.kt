package org.fossify.keyboard.helpers

enum class BanglaPhoneticAction {
    NONE,
    FINISH,
    RESET
}

fun banglaPhoneticSelection(
    composing: Boolean,
    candidatesStart: Int,
    candidatesEnd: Int,
    newSelStart: Int,
    newSelEnd: Int,
    renderedLength: Int,
    textBeforeCursor: CharSequence?,
    lastRendered: String
): BanglaPhoneticAction {
    if (!composing) {
        return BanglaPhoneticAction.NONE
    }

    if (candidatesStart >= 0 && candidatesEnd >= 0) {
        val regionLength = candidatesEnd - candidatesStart
        if (regionLength == renderedLength &&
            (newSelStart < candidatesStart || newSelEnd > candidatesEnd)
        ) {
            return BanglaPhoneticAction.FINISH
        }
    }

    if ((candidatesStart < 0 || candidatesEnd < 0) &&
        (textBeforeCursor == null || textBeforeCursor.toString() != lastRendered)
    ) {
        return BanglaPhoneticAction.RESET
    }

    return BanglaPhoneticAction.NONE
}

fun banglaPhoneticComposingRange(cursorEnd: Int, renderedLength: Int): IntRange? {
    return if (renderedLength <= cursorEnd) {
        (cursorEnd - renderedLength)..cursorEnd
    } else {
        null
    }
}
