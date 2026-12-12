package com.appeks.duevox.core.design.theme

/**
 * User-selectable theme mode.
 *
 * Only the in-memory model exists for now; persistence is intentionally out of scope
 * for the Day 1 foundation.
 *
 * TODO(designer): the Dark palette is incomplete (see [DarkAppColors]), so
 *  [AppTheme] defaults to [Light]. [Dark] and [System] are wired structurally only.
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
