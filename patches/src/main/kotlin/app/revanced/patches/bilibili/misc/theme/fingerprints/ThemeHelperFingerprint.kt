package app.revanced.patches.bilibili.misc.theme.fingerprints

import app.revanced.patcher.fingerprint.MethodFingerprint

object ThemeHelperFingerprint : MethodFingerprint(
    // 9.21.0: the old (Context)I helper was inlined; the same class still owns the theme
    // entry keys in h(Context)V, and its color table is the only [I field of that class.
    strings = listOf("theme_entries_last_key"),
    returnType = "V",
    parameters = listOf("Landroid/content/Context;")
)
