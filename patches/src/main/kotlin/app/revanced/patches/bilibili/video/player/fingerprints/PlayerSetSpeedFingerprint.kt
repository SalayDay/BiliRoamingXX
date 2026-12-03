package app.revanced.patches.bilibili.video.player.fingerprints

import app.revanced.patcher.fingerprint.MethodFingerprint

/**
 * 9.21.0 removed the settings-string based createSpeed host. The player core still exposes
 * setPlaySpeed(F)V right next to getPlaySpeed()F, and every speed change (user pick or restore)
 * goes through it.
 */
object PlayerSetSpeedFingerprint : MethodFingerprint(
    returnType = "V",
    parameters = listOf("F"),
    customFingerprint = { methodDef, classDef ->
        methodDef.name == "setPlaySpeed" && classDef.methods.any {
            it.name == "getPlaySpeed" && it.parameterTypes.isEmpty() && it.returnType == "F"
        }
    }
)
