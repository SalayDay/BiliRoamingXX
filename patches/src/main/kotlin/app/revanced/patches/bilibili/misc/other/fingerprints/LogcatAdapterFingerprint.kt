package app.revanced.patches.bilibili.misc.other.fingerprints

import app.revanced.patcher.fingerprint.MethodFingerprint

object LogcatAdapterFingerprint : MethodFingerprint(
    // 9.21.0: 原常量 "BLOG-EVENT-" 改为 "BLOG-EVENT"，宿主方法签名不变（Lm78;->event(String,String)V）
    strings = listOf("BLOG-EVENT"),
    returnType = "V",
    parameters = listOf("Ljava/lang/String;", "Ljava/lang/String;")
)
