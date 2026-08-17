package mx.hypatiakids.digital.ui.theme

import androidx.compose.material3.MaterialTheme
import androidx.compose.material3.Typography
import androidx.compose.material3.lightColorScheme
import androidx.compose.runtime.Composable
import androidx.compose.ui.graphics.Color

val SkyBlue = Color(0xFF80B0D0)
val DinoGreen = Color(0xFF2F8F46)
val DeepGreen = Color(0xFF104020)
val VolcanoOrange = Color(0xFFF28B24)
val SunYellow = Color(0xFFFFD33D)
val PurpleRock = Color(0xFF8E5E9F)
val CoralRed = Color(0xFFD9412F)
val Paper = Color(0xFFFFFAF2)
val Ink = Color(0xFF152238)

private val HypatiaColors = lightColorScheme(
    primary = DinoGreen,
    onPrimary = Color.White,
    secondary = VolcanoOrange,
    onSecondary = Color.White,
    tertiary = PurpleRock,
    background = Paper,
    onBackground = Ink,
    surface = Color.White,
    onSurface = Ink,
)

@Composable
fun HypatiaKidsTheme(content: @Composable () -> Unit) {
    MaterialTheme(
        colorScheme = HypatiaColors,
        typography = Typography(),
        content = content,
    )
}
