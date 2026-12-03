package app.revanced.patches.bilibili.video.subtitle.fingerprints

import app.revanced.patcher.fingerprint.MethodFingerprint

/**
 * 9.21.0 renamed the four AB keys into a real API: InteractLayerService.recordSelectedSubtitle
 * now takes three booleans (main/vice/bilingual selection).
 */
object RecordSelectedSubtitleFingerprint : MethodFingerprint(
    returnType = "V",
    parameters = listOf("Z", "Z", "Z"),
    customFingerprint = { methodDef, classDef ->
        classDef.type == "Ltv/danmaku/biliplayerv2/service/interact/biz/InteractLayerService;" &&
                methodDef.name == "recordSelectedSubtitle"
    }
)
