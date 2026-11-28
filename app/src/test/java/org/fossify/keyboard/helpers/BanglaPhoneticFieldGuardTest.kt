package org.fossify.keyboard.helpers

import android.text.InputType
import org.junit.Assert.assertFalse
import org.junit.Assert.assertTrue
import org.junit.Test

class BanglaPhoneticFieldGuardTest {

    @Test
    fun normalTextFieldAllowed() {
        assertTrue(
            banglaPhoneticFieldAllowed(
                inputClass = InputType.TYPE_CLASS_TEXT,
                variation = 0,
                hint = "Name",
                fieldName = "name",
                packageName = "org.example.app"
            )
        )
    }

    @Test
    fun braveAddressBarUriDenied() {
        assertFalse(
            banglaPhoneticFieldAllowed(
                inputClass = InputType.TYPE_CLASS_TEXT,
                variation = InputType.TYPE_TEXT_VARIATION_URI,
                hint = "Search or enter address",
                fieldName = "url_bar",
                packageName = "com.brave.browser"
            )
        )
    }

    @Test
    fun braveAddressBarWebEditTextDenied() {
        assertFalse(
            banglaPhoneticFieldAllowed(
                inputClass = InputType.TYPE_CLASS_TEXT,
                variation = InputType.TYPE_TEXT_VARIATION_WEB_EDIT_TEXT,
                hint = "Search or enter address",
                fieldName = "url_bar",
                packageName = "com.brave.browser"
            )
        )
    }

    @Test
    fun emailVariationDenied() {
        assertFalse(
            banglaPhoneticFieldAllowed(
                inputClass = InputType.TYPE_CLASS_TEXT,
                variation = InputType.TYPE_TEXT_VARIATION_EMAIL_ADDRESS,
                hint = "Email",
                fieldName = "email",
                packageName = "org.example.app"
            )
        )
    }

    @Test
    fun uriVariationDenied() {
        assertFalse(
            banglaPhoneticFieldAllowed(
                inputClass = InputType.TYPE_CLASS_TEXT,
                variation = InputType.TYPE_TEXT_VARIATION_URI,
                hint = "Website",
                fieldName = "url",
                packageName = "org.example.app"
            )
        )
    }

    @Test
    fun passwordVariationsDenied() {
        val passwordVariations = listOf(
            InputType.TYPE_TEXT_VARIATION_PASSWORD,
            InputType.TYPE_TEXT_VARIATION_VISIBLE_PASSWORD,
            InputType.TYPE_TEXT_VARIATION_WEB_PASSWORD,
            InputType.TYPE_NUMBER_VARIATION_PASSWORD
        )
        passwordVariations.forEach { variation ->
            assertFalse(
                "variation=$variation should be denied",
                banglaPhoneticFieldAllowed(
                    inputClass = InputType.TYPE_CLASS_TEXT,
                    variation = variation,
                    hint = "Password",
                    fieldName = "password",
                    packageName = "org.example.app"
                )
            )
        }
    }

    @Test
    fun numberClassDenied() {
        assertFalse(
            banglaPhoneticFieldAllowed(
                inputClass = InputType.TYPE_CLASS_NUMBER,
                variation = 0,
                hint = "Amount",
                fieldName = "amount",
                packageName = "org.example.app"
            )
        )
    }

    @Test
    fun phoneClassDenied() {
        assertFalse(
            banglaPhoneticFieldAllowed(
                inputClass = InputType.TYPE_CLASS_PHONE,
                variation = 0,
                hint = "Phone",
                fieldName = "phone",
                packageName = "org.example.app"
            )
        )
    }

    @Test
    fun datetimeClassDenied() {
        assertFalse(
            banglaPhoneticFieldAllowed(
                inputClass = InputType.TYPE_CLASS_DATETIME,
                variation = 0,
                hint = "Date",
                fieldName = "date",
                packageName = "org.example.app"
            )
        )
    }

    @Test
    fun otpHintDenied() {
        assertFalse(
            banglaPhoneticFieldAllowed(
                inputClass = InputType.TYPE_CLASS_TEXT,
                variation = 0,
                hint = "Enter verification code",
                fieldName = "otp",
                packageName = "org.example.app"
            )
        )
    }

    @Test
    fun banglaOtpHintDenied() {
        assertFalse(
            banglaPhoneticFieldAllowed(
                inputClass = InputType.TYPE_CLASS_TEXT,
                variation = 0,
                hint = "ওটিপি কোড দিন",
                fieldName = null,
                packageName = "org.example.app"
            )
        )
    }

    @Test
    fun bengaliNormalTextFieldNoHintAllowed() {
        assertTrue(
            banglaPhoneticFieldAllowed(
                inputClass = InputType.TYPE_CLASS_TEXT,
                variation = 0,
                hint = null,
                fieldName = null,
                packageName = "org.example.app"
            )
        )
    }

    @Test
    fun postalCodeAllowed() {
        assertTrue(
            banglaPhoneticFieldAllowed(
                inputClass = InputType.TYPE_CLASS_TEXT,
                variation = 0,
                hint = "Postal code",
                fieldName = "postal_code",
                packageName = "org.example.app"
            )
        )
    }

    @Test
    fun promoCodeAllowed() {
        assertTrue(
            banglaPhoneticFieldAllowed(
                inputClass = InputType.TYPE_CLASS_TEXT,
                variation = 0,
                hint = "Promo code",
                fieldName = "promo_code",
                packageName = "org.example.app"
            )
        )
    }

    @Test
    fun pinAllowed() {
        assertTrue(
            banglaPhoneticFieldAllowed(
                inputClass = InputType.TYPE_CLASS_TEXT,
                variation = 0,
                hint = "PIN",
                fieldName = "pin",
                packageName = "org.example.app"
            )
        )
    }

    @Test
    fun otpCodeFieldNameDenied() {
        assertFalse(
            banglaPhoneticFieldAllowed(
                inputClass = InputType.TYPE_CLASS_TEXT,
                variation = 0,
                hint = "Code",
                fieldName = "otpCode",
                packageName = "org.example.app"
            )
        )
    }

    @Test
    fun enterOtpDenied() {
        assertFalse(
            banglaPhoneticFieldAllowed(
                inputClass = InputType.TYPE_CLASS_TEXT,
                variation = 0,
                hint = "Enter OTP",
                fieldName = "otp_input",
                packageName = "org.example.app"
            )
        )
    }
}
