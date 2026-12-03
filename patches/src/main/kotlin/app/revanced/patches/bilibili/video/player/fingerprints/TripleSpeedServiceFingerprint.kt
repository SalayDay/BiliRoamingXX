package app.revanced.patches.bilibili.video.player.fingerprints

import app.revanced.patches.bilibili.patcher.fingerprint.MultiMethodFingerprint

object TripleSpeedServiceFingerprint : MultiMethodFingerprint(
    strings = listOf("player.player.gesture.speedup.player"),
    // The 9.21 legacy long-press coroutine retains the speed field and runs the temporary-speed callback.
    // The similarly tagged TheseusPlayerGestureService.v(Z)V only reports an event and cannot be hooked here.
    returnType = "Ljava/lang/Object;",
    parameters = listOf("Ljava/lang/Object;")
)
