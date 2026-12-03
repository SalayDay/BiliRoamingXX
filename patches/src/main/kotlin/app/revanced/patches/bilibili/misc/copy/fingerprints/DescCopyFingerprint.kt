package app.revanced.patches.bilibili.misc.copy.fingerprints

import app.revanced.patches.bilibili.patcher.fingerprint.MultiMethodFingerprint

object DescCopyFingerprint : MultiMethodFingerprint(
    returnType = "V",
    // 9.21.0: the desc-copy helper is UgcHeadlineService$b.c(String,Z)V (clipboard + text + setPrimaryClip)
    parameters = listOf("Ljava/lang/String;", "Z"),
    strings = listOf("clipboard", "text")
)
