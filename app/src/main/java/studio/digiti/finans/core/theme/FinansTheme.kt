package studio.digiti.finans.core.theme

import androidx.compose.runtime.Composable
import androidx.compose.runtime.CompositionLocalProvider
import androidx.compose.runtime.staticCompositionLocalOf
import androidx.compose.ui.graphics.Color
import androidx.compose.ui.text.font.FontWeight
import studio.digiti.finans.R
import studio.digiti.finans.core.theme.color.BackgroundColor
import studio.digiti.finans.core.theme.color.ColorVariant
import studio.digiti.finans.core.theme.color.FinansColor
import studio.digiti.finans.core.theme.color.GreyColor
import studio.digiti.finans.core.theme.color.GreyScaleColor
import studio.digiti.finans.core.theme.color.StateColor
import studio.digiti.finans.core.theme.color.SurfaceColor
import studio.digiti.finans.core.theme.typography.FinansTypography
import studio.digiti.finans.shared.util.Typography.buildTextStyles

/* ── Centralized color palette definition ─────────────────────────── */
val finansColor = FinansColor(
    /* ── Primary color variants (brand yellow) ────────────────────── */
    primary = ColorVariant(
        default = Color(0xFFFEDC33),
        hover   = Color(0xFFFEE877),
        pressed = Color(0xFFFEED99),
        surface = Color(0xFFFFF3BB),
        border  = Color(0xFFFFF8D6),
        focused = Color(0xFFFFFDF5)
    ),

    /* ── Semantic state colors (success, error, etc.) ─────────────── */
    state = StateColor(
        green = ColorVariant(
            default = Color(0xFF64C361),
            hover   = Color(0xFF98D796),
            pressed = Color(0xFFB1E1B0),
            surface = Color(0xFFC8E9CA),
            border  = Color(0xFFE0F3DF),
            focused = Color(0xFFF7FCF7)
        ),
        red = ColorVariant(
            default = Color(0xFFEC1313),
            hover   = Color(0xFFF26262),
            pressed = Color(0xFFF58989),
            surface = Color(0xFFF9B0B0),
            border  = Color(0xFFFBD0D0),
            focused = Color(0xFFFCF3F3)
        ),
        purple = ColorVariant(
            default = Color(0xFF9271D9),
            hover   = Color(0xFFB6A0E6),
            pressed = Color(0xFFC8B8EC),
            surface = Color(0xFFDBD0F2),
            border  = Color(0xFFE9E3F7),
            focused = Color(0xFFFAF8FD)
        ),
        peach = ColorVariant(
            default = Color(0xFFFFCA9A),
            hover   = Color(0xFFFFDCBC),
            pressed = Color(0xFFFFE4CC),
            surface = Color(0xFFFFEDDD),
            border  = Color(0xFFFFF2E6),
            focused = Color(0xFFFFFCFA)
        )
    ),

    /* ── Neutral grey scale and background/surface layers ─────────── */
    greyScale = GreyScaleColor(
        background = BackgroundColor(Color(0xFFFFFFFF)),
        surface    = SurfaceColor(
            semiLight = Color(0xFFEFEFEF),
            bar       = Color(0xFF95A4B7)
        ),
        greys = GreyColor(
            grey100 = Color(0xFF171717),
            grey90  = Color(0xFF3E3E3E),
            grey80  = Color(0xFF646464),
            grey70  = Color(0xFF8B8B8B),
            grey60  = Color(0xFFB2B2B2),
            grey50  = Color(0xFFD1D1D1),
            grey40  = Color(0xFFE4E4E4),
            grey30  = Color(0xFFF7F7F7),
            grey20  = Color(0xFFFAFAFA)
        )
    )
)

/* ── Centralized typography configuration ─────────────────────────── */
val finansTypography = FinansTypography(
    bold     = buildTextStyles(R.font.sf_pro_display_bold,     FontWeight.Bold),
    semibold = buildTextStyles(R.font.sf_pro_display_semibold, FontWeight.SemiBold),
    medium   = buildTextStyles(R.font.sf_pro_display_medium,   FontWeight.Medium),
    regular  = buildTextStyles(R.font.sf_pro_display_regular,  FontWeight.Normal),
    light    = buildTextStyles(R.font.sf_pro_display_light,    FontWeight.Light)
)

/* ── CompositionLocals to access theme throughout the app ─────────── */
val LocalFinansColor      = staticCompositionLocalOf { finansColor }
val LocalFinansTypography = staticCompositionLocalOf { finansTypography }

@Composable
fun FinansTheme(content: @Composable () -> Unit) {
    /* ── Provide Finans theme (colors + typography) to composition ── */
    CompositionLocalProvider(
        LocalFinansColor provides finansColor,
        LocalFinansTypography provides finansTypography
    ) {
        content()
    }
}
