package app.revanced.patches.bilibili.misc.other.fingerprints

import app.revanced.patcher.fingerprint.MethodFingerprint

object BLRouteBuilderFingerprint : MethodFingerprint(
    // 9.21.0: 原 Builder 的 toString 变成 RouteRequest(targetUri=...)，宿主类为 Lcom/bilibili/lib/blrouter/RouteRequest;
    // 该类仍有 <init>(Landroid/net/Uri;)V，正是 BLRoutePatch 要改的构造器
    strings = listOf("RouteRequest(targetUri=")
)
