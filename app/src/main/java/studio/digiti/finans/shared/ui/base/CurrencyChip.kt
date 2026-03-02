package studio.digiti.finans.shared.ui.base

import androidx.compose.foundation.layout.*
import androidx.compose.foundation.shape.CircleShape
import androidx.compose.foundation.shape.RoundedCornerShape
import androidx.compose.material3.Icon
import androidx.compose.material3.Surface
import androidx.compose.material3.Text
import androidx.compose.runtime.Composable
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.draw.clip
import androidx.compose.ui.graphics.Color
import androidx.compose.ui.graphics.painter.Painter
import androidx.compose.ui.res.painterResource
import androidx.compose.ui.semantics.contentDescription
import androidx.compose.ui.semantics.semantics
import androidx.compose.ui.tooling.preview.Preview
import androidx.compose.ui.unit.dp
import studio.digiti.finans.R
import studio.digiti.finans.core.theme.FinansTheme
import studio.digiti.finans.core.theme.LocalFinansColor
import studio.digiti.finans.core.theme.LocalFinansTypography

/**
 * ### CurrencyChip
 *
 * Renders a rounded chip that displays a currency name alongside its flag.
 * The component uses a horizontal layout with a circular clipped flag icon
 * followed by the currency label styled with the app theme.
 *
 * @param currencyName String → the label of the currency to display inside the chip.
 * @param flag Painter → the painter resource used to render the currency flag icon.
 * @param modifier Modifier → optional modifier for sizing, styling, or positioning of the chip.
 */

@Composable
fun CurrencyChip(
    currencyName: String,
    flag: Painter,
    modifier: Modifier = Modifier
) {
    /* ── Theme palette & typography access ────────────────────────────── */
    val color = LocalFinansColor.current
    val font  = LocalFinansTypography.current

    /* ── Rounded container with semantics (currency label) ────────────── */
    Surface(
        modifier = modifier
            .semantics { contentDescription = "Currency: $currencyName" },
        color  = color.greyScale.greys.grey30,
        shape  = RoundedCornerShape(percent = 50)
    ) {
        /* ── Horizontal row layout with padding ───────────────────────── */
        Row(
            modifier = Modifier
                .padding(start = 8.dp, top = 8.dp, end = 12.dp, bottom = 8.dp),
            verticalAlignment = Alignment.CenterVertically
        ) {
            /* ── Flag icon (circular clipped, untinted) ───────────────── */
            Icon(
                painter = flag,
                contentDescription = null,
                modifier = Modifier
                    .size(24.dp)
                    .clip(CircleShape),
                tint = Color.Unspecified
            )

            /* ── Spacer between flag and text ─────────────────────────── */
            Spacer(Modifier.width(8.dp))

            /* ── Currency name label (themed color & typography) ──────── */
            Text(
                text  = currencyName,
                color = color.greyScale.greys.grey100,
                style = font.medium.getValue(14)
            )
        }
    }
}

@Preview(name = "Currency Chip – US Dollar / British Pound", showBackground = false,  backgroundColor = 0xFFEFEFEF)
@Composable
private fun CurrencyChipPreview() {
    /* ── Apply FinansTheme to preview content ─────────────────────────── */
    FinansTheme {
        /* ── Vertical column with padding, spacing, and start alignment ─ */
        Column(
            modifier = Modifier.padding(16.dp),
            verticalArrangement = Arrangement.spacedBy(12.dp),
            horizontalAlignment = Alignment.Start
        ) {
            /* ── Load US flag painter resource ────────────────────────── */
            val usdFlag = painterResource(R.drawable.ic_us_flag)

            /* ── Render currency chip for US Dollar ───────────────────── */
            CurrencyChip(
                currencyName = "US Dollar",
                flag = usdFlag
            )

            /* ── Load UK flag painter resource ────────────────────────── */
            val ukFlag = painterResource(R.drawable.ic_uk_flag)

            /* ── Render currency chip for British Pound ───────────────── */
            CurrencyChip(
                currencyName = "British Pound",
                flag = ukFlag
            )
        }
    }
}

