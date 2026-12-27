package app.template.patches.mlbb.analytics

import app.morphe.patcher.patch.patch
import app.morphe.patcher.util.returnEarly
import app.template.patches.shared.Constants.COMPATIBILITY_MOBILE_LEGENDS

@Suppress("unused")
val disableFirebaseAnalyticsLoggingPatch = patch(
    name = "Disable Firebase Analytics event logging",
    description = "Drops events sent to Firebase Analytics.",
    default = false,
) {
    compatibleWith(COMPATIBILITY_MOBILE_LEGENDS)

    execute {
        // Void method: returning early drops the event without touching other SDKs.
        FirebaseAnalyticsLogEventFingerprint.method.returnEarly()
    }
}
