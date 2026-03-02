package studio.digiti.finans.shared.ui.display

import androidx.compose.foundation.layout.*
import androidx.compose.foundation.shape.RoundedCornerShape
import androidx.compose.material3.Icon
import androidx.compose.material3.Surface
import androidx.compose.material3.Text
import androidx.compose.runtime.Composable
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.graphics.Color
import androidx.compose.ui.res.painterResource
import androidx.compose.ui.text.style.TextAlign
import androidx.compose.ui.tooling.preview.Preview
import androidx.compose.ui.unit.dp
import studio.digiti.finans.core.model.Card
import studio.digiti.finans.core.model.sample.Account
import studio.digiti.finans.core.theme.FinansTheme
import studio.digiti.finans.core.theme.LocalFinansColor
import studio.digiti.finans.core.theme.LocalFinansTypography
import studio.digiti.finans.shared.ui.base.CurrencyChip
import studio.digiti.finans.shared.util.Format

/**
 * ### Card
 *
 * Renders a styled credit/debit card component displaying balance, masked card number,
 * expiration date, currency, and brand logo.
 *
 * @param data CardData → model containing card information (number, expiry date, balance, currency).
 * @param modifier Modifier → optional modifier for styling, sizing, and positioning of the card.
 */

@Composable
fun Card(
    data: Card,
    modifier: Modifier = Modifier
) {
    val color = LocalFinansColor.current
    val font = LocalFinansTypography.current

    /* ── Formatting card number & expiry date ─────────────────────── */
    val maskedNumber = Format.maskCardNumber(data.number)
    val expiry = Format.formatExpiryUtc(data.expiry)

    /* ── Card container surface ───────────────────────────────────── */
    Surface(
        modifier = modifier.width(260.dp),
        shape = RoundedCornerShape(24.dp),
        color = Color.White
    ) {
        Column(
            Modifier
                .fillMaxWidth()
                .padding(24.dp)
        ) {
            /* ── Header row: currency chip & card brand logo ────────── */
            Row(
                Modifier.fillMaxWidth(),
                horizontalArrangement = Arrangement.SpaceBetween,
                verticalAlignment = Alignment.CenterVertically
            ) {
                CurrencyChip(data.currency, painterResource(data.flag))

                Icon(
                    painter = painterResource(data.brand),
                    contentDescription = "Card brand",
                    tint = Color.Unspecified,
                    modifier = Modifier.size(32.dp)
                )
            }

            Spacer(Modifier.height(24.dp))

            /* ── Balance section ────────────────────────────────────── */
            Row(
                Modifier.fillMaxWidth(),
                horizontalArrangement = Arrangement.SpaceBetween,
                verticalAlignment = Alignment.CenterVertically
            ) {
                Column {
                    Text(
                        text = "Your balance",
                        style = font.regular.getValue(14),
                        color = color.greyScale.surface.bar
                    )

                    Spacer(Modifier.height(8.dp))

                    Text(
                        text = data.balance,
                        style = font.medium.getValue(32),
                        color = color.greyScale.greys.grey100
                    )
                }
            }

            Spacer(Modifier.height(28.dp))

            /* ── Footer row: masked account number & expiry date ────── */
            Row(
                Modifier.fillMaxWidth(),
                horizontalArrangement = Arrangement.SpaceBetween
            ) {
                Column(verticalArrangement = Arrangement.spacedBy(4.dp)) {
                    Text(
                        text = "Account number",
                        style = font.medium.getValue(10),
                        color = color.greyScale.surface.bar
                    )

                    Text(
                        text = maskedNumber,
                        style = font.medium.getValue(12),
                        color = color.greyScale.greys.grey100
                    )
                }
                Column(
                    horizontalAlignment = Alignment.End,
                    verticalArrangement = Arrangement.spacedBy(4.dp)
                ) {
                    Text(
                        text = "Valid Thru",
                        style = font.medium.getValue(10),
                        color = color.greyScale.surface.bar,
                        textAlign = TextAlign.End
                    )

                    Text(
                        text = expiry,
                        style = font.medium.getValue(12),
                        color = color.greyScale.greys.grey100
                    )
                }
            }
        }
    }
}

@Preview(name = "Card – Default", showBackground = false, backgroundColor = 0xFFEFEFEF)
@Composable
private fun Card_Preview() {
    /* ── Apply FinansTheme to preview content ─────────────────────── */
    FinansTheme {
        /* ── Vertical column with spacing and centered alignment ──── */
        Column(
            verticalArrangement = Arrangement.spacedBy(24.dp),
            horizontalAlignment = Alignment.CenterHorizontally
        ) {
            /* ── Render first sample card from Account data ───────── */
            Card(data = Account.cards.first())
        }
    }
}