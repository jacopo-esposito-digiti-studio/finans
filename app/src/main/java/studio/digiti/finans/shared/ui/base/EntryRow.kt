package studio.digiti.finans.shared.ui.base

import androidx.compose.foundation.layout.*
import androidx.compose.runtime.Composable
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.text.style.TextAlign
import androidx.compose.ui.unit.dp
import androidx.compose.material3.Text
import androidx.compose.ui.tooling.preview.Preview
import studio.digiti.finans.core.model.Action
import studio.digiti.finans.core.model.Action.Request
import studio.digiti.finans.core.model.Action.Transfer
import studio.digiti.finans.core.theme.FinansTheme
import studio.digiti.finans.core.theme.LocalFinansColor
import studio.digiti.finans.core.theme.LocalFinansTypography
import java.text.NumberFormat
import java.text.SimpleDateFormat
import java.text.ParseException
import java.util.Currency
import java.util.Date
import java.util.Locale
import java.util.TimeZone

/**
 * ### EntryRow
 *
 * Renders a single transaction row summarizing a money transfer or request.
 * Displays an action icon, a compact counterpart name (with last-name initial), a contextual title,
 * the localized time, and a currency-formatted amount whose color reflects income vs. expense.
 * The layout arranges details on the left and aligns the amount on the right within a full-width row.
 *
 * @param action Entry → Transaction type driving the icon and title (e.g., Transfer, Request).
 * @param firstName String → Counterpart’s first name used to build the display name.
 * @param lastName String → Counterpart’s last name; its first initial is appended when available.
 * @param time String → ISO-8601 UTC timestamp (e.g., "2025-09-04T14:30:00Z"); parsed and shown as a short local time (e.g., "2:30 PM").
 * @param amount Double → Monetary value formatted as USD; non-negative amounts render in a success color, negatives in a danger color.
 * @param modifier Modifier → Optional modifier for sizing, spacing, and positioning of the row container.
 */

@Composable
fun EntryRow(
    action: Action,
    firstName: String,
    lastName: String,
    time: String,
    amount: Double,
    modifier: Modifier = Modifier
) {
    val color = LocalFinansColor.current
    val font = LocalFinansTypography.current

    /* ── User full name formatting (with last initial) ────────────────── */
    val lastInitial = lastName.firstOrNull()?.uppercaseChar()
    val fullName = if (lastInitial != null) "$firstName $lastInitial." else firstName

    /* ── Title generation based on Action type ────────────────────────── */
    val title = when (action) {
        Transfer -> "Transfered to $fullName"
        Request -> "Received from $fullName"
    }

    /* ── Parse ISO 8601 UTC timestamp string ──────────────────────────── */
    val parser = SimpleDateFormat("yyyy-MM-dd'T'HH:mm:ss'Z'", Locale.US).apply {
        timeZone = TimeZone.getTimeZone("UTC")
    }
    val date: Date = try {
        parser.parse(time)!!
    } catch (e: ParseException) {
        Date()
    }

    /* ── Amount formatting & color logic ──────────────────────────────── */
    val amountColor = if (amount >= 0) color.state.green.default else color.state.red.default
    val amountStr = NumberFormat.getCurrencyInstance(Locale.US).apply {
        currency = Currency.getInstance("USD")
    }.format(amount)

    /* ── Time formatting (localized) ──────────────────────────────────── */
    val formatter = SimpleDateFormat("h:mm a", Locale.US)
    val timeStr = formatter.format(date)

    /* ── UI Layout: Row container with spaced sections ────────────────── */
    Row(
        modifier = modifier
            .fillMaxWidth(),
        verticalAlignment = Alignment.CenterVertically,
        horizontalArrangement = Arrangement.SpaceBetween
    ) {
        /* ── Left section: Action icon + Name + Time ──────────────────── */
        Row(verticalAlignment = Alignment.CenterVertically) {
            CircularIcon(action = action)
            Spacer(Modifier.width(9.dp))
            Column(verticalArrangement = Arrangement.spacedBy(8.dp)) {
                Text(
                    text = title,
                    style = font.medium.getValue(14),
                    color = color.greyScale.greys.grey100
                )
                Text(
                    text = timeStr,
                    style = font.medium.getValue(12),
                    color = color.greyScale.surface.bar
                )
            }
        }

        /* ── Right section: Amount (formatted) ───────────────────────── */
        Text(
            text = amountStr,
            style = font.medium.getValue(14),
            color = amountColor,
            textAlign = TextAlign.End
        )
    }
}

@Preview(name = "Entry Row – Transfer / Request", showBackground = true, backgroundColor = 0xFFFFFFFF)
@Composable
private fun EntryRowPreview() {
    /* ── Apply FinansTheme to preview content ─────────────────────────── */
    FinansTheme {
        /* ── Vertical column with padding, spacing, and start alignment ─ */
        Column(
            modifier = Modifier
                .padding(horizontal = 24.dp, vertical = 16.dp),
            verticalArrangement = Arrangement.spacedBy(16.dp),
            horizontalAlignment = Alignment.Start
        ) {
            /* ── Render entry row for Transfer action ─────────────────── */
            EntryRow(
                action    = Transfer,
                firstName = "John",
                lastName  = "Smith",
                time      = "2025-08-04T09:15:00Z",
                amount    = -3.50
            )

            /* ── Render entry row for Request action ──────────────────── */
            EntryRow(
                action    = Request,
                firstName = "Emily",
                lastName  = "Johnson",
                time      = "2025-08-04T14:45:00Z",
                amount    = 650.00
            )
        }
    }
}