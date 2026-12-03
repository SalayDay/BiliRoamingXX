package app.revanced.patches.bilibili.misc.notification.fingerprints

import app.revanced.patcher.fingerprint.MethodFingerprint

/**
 * 9.21.0 replaced the `ff_background_use_system_media_controls` AB switch with the
 * `dd_enable_system_media_control` device-decision flag. The lambda returns a boxed Boolean.
 */
object MediaControlAbFingerprint : MethodFingerprint(
    strings = listOf("dd_enable_system_media_control"),
    returnType = "Ljava/lang/Object;",
    parameters = listOf()
)
