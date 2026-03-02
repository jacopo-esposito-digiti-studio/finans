package studio.digiti.finans.core.model

import androidx.annotation.DrawableRes

/**
 * ### Card
 *
 * Represents a payment card and its associated metadata, used for displaying
 * card details in the UI and handling financial operations.
 * Provides information such as currency, balance, card number, and expiration date,
 * along with drawable resources for the card’s visual representation.
 *
 * @property currency String → human-readable name of the currency (e.g., "USD", "EUR").
 * @property flag Int (@DrawableRes) → drawable resource ID for the currency’s flag icon.
 * @property brand Int (@DrawableRes) → drawable resource ID for the card brand (e.g., Visa, MasterCard).
 * @property balance String → formatted string representing the current balance on the card.
 * @property number String → raw card number (usually masked or partially displayed in the UI).
 * @property expiry String → expiration date of the card, expressed in UTC format.
 */

data class Card(
    /* ── Currency name (e.g., USD, EUR) ─────────────────────────────── */
    val currency: String,

    /* ── Drawable resource ID for currency flag ─────────────────────── */
    @DrawableRes val flag: Int,

    /* ── Drawable resource ID for card brand (Visa, MasterCard, etc.) ─ */
    @DrawableRes val brand: Int,

    /* ── Formatted balance displayed on the card ────────────────────── */
    val balance: String,

    /* ── Raw card number (masked or partial in UI) ──────────────────── */
    val number: String,

    /* ── Expiration date of the card in UTC ─────────────────────────── */
    val expiry: String
)
