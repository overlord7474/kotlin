package designsystem.theme

import androidx.compose.material3.MaterialTheme
import androidx.compose.material3.lightColorScheme
import androidx.compose.runtime.Composable


private val Colors = lightColorScheme(
    primary = Primary,
    background = Background,
    surface = Surface,
    secondary = Secondary,
    onBackground = TextPrimary,
    onSurface = TextPrimary,
)


@Composable
fun RecipeTheme(
    content: @Composable () -> Unit
) {
    MaterialTheme(
        colorScheme = Colors,
        typography = AppTypography,
        content = content
    )
}