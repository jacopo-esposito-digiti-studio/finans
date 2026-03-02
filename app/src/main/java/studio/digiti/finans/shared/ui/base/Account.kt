package studio.digiti.finans.shared.ui.base

import androidx.compose.foundation.background
import androidx.compose.foundation.layout.*
import androidx.compose.material3.Text
import androidx.compose.runtime.Composable
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.platform.LocalDensity
import androidx.compose.ui.res.painterResource
import androidx.compose.ui.tooling.preview.Preview
import androidx.compose.ui.unit.dp
import androidx.compose.foundation.layout.WindowInsets
import studio.digiti.finans.R
import studio.digiti.finans.core.model.Action.Request
import studio.digiti.finans.core.model.Action.Transfer
import studio.digiti.finans.core.model.sample.*
import studio.digiti.finans.shared.ui.control.PlusButton
import studio.digiti.finans.shared.ui.control.TransactionButton
import studio.digiti.finans.shared.ui.display.Card
import studio.digiti.finans.shared.ui.layout.HorizontalScrollableList
import studio.digiti.finans.core.theme.FinansTheme
import studio.digiti.finans.core.theme.LocalFinansColor
import studio.digiti.finans.core.theme.LocalFinansTypography

/**
 * ### Account
 *
 * Renders the “Account” section of the Home screen, including a blurred background, a welcome
 * top bar with avatar and notification bell, the section title, a horizontally scrollable list
 * of payment cards, and a row of quick-action buttons (Request, Transfer, Plus). The layout
 * adapts its top padding by subtracting the status bar height from 60.dp to keep visual balance
 * under system insets.
 *
 * @param modifier Modifier → Optional modifier for sizing, padding, or positioning the container.
 */

@Composable
fun Account(
    modifier: Modifier = Modifier
) {
    /* ── Theme & density; status bar height in dp ──────────────────────── */
    val color = LocalFinansColor.current
    val font = LocalFinansTypography.current
    val density = LocalDensity.current
    val statusBarHeightPx = WindowInsets.statusBars.getTop(density)
    val statusBarHeight = with(density) { statusBarHeightPx.toDp() }

    /* ── Top padding: 60.dp minus status bar height ────────────────────── */
    val topPadding = (60.dp - statusBarHeight)

    /* ── Container adapting to content height ──────────────────────────── */
    Box(
        modifier = modifier
            .fillMaxWidth()
            .wrapContentHeight()
    ) {
        /* ── Background sized to content with blur effect ──────────────── */
        Box(
            modifier = Modifier
                .matchParentSize()
                .background(color.greyScale.surface.semiLight)
        ) {
            BackgroundBlur()
        }

        /* ── Main vertical content with top padding ────────────────────── */
        Column(
            modifier = Modifier
                .fillMaxWidth()
                .wrapContentHeight()
                .padding(top = topPadding)
        ) {
            /* ── Header: welcome bar and title ─────────────────────────── */
            Column(
                modifier = Modifier
                    .fillMaxWidth()
                    .wrapContentHeight()
                    .padding(start = 24.dp, end = 24.dp, bottom = 16.dp),
                horizontalAlignment = Alignment.Start
            ) {
                /* ── Welcome top bar with avatar & bell ────────────────── */
                WelcomeTopBar(
                    userName = "Alex Johnson",
                    avatarPainter = painterResource(id = R.drawable.ic_alex_johnson),
                    hasNotification = true,
                    onBellClick = {},
                )

                /* ── Spacing between header and section title ──────────── */
                Spacer(modifier = Modifier.height(24.dp))

                /* ── Section title: Account ────────────────────────────── */
                Text(
                    text = "Account",
                    style = font.medium.getValue(24),
                    color = color.greyScale.greys.grey100,
                )
            }

            /* ── Horizontal list of cards ──────────────────────────────── */
            HorizontalScrollableList(
                items = Account.cards,
                content = { Card(it) }
            )

            /* ── Spacing before actions row ────────────────────────────── */
            Spacer(modifier = Modifier.height(16.dp))

            /* ── Quick actions: Request, Transfer, Plus ────────────────── */
            Row(
                modifier = Modifier
                    .fillMaxWidth()
                    .wrapContentHeight()
                    .padding(horizontal = 24.dp),
                horizontalArrangement = Arrangement.spacedBy(8.dp),
                verticalAlignment = Alignment.CenterVertically
            ) {
                TransactionButton(type = Request, onClick = {})

                TransactionButton(type = Transfer, onClick = {})

                PlusButton(onClick = {})
            }
        }
    }
}

@Preview(name = "Account – Default", showBackground = true, backgroundColor = 0xFFEFEFEF)
@Composable
fun AccountPreview() {
    /* ── Apply FinansTheme to preview content ─────────────────────────── */
    FinansTheme {
        /* ── Render Account composable with layout modifiers ──────────── */
        Account(
            modifier = Modifier
                .fillMaxWidth()
                .wrapContentHeight()
        )
    }
}

