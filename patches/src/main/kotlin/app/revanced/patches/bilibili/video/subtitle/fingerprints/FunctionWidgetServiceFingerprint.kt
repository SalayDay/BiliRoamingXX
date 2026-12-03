package app.revanced.patches.bilibili.video.subtitle.fingerprints

import app.revanced.patcher.fingerprint.MethodFingerprint

object FunctionWidgetServiceFingerprint : MethodFingerprint(
    // 9.21.0: the function-widget service moved to Lraj0; the only place still carrying this marker is
    // raj0.l(...)V, and the patch only needs the defining class' service interface.
    strings = listOf("illegal function type"),
    returnType = "V"
)
