package com.resonate.player.ui.components

import androidx.compose.foundation.BorderStroke
import androidx.compose.foundation.layout.Box
import androidx.compose.foundation.layout.BoxScope
import androidx.compose.foundation.shape.RoundedCornerShape
import androidx.compose.material3.Surface
import androidx.compose.runtime.Composable
import androidx.compose.ui.Modifier
import androidx.compose.ui.graphics.Brush
import androidx.compose.ui.graphics.Shape
import androidx.compose.ui.unit.Dp
import androidx.compose.ui.unit.dp
import com.resonate.player.ui.theme.ResonateTheme

@Composable
fun GlassSurface(
    modifier: Modifier = Modifier,
    shape: Shape = RoundedCornerShape(20.dp),
    elevation: Dp = 8.dp,
    content: @Composable BoxScope.() -> Unit,
) {
    val colors = ResonateTheme.colors
    val border = Brush.linearGradient(
        listOf(
            colors.bone.copy(alpha = 0.16f),
            colors.accent.copy(alpha = 0.10f),
            colors.hairline.copy(alpha = 0.28f),
        )
    )

    Surface(
        modifier = modifier,
        shape = shape,
        color = colors.surface.copy(alpha = 0.88f),
        tonalElevation = elevation,
        shadowElevation = elevation,
        border = BorderStroke(1.dp, border),
    ) {
        Box(content = content)
    }
}
