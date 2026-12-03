package app.revanced.patches.bilibili.video.player.fingerprints

import app.revanced.patcher.fingerprint.MethodFingerprint

/**
 * 9.21.0: the IJK option assembly moved into IjkMediaPlayerItem.setItemOptions, which both reads
 * IjkMediaConfigParams.mEnableHwCodec and calls IIjkMediaPlayerItem.setOptionBundle.
 */
object IjkMediaPlayerOptionsFingerprint : MethodFingerprint(
    customFingerprint = { methodDef, classDef ->
        classDef.type == "Ltv/danmaku/ijk/media/player/IjkMediaPlayerItem;" &&
                methodDef.name == "setItemOptions"
    }
)
