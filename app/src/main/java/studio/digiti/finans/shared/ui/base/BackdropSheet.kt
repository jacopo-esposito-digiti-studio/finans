package studio.digiti.finans.shared.ui.base

import androidx.compose.animation.core.animateFloatAsState
import androidx.compose.foundation.background
import androidx.compose.foundation.layout.Box
import androidx.compose.foundation.layout.BoxScope
import androidx.compose.foundation.layout.PaddingValues
import androidx.compose.foundation.layout.fillMaxSize
import androidx.compose.foundation.layout.padding
import androidx.compose.material3.ExperimentalMaterial3Api
import androidx.compose.material3.SheetState
import androidx.compose.material3.SheetValue
import androidx.compose.material3.rememberStandardBottomSheetState
import androidx.compose.runtime.Composable
import androidx.compose.runtime.derivedStateOf
import androidx.compose.runtime.getValue
import androidx.compose.runtime.remember
import androidx.compose.runtime.rememberCoroutineScope
import androidx.compose.ui.Modifier
import androidx.compose.ui.draw.blur
import androidx.compose.ui.tooling.preview.Preview
import androidx.compose.ui.unit.dp
import kotlinx.coroutines.launch
import studio.digiti.finans.core.theme.FinansTheme
import studio.digiti.finans.core.theme.LocalFinansColor
import studio.digiti.finans.shared.ui.control.Scrim


/**
 * ### BackdropSheet
 *
 * Renders a backdrop layout with content behind a modal bottom sheet.
 * When the sheet is expanded, the backdrop is blurred and covered by a semi-transparent scrim
 * that dims the background and collapses the sheet when tapped. The scrim opacity animates
 * smoothly based on the sheet’s expansion state.
 *
 * @param innerPadding PaddingValues → padding applied to the backdrop content area.
 * @param sheetState SheetState → state of the bottom sheet used to determine expansion,
 *                   animation, and collapse behavior.
 * @param content @Composable BoxScope.() -> Unit → the composable content displayed behind
 *                the bottom sheet (e.g., account details or other screen elements).
 */

@OptIn(ExperimentalMaterial3Api::class)
@Composable
fun BackdropSheet(
    innerPadding: PaddingValues,
    sheetState: SheetState,
    content: @Composable BoxScope.() -> Unit
) {
    /* ── Remember coroutine scope and theme colors ───────────────── */
    val scope = rememberCoroutineScope()
    val color = LocalFinansColor.current

    /* ── Define constants for scrim opacity and blur ─────────────── */
    val scrimMaxAlpha = 0.5f
    val blurWhenRaised = 8.dp

    /* ── Track whether sheet is expanded or expanding ────────────── */
    val isRaised by remember(sheetState.currentValue, sheetState.targetValue) {
        derivedStateOf {
            sheetState.currentValue == SheetValue.Expanded ||
                    sheetState.targetValue == SheetValue.Expanded
        }
    }

    /* ── Animate scrim alpha based on sheet expansion state ──────── */
    val scrimAlpha by animateFloatAsState(
        targetValue = if (isRaised) scrimMaxAlpha else 0f
    )

    /* ── Root container for backdrop and scrim ───────────────────── */
    Box(Modifier.fillMaxSize()) {
        /* ── Background content with blur when sheet is raised ───── */
        Box(
            modifier = Modifier
                .fillMaxSize()
                .background(color.greyScale.surface.semiLight)
                .padding(innerPadding)
                .blur(if (isRaised) blurWhenRaised else 0.dp)
        ) {
            content()
        }

        /* ── Semi-transparent scrim with tap-to-collapse behavior ── */
        if (scrimAlpha > 0f) {
            Scrim(
                alpha = scrimAlpha,
                onClick = { scope.launch { sheetState.partialExpand() } }
            )
        }
    }
}

@ExperimentalMaterial3Api
@Preview(name = "Backdrop Sheet – Default", showBackground = true, backgroundColor = 0xFFEFEFEF)
@Composable
fun BackdropSheetPreview() {
    /* ── Apply FinansTheme to preview content ─────────────────────── */
    FinansTheme {
        /* ── Initialize bottom sheet state (partially expanded) ───── */
        val sheetState = rememberStandardBottomSheetState(
            initialValue = SheetValue.PartiallyExpanded,
            skipHiddenState = true
        )

        /* ── Render BackdropSheet with padding and sheet state ────── */
        BackdropSheet(
            innerPadding = PaddingValues(16.dp),
            sheetState = sheetState
        ) {
            /* ── Access Finans theme colors from CompositionLocal ─── */
            val color = LocalFinansColor.current

            /* ── Box filling space with themed background color ───── */
            Box(
                modifier = Modifier
                    .fillMaxSize()
                    .background(color.greyScale.surface.semiLight)
            )
        }
    }
}
