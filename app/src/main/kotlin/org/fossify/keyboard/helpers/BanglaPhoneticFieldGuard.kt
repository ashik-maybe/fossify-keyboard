package org.fossify.keyboard.helpers

import android.text.InputType

private val BROWSER_PACKAGES = setOf(
    "com.brave.browser",
    "com.android.chrome",
    "org.mozilla.firefox",
    "com.google.android.googlequicksearchbox"
)

private val ADDRESS_TOKENS = listOf("address", "url", "search", "ঠিকানা")

private val CAMEL_BOUNDARY = Regex("([a-z])([A-Z])")

private val SENSITIVE_REGEX = Regex(
    """(?<![a-z])(?:otp|one[ -]?time|verification|verify)(?![a-z])|কোড|ওটিপি""",
    RegexOption.IGNORE_CASE
)

fun banglaPhoneticFieldAllowed(
    inputClass: Int,
    variation: Int,
    hint: CharSequence?,
    fieldName: CharSequence?,
    packageName: CharSequence?
): Boolean {
    if (inputClass != InputType.TYPE_CLASS_TEXT) {
        return false
    }

    if (variation in setOf(
            InputType.TYPE_TEXT_VARIATION_URI,
            InputType.TYPE_TEXT_VARIATION_WEB_EDIT_TEXT,
            InputType.TYPE_TEXT_VARIATION_EMAIL_ADDRESS,
            InputType.TYPE_TEXT_VARIATION_WEB_EMAIL_ADDRESS,
            InputType.TYPE_TEXT_VARIATION_PASSWORD,
            InputType.TYPE_TEXT_VARIATION_VISIBLE_PASSWORD,
            InputType.TYPE_TEXT_VARIATION_WEB_PASSWORD,
            InputType.TYPE_NUMBER_VARIATION_PASSWORD
        )
    ) {
        return false
    }

    val combined = buildString {
        if (!hint.isNullOrBlank()) {
            append(hint)
        }
        if (!fieldName.isNullOrBlank()) {
            if (isNotEmpty()) append(' ')
            append(fieldName)
        }
    }
    val normalized = CAMEL_BOUNDARY.replace(combined, "$1 $2").lowercase()

    if (normalized.isNotEmpty() && SENSITIVE_REGEX.containsMatchIn(normalized)) {
        return false
    }

    val pkg = packageName?.toString()?.lowercase()
    if (pkg in BROWSER_PACKAGES && ADDRESS_TOKENS.any { it in normalized }) {
        return false
    }

    return true
}
