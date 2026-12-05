package app.revanced.patches.soop.ads

import app.morphe.patcher.patch.patch
import app.morphe.patcher.util.returnEarly
import app.revanced.patches.soop.ads.fingerprints.SkipVodPrerollAdFingerprint
import app.revanced.patches.soop.shared.Constants.COMPATIBILITY_SOOP

@Suppress("unused")
val removeVodAdsPatch = patch(
    name = "Remove VOD ads",
    description = "Removes VOD pre-roll and mid-roll ads by turning on the app's own " +
        "developer switch that skips VOD ads in both VOD players.",
) {
    compatibleWith(COMPATIBILITY_SOOP)

    execute {
        // Previously this patch forced the QuickView status getter to "QUICKVIEW_PLUS".
        // Since 8.36.x the status is read from a field, so the old lookup hit the
        // cookie-key getter instead, leaving ads in place and corrupting the login key.
        SkipVodPrerollAdFingerprint.method.returnEarly(true)
    }
}
