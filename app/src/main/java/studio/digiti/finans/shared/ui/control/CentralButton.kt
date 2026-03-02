package studio.digiti.finans.shared.ui.control

import androidx.compose.foundation.clickable
import androidx.compose.foundation.interaction.MutableInteractionSource
import androidx.compose.foundation.layout.Box
import androidx.compose.foundation.layout.fillMaxSize
import androidx.compose.foundation.layout.padding
import androidx.compose.foundation.layout.size
import androidx.compose.foundation.shape.CircleShape
import androidx.compose.material3.Icon
import androidx.compose.material3.Surface
import androidx.compose.runtime.Composable
import androidx.compose.runtime.remember
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.draw.clip
import androidx.compose.ui.draw.drawBehind
import androidx.compose.ui.graphics.Paint
import androidx.compose.ui.graphics.drawscope.drawIntoCanvas
import androidx.compose.ui.graphics.graphicsLayer
import androidx.compose.ui.graphics.toArgb
import androidx.compose.ui.platform.LocalDensity
import androidx.compose.ui.res.painterResource
import androidx.compose.ui.semantics.Role
import androidx.compose.ui.tooling.preview.Preview
import androidx.compose.ui.unit.Dp
import androidx.compose.ui.unit.dp
import studio.digiti.finans.R
import studio.digiti.finans.core.model.Tab
import studio.digiti.finans.core.theme.FinansTheme
import studio.digiti.finans.core.theme.LocalFinansColor

/**
 * ### CenterTab
 *
 * Renders a circular primary action button placed at the center of a TabBar.
 * The button supports animated entrance (alpha and vertical lift), scaling effects,
 * and a custom shadow. It displays an icon at its center, applies theme colors,
 * and is clipped to a circle shape. Designed to stand out visually as the main
 * interactive action in the navigation bar.
 *
 * @param modifier Modifier → Optional modifiers for size, styling, or positioning.
 * @param tab Tab → Model describing the central tab’s icon and content description.
 * @param iconSize Dp → The size of the icon placed inside the circular button.
 * @param diameter Dp → The diameter of the circular button.
 * @param bottomOffset Dp → Padding offset applied to position the button above the bottom edge.
 * @param onClick () -> Unit → Callback invoked when the center button is tapped.
 * @param progress Float → Progress value (0–1) controlling alpha and vertical translation animation.
 * @param lift Dp → Vertical offset applied during entrance animation when progress < 1.
 * @param scale Float → Scaling factor applied to the button for bounce/scale animations.
 */

@Composable
internal fun CentralButton(
    modifier: Modifier = Modifier,
    tab: Tab,
    iconSize: Dp,
    diameter: Dp,
    bottomOffset: Dp,
    onClick: () -> Unit,
    progress: Float = 1f,
    lift: Dp = 8.dp,
    scale: Float = 1f,
) {
    /* ── Theme tokens, interaction & density conversion ───────────────────────── */
    val color = LocalFinansColor.current
    val interaction = remember { MutableInteractionSource() }
    val liftPx = with(LocalDensity.current) { lift.toPx() }

    /* ── Root box: size, entrance/scale animation, shadow, clipping, click ────── */
    Box(
        modifier = modifier
            .padding(bottom = bottomOffset)
            .size(diameter)
            .graphicsLayer {
                alpha = progress
                translationY = (1f - progress) * liftPx
                scaleX = scale
                scaleY = scale
            }
            .drawBehind {
                /* ── Shadow rendering (blur, offset, color) ───────────────────── */
                val paint = Paint()
                val fp = paint.asFrameworkPaint()
                fp.isAntiAlias = true
                fp.color = android.graphics.Color.TRANSPARENT
                val blur = 24.dp.toPx()
                val offsetY = 16.dp.toPx()
                val shadowColor = color.primary.default.copy(alpha = 0.25f).toArgb()
                fp.setShadowLayer(blur, 0f, offsetY, shadowColor)
                drawIntoCanvas { canvas ->
                    canvas.drawCircle(center, size.minDimension / 2f, paint)
                }
            }
            .clip(CircleShape)
            .clickable(
                role = Role.Button,
                interactionSource = interaction,
                indication = null,
                onClick = onClick
            ),
        contentAlignment = Alignment.Center
    ) {
        /* ── Filled circular surface for the center action ────────────────────── */
        Surface(
            modifier = Modifier
                .fillMaxSize()
                .clip(CircleShape),
            shape = CircleShape,
            color = color.primary.default,
            contentColor = color.greyScale.background.light,
            tonalElevation = 0.dp,
            shadowElevation = 0.dp
        ) {
            /* ── Icon content inside the circular button ──────────────────────── */
            Box(Modifier.fillMaxSize(), contentAlignment = Alignment.Center) {
                Icon(
                    painter = painterResource(id = tab.icon),
                    contentDescription = tab.contentDescription,
                    tint = color.greyScale.greys.grey100,
                    modifier = Modifier.size(iconSize)
                )
            }
        }
    }
}

@Preview(name = "Central Button – Default", showBackground = true, backgroundColor = 0xFFEFEFEF)
@Composable
fun CenterTabPreview() {
    /* ── Apply FinansTheme to preview content ─────────────────────────────────── */
    FinansTheme {
        /* ── Define sample Tab configuration for preview ──────────────────────── */
        val tab = Tab(
            route = "preview",
            label = "Preview",
            icon = R.drawable.ic_scan,
            contentDescription = "Preview"
        )

        /* ── Render central floating action button for TabBar ─────────────────── */
        CentralButton(
            tab = tab,
            iconSize = 24.dp,
            diameter = 64.dp,
            bottomOffset = 12.dp,
            onClick = {},
            progress = 1f,
            lift = 8.dp,
            scale = 1f
        )
    }
}

