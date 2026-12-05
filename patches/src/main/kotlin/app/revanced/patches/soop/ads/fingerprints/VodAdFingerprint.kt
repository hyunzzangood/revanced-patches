package app.revanced.patches.soop.ads.fingerprints

import app.morphe.patcher.Fingerprint
import com.android.tools.smali.dexlib2.AccessFlags

/**
 * The app's developer-mode switch that both VOD players consult before playing a pre-roll
 * or mid-roll ad (the legacy `VodPlayerFragment` ad starter and the refactored VOD player).
 * The class and method keep their real names because they back a Hilt-bound interface.
 */
internal object SkipVodPrerollAdFingerprint : Fingerprint(
    definingClass = "Lcom/afreecatv/developer/impl/data/repository/impl/DevModeRepositoryImpl;",
    name = "isSkipVodPrerollAd",
    accessFlags = listOf(AccessFlags.PUBLIC),
    parameters = listOf(),
    returnType = "Z",
)
