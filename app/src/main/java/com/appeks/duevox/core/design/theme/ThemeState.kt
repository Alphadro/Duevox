package com.appeks.duevox.core.design.theme

/**
 * User-selectable theme mode.
 *
 * Only the in-memory model exists for now; persistence is intentionally out of scope
 * for the Day 1 foundation.
 *
 * The Dark palette is provisional (see [DarkAppColors]), so [AppTheme] defaults to [Light].
 * [Dark] and [System] are fully wired and can be selected explicitly.
 */
enum class ThemeMode {
    System,
    Light,
    Dark,
}

/** Resolves whether the Dark palette should be used for this mode. */
fun ThemeMode.isDark(systemInDarkTheme: Boolean): Boolean = when (this) {
    ThemeMode.System -> systemInDarkTheme
    ThemeMode.Light -> false
    ThemeMode.Dark -> true
}
