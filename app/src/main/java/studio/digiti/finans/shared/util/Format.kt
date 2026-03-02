package studio.digiti.finans.shared.util

import java.text.ParseException
import java.text.SimpleDateFormat
import java.util.Locale
import java.util.TimeZone


/**
 * ### Format
 *
 * Utility object providing helper methods for formatting and validating account-related data,
 * such as credit card numbers and expiry dates.
 * Includes masking for sensitive information and parsing of UTC ISO date strings.
 */

object Format {

    /* ── Formatter for month/year expiration date ─────────────────── */
    private val monthYearFmt = SimpleDateFormat("MM/yy", Locale.US)

    /* ── ISO 8601 parser configured for UTC timezone ───────────────── */
    private val isoParser = SimpleDateFormat("yyyy-MM-dd'T'HH:mm:ss'Z'", Locale.US).apply {
        timeZone = TimeZone.getTimeZone("UTC")
    }


    /**
     * ### maskCardNumber
     *
     * Masks a raw credit card number by replacing the first digits with a mask character
     * and exposing only the last 4 digits. Performs validation with the Luhn algorithm.
     *
     * @param raw String → raw card number input (may contain non-digit characters, which will be ignored).
     * @param maskChar Char → character used to mask the first digits (default: '*').
     * @return String → masked card number in the format `"**** 1234"`.
     *
     * @throws IllegalArgumentException if the card number contains fewer than 13 digits
     * or does not pass the Luhn check.
     */

    fun maskCardNumber(raw: String, maskChar: Char = '*'): String {
        /* ── Keep only numeric digits ──────────────────────────────── */
        val digits = raw.filter { it.isDigit() }

        /* ── Validate minimum length ───────────────────────────────── */
        require(digits.length >= 13) { "Card number must have at least 13 digits" }

        /* ── Validate with Luhn algorithm ──────────────────────────── */
        require(luhnCheck(digits)) { "Invalid credit-card number" }

        /* ── Extract last 4 digits and mask the rest ───────────────── */
        val last4 = digits.takeLast(4)
        return "${maskChar.toString().repeat(4)} $last4"
    }


    /**
     * ### formatExpiryUtc
     *
     * Converts a UTC ISO 8601 date string into a human-readable month/year format (`MM/yy`).
     * If parsing fails, returns `"??/??"`.
     *
     * @param utcIso String → date string in ISO 8601 format (e.g., `"2025-09-25T12:00:00Z"`).
     * @return String → formatted expiry date as `"MM/yy"`, or `"??/??"` if parsing fails.
     */

    fun formatExpiryUtc(utcIso: String): String = try {
        /* ── Parse ISO date in UTC ─────────────────────────────────── */
        val date = isoParser.parse(utcIso)!!

        /* ── Format into month/year ────────────────────────────────── */
        monthYearFmt.format(date)
    } catch (_: ParseException) {
        /* ── Fallback on invalid input ─────────────────────────────── */
        "??/??"
    }


    /**
     * ### luhnCheck
     *
     * Validates a credit card number using the [Luhn algorithm](https://en.wikipedia.org/wiki/Luhn_algorithm).
     * This algorithm detects common input errors such as mistyped or transposed digits.
     *
     * @param number String → numeric card number to validate (digits only).
     * @return Boolean → `true` if the number is valid according to the Luhn check, `false` otherwise.
     */

    private fun luhnCheck(number: String): Boolean {
        var sum = 0
        var alt = false

        /* ── Process digits right-to-left ──────────────────────────── */
        for (i in number.length - 1 downTo 0) {
            var n = number[i] - '0'

            /* ── Double every second digit ─────────────────────────── */
            if (alt) {
                n *= 2
                if (n > 9) n -= 9
            }

            sum += n
            alt = !alt
        }

        /* ── Valid if sum is multiple of 10 ────────────────────────── */
        return sum % 10 == 0
    }
}
