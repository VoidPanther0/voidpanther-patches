package app.template.patches.mlbb.update

import app.morphe.patcher.patch.patch
import app.morphe.patcher.util.returnEarly
import app.template.patches.shared.Constants.COMPATIBILITY_MOBILE_LEGENDS

@Suppress("unused")
val disableInAppUpdatePromptPatch = patch(
    name = "Disable in-app update prompt",
    description = "Stops the in-app update check from reporting an available update.",
    default = false,
) {
    compatibleWith(COMPATIBILITY_MOBILE_LEGENDS)

    execute {
        InAppUpdateCheckFingerprint.method.returnEarly()
        InAppUpdateIsAvailableFingerprint.method.returnEarly(false)
    }
}
