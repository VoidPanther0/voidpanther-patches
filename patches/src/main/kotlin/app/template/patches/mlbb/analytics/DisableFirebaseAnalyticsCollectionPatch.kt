package app.template.patches.mlbb.analytics

import app.morphe.patcher.extensions.InstructionExtensions.addInstructions
import app.morphe.patcher.patch.patch
import app.template.patches.shared.Constants.COMPATIBILITY_MOBILE_LEGENDS

@Suppress("unused")
val disableFirebaseAnalyticsCollectionPatch = patch(
    name = "Disable Firebase Analytics collection",
    description = "Forces Firebase Analytics collection off when the app turns it on.",
    default = false,
) {
    compatibleWith(COMPATIBILITY_MOBILE_LEGENDS)

    execute {
        // The boolean parameter is p1 in this instance method: force it to false,
        // then let the original method run with the forced value.
        FirebaseAnalyticsCollectionEnabledFingerprint.method.addInstructions(0, "const/4 p1, 0x0")
    }
}
