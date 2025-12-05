private val DarkColorScheme = darkColorScheme(
    primary = CineRedPrimary,
    secondary = CineGold,
    tertiary = CineRedSecondary,
    background = CineBackground,
    surface = CineSurface,
    onPrimary = Color.White,
    onSecondary = Color.Black,
    onBackground = WhiteText,
    onSurface = WhiteText
)

private val LightColorScheme = lightColorScheme(
    primary = CineRedSecondary,
    secondary = CineGold,
    tertiary = CineRedPrimary,
    // Puedes dejar los fondos por defecto o cambiarlos a blanco
    background = Color(0xFFFFFBFE),
    surface = Color(0xFFFFFBFE),
    onPrimary = Color.White,
    onSecondary = Color.Black,
    onBackground = Color(0xFF1C1B1F),
    onSurface = Color(0xFF1C1B1F)
)