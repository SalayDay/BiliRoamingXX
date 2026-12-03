package app.revanced.patches.bilibili.video.player.patch

import app.revanced.patcher.data.BytecodeContext
import app.revanced.patcher.extensions.InstructionExtensions.addInstructions
import app.revanced.patcher.patch.annotation.CompatiblePackage
import app.revanced.patcher.patch.annotation.Patch
import app.revanced.patches.bilibili.patcher.patch.MultiMethodBytecodePatch
import app.revanced.patches.bilibili.utils.exception
import app.revanced.patches.bilibili.video.player.fingerprints.TripleSpeedServiceFingerprint
import app.revanced.patches.bilibili.video.player.fingerprints.TripleSpeedServiceUniteFingerprint
import com.android.tools.smali.dexlib2.Opcode
import com.android.tools.smali.dexlib2.iface.instruction.OneRegisterInstruction
import com.android.tools.smali.dexlib2.iface.instruction.ReferenceInstruction
import com.android.tools.smali.dexlib2.iface.reference.FieldReference
import com.android.tools.smali.dexlib2.iface.instruction.formats.Instruction35c
import com.android.tools.smali.dexlib2.iface.reference.MethodReference

@Patch(
    name = "Long press playback speed",
    description = "自定义播放器长按播放速度",
    compatiblePackages = [
        CompatiblePackage(name = "tv.danmaku.bili"),
        CompatiblePackage(name = "tv.danmaku.bilibilihd"),
        CompatiblePackage(name = "com.bilibili.app.in")
    ]
)
object LongPressPlaybackSpeedPatch : MultiMethodBytecodePatch(
    fingerprints = setOf(TripleSpeedServiceUniteFingerprint),
    multiFingerprints = setOf(TripleSpeedServiceFingerprint),
) {
    override fun execute(context: BytecodeContext) {
        super.execute(context)
        TripleSpeedServiceFingerprint.result.mapNotNull { r ->
            val instructions = r.mutableMethod.implementation?.instructions ?: return@mapNotNull null
            instructions.withIndex().firstNotNullOfOrNull { (index, instruction) ->
                val field = (instruction as? ReferenceInstruction)?.reference as? FieldReference
                if (instruction.opcode == Opcode.IGET && field?.name == "\$speed" && field.type == "F") {
                    index to (instruction as OneRegisterInstruction).registerA
                } else null
            }?.let { (index, register) ->
                // 9.21.0 moved the long-press speed into the coroutine's $speed field. Clamp/override
                // that value immediately after loading it, before it is passed to the temporary-speed handler.
                r.mutableMethod.addInstructions(
                    index + 1, """
                    invoke-static {v$register}, Lapp/revanced/bilibili/patches/PlaybackSpeedPatch;->longPressSpeed(F)F
                    move-result v$register
                """.trimIndent()
                )
                true
            }
        }.ifEmpty {
            throw TripleSpeedServiceFingerprint.exception
        }
        TripleSpeedServiceUniteFingerprint.result?.mutableClass?.methods?.first { m ->
            m.name == "<init>" && m.parameterTypes.let { it.size == 4 && it[1] == "F" }
        }?.addInstructions(
            0, """
            invoke-static {p2}, Lapp/revanced/bilibili/patches/PlaybackSpeedPatch;->longPressSpeed(F)F
            move-result p2
        """.trimIndent()
        )
    }
}
