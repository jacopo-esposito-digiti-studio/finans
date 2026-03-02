package studio.digiti.finans.core.model.sample

import studio.digiti.finans.R
import studio.digiti.finans.core.model.Card
import studio.digiti.finans.core.model.Action.Request
import studio.digiti.finans.core.model.Action.Transfer
import studio.digiti.finans.core.model.Entry

/**
 * ### Account
 *
 * Provides a centralized collection of sample account-related data,
 * including a list of mock cards and sample transaction entries.
 * This object is primarily used for UI previews, prototyping, or testing
 * components without requiring real backend or database integration.
 *
 * @property cards List<Card> → predefined set of mock cards, each containing
 * details such as currency, flag icon, brand icon, balance, number, and expiry date.
 * @property entries List<Entry> → sample account transactions, mixing outgoing
 * transfers and incoming requests, useful for simulating recent activity or
 * transaction history in previews.
 */

object Account {

    /* ── Sample list of cards for previewing and prototyping ──────── */
    val cards = listOf(
        /* ── US Dollar Visa card with mock balance and expiry ─────── */
        Card(
            currency = "US Dollar",
            flag = R.drawable.ic_us_flag,
            brand = R.drawable.ic_visa,
            balance = "$ 12,450.00",
            number = "4111111111111111",
            expiry = "2027-09-01T00:00:00Z"
        ),
        /* ── British Pound Visa card with mock balance and expiry ─── */
        Card(
            currency = "British Pound",
            flag = R.drawable.ic_uk_flag,
            brand = R.drawable.ic_visa,
            balance = "£ 5,740.25",
            number = "4012888888881881",
            expiry = "2028-03-01T00:00:00Z"
        )
    )

    /* ── Sample list of account entries (transactions) ────────────── */
    val entries = listOf(
        /* ── Transfer: outgoing payment to Alice Smith ────────────── */
        Entry(Transfer, "Alice", "Smith", "2025-09-05T08:30:00Z", -45.75),
        /* ── Request: incoming payment from Bob Johnson ───────────── */
        Entry(Request, "Bob", "Johnson", "2025-09-05T09:45:00Z", 120.00),
        /* ── Transfer: outgoing payment to Charlie Brown ──────────── */
        Entry(Transfer, "Charlie", "Brown", "2025-09-05T12:00:00Z", -20.5)
    )
}
