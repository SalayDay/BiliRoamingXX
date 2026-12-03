package app.revanced.patches.bilibili.misc.settings.fingerprints

import app.revanced.patcher.fingerprint.MethodFingerprint

object PreferenceManagerFingerprint : MethodFingerprint(
    // 9.21.0: setDefaultValues 被 R8 收敛成 (I, Context)V（宿主 Landroidx/preference/c;->d）
    strings = listOf("_has_set_default_values"),
    parameters = listOf("I", "Landroid/content/Context;"),
    returnType = "V"
)
