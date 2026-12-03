package app.revanced.patches.bilibili.video.quality.fingerprints

import app.revanced.patcher.fingerprint.MethodFingerprint

object PlayerSettingHelperFingerprint : MethodFingerprint(
    returnType = "I",
    // 9.21.0: 日志串 "get free data failed" 已不存在；仅靠类名字符串即可唯一定位（Ll212;->a()I）
    strings = listOf("PlayerSettingHelper")
)
