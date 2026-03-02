package studio.digiti.finans.shared.ui.control

import androidx.compose.foundation.clickable
import androidx.compose.foundation.interaction.MutableInteractionSource
import androidx.compose.foundation.layout.*
import androidx.compose.material3.Icon
import androidx.compose.material3.Text
import androidx.compose.runtime.Composable
import androidx.compose.runtime.remember
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.graphics.graphicsLayer
import androidx.compose.ui.platform.LocalDensity
import androidx.compose.ui.res.painterResource
import androidx.compose.ui.semantics.Role
import androidx.compose.ui.semantics.contentDescription
import androidx.compose.ui.semantics.selected
import androidx.compose.ui.semantics.semantics
import androidx.compose.ui.text.style.TextOverflow
import androidx.compose.ui.tooling.preview.Preview
import androidx.compose.ui.unit.Dp
import androidx.compose.ui.unit.dp
import studio.digiti.finans.R
import studio.digiti.finans.core.model.Tab
import studio.digiti.finans.core.theme.FinansTheme
import studio.digiti.finans.core.theme.LocalFinansColor
import studio.digiti.finans.core.theme.LocalFinansTypography

/**
 * ### Tab
 *
 * Renders a single tab element with an icon and an optional label beneath it.
 * Supports animated appearance via alpha and vertical translation, and highlights
 * the selected state with distinct tint colors. Designed to be used inside a TabBar
 * with accessibility semantics, role, and click handling integrated.
 *
 * @param modifier Modifier → Optional modifiers for sizing, styling, or positioning.
 * @param item TabItem → Model describing the tab’s icon, label, and content description.
 * @param selected Boolean → Whether the tab is currently selected, affecting its tint colors.
 * @param onClick () -> Unit → Callback invoked when the tab is tapped.
 * @param iconSize Dp → The size of the icon rendered at the top of the tab.
 * @param animation Float → Progress value (0–1) controlling alpha and vertical translation.
 * @param lift Dp → Vertical offset applied during the entrance animation when animation < 1.
 */

@Composable
internal fun Tab(
    modifier: Modifier = Modifier,
    item: Tab,
    selected: Boolean,
    onClick: () -> Unit,
    iconSize: Dp,
    animation: Float = 1f,
    lift: Dp = 8.dp,
) {
    /* ── Theme tokens & interaction sources ───────────────────────────────────── */
    val color = LocalFinansColor.current
    val font = LocalFinansTypography.current
    val interaction = remember { MutableInteractionSource() }

    /* ── Density conversion for vertical lift ─────────────────────────────────── */
    val density = LocalDensity.current
    val liftPx = with(density) { lift.toPx() }

    /* ── Tab container: semantics, click handling & animation layer ───────────── */
    Column(
        modifier = modifier
            .defaultMinSize(minWidth = 45.dp, minHeight = 42.dp)
            .semantics {
                this.selected = selected
                contentDescription = item.contentDescription
            }
            .clickable(
                role = Role.Tab,
                interactionSource = interaction,
                indication = null,
                onClick = onClick
            )
            .graphicsLayer {
                /* ── Animate alpha & vertical translation based on progress ───── */
                alpha = animation
                translationY = (1f - animation) * liftPx
            },
        horizontalAlignment = Alignment.CenterHorizontally,
        verticalArrangement = Arrangement.Bottom
    ) {
        /* ── Tab icon: tinted differently if selected ─────────────────────────── */
        Icon(
            painter = painterResource(id = item.icon),
            contentDescription = item.contentDescription,
            tint = if (selected) color.greyScale.greys.grey100 else color.greyScale.surface.bar,
            modifier = Modifier.size(iconSize)
        )

        /* ── Label text under the icon ────────────────────────────────────────── */
        Spacer(Modifier.height(4.dp))

        Text(
            text = item.label,
            style = font.medium.getValue(12),
            color = if (selected) color.greyScale.greys.grey100 else color.greyScale.greys.grey60,
            maxLines = 1,
            overflow = TextOverflow.Ellipsis
        )
    }
}

@Preview(name = "Tab – Default", showBackground = true, backgroundColor = 0xFFEFEFEF)
@Composable
fun TabPreview() {
    /* ── Apply FinansTheme to preview content ─────────────────────────────────── */
    FinansTheme {
        /* ── Define base Tab configuration for preview ────────────────────────── */
        val tab = Tab(
            route = "home",
            label = "Home",
            icon = R.drawable.ic_home,
        )

        /* ── Horizontal row with spacing and bottom alignment ─────────────────── */
        Row(
            horizontalArrangement = Arrangement.spacedBy(24.dp),
            verticalAlignment = Alignment.Bottom,
            modifier = Modifier.padding(16.dp)
        ) {
            /* ── Render Tab item in selected state ────────────────────────────── */
            Tab(
                item = tab,
                selected = true,
                onClick = {},
                iconSize = 24.dp,
                animation = 1f,
                lift = 8.dp
            )

            /* ── Render Tab item in unselected state ─────────────────────────── */
            Tab(
                item = tab.copy(
                    route = "stats",
                    label = "Statistics",
                    icon = R.drawable.ic_statistic,
                ),
                selected = false,
                onClick = {},
                iconSize = 24.dp,
                animation = 1f,
                lift = 8.dp
            )
        }
    }
}
