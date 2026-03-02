package studio.digiti.finans.core.model

/**
 * ### Entry
 *
 * Represents a single transaction or ledger entry in the financial domain.
 * Encapsulates information about the type of action performed, the counterparty
 * involved, the timestamp, and the transaction amount.
 * Typically used to render transaction history tabs or recent activity in the UI.
 *
 * @property action Action → type of financial operation (e.g., [Action.Transfer], [Action.Request]).
 * @property firstName String → first name of the counterparty involved in the transaction.
 * @property lastName String → last name of the counterparty involved in the transaction.
 * @property time String → timestamp of the transaction, represented as a formatted string.
 * @property amount Double → monetary value of the transaction; positive for incoming funds,
 * negative for outgoing.
 */
data class Entry(
    /* ── Type of financial operation (Transfer / Request) ────────────── */
    val action: Action,

    /* ── First name of the counterparty ──────────────────────────────── */
    val firstName: String,

    /* ── Last name of the counterparty ───────────────────────────────── */
    val lastName: String,

    /* ── Timestamp of the transaction (formatted string) ─────────────── */
    val time: String,

    /* ── Transaction amount (positive = incoming, negative = outgoing) ─ */
    val amount: Double
)

