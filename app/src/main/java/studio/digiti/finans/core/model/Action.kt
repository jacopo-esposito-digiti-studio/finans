package studio.digiti.finans.core.model

/**
 * ### Action
 *
 * Enum representing the type of financial action a user can perform.
 * Used to distinguish between sending money to others or requesting money
 * from them, typically within transaction or payment-related features.
 *
 * #### Main cases:
 * - **Transfer** → represents an outgoing operation where the user sends money.
 * - **Request** → represents an incoming operation where the user asks for money.
 */

enum class Action {
    /* ── Outgoing operation: send money ────────────────────────────── */
    Transfer,

    /* ── Incoming operation: request money ─────────────────────────── */
    Request
}
