# Human + AI Patching Collaboration Guide

A practical workflow guide for working alongside AI agents (`MorphePatcher`, `apk-analyst`, `patch-coder`) in **`VoidPanther0/voidpanther-patches`** so you can steer reverse engineering, supply high-signal clues, and save tokens.

---

## 1. Division of Roles (Human vs. AI)

| Task | Human (You) | AI Agent |
| :--- | :--- | :--- |
| **Target Selection** | Decide which app, version, and feature to patch | Inspect APK structure, strings, and smali/native code |
| **Runtime Clues** | Capture UI text, toast messages, logcat errors, or screen flows | Trace strings/classes back to exact methods & instructions |
| **Architecture & Decisions** | Choose patch behavior, default options, or risk level | Write Morphe `2.9.0+` Kotlin fingerprints, patches & extensions |
| **Verification** | Test real-world UI/UX on device and report edge cases | Run `tools/pipeline.py`, unit tests, and static gates |

---

## 2. How to Help the AI (High-Signal Prompts)

Instead of asking *"Make patches for app X"*, give the AI **anchors** so it skips blind searching and saves tokens:

1. **Exact Visible Strings:** Share exact button labels, popup titles, or error messages (e.g., *"Root detected"*, *"Update required"*, *"Premium only"*).
2. **Package & Version:** Mention the exact `packageName` and `versionName` / `versionCode` of the target APK.
3. **Desired Outcome:** Specify whether you want a boolean return override (`return true/false`), a void no-op, a URL/config swap, or a toggleable patch option.
4. **Device Feedback:** If a patch crashes or fails at runtime, paste only the `AndroidRuntime` fatal exception stack trace from `adb logcat`.

### Prompt Templates You Can Copy-Paste

**A. New Patch Discovery & Build**
```text
Auto-pipeline: workspace/<app-folder>/
Focus on:
1. Bypassing root/emulator check triggered by string "<EXACT_TEXT>"
2. Unlocking feature "<FEATURE_NAME>" shown on <SCREEN_NAME>
Use python tools/*.py helpers first and keep context compact.
```

**B. Updating Broken Fingerprints After App Update**
```text
Update-app: <package.name> <path/to/new.apk>
Re-anchor broken fingerprints, run python tools/verify.py --all, and summarize only changed methods.
```

**C. Targeted Fix With Logcat**
```text
Patch <PatchName> crashes on launch with this trace:
<PASTE_ONLY_FATAL_EXCEPTION_LINES>
Inspect only the affected class/method and fix the hook.
```

---

## 3. Token-Saving Rules for Human + AI Sessions

* **Run `tools/` First:** Always let the AI run `python tools/pipeline.py`, `auto_extract.py`, `dexcheck.py`, `fingerprints.py`, and `verify.py` instead of dumping raw `jadx` or `apktool` output.
* **Drop Clean Inputs:** Place target APKs inside `workspace/<app>/` before starting a session so `apk-analyst` can stage them immediately.
* **Keep `UPCOMING_PATCHES.md` Updated:** Jot down app names, versions, and feature ideas in `UPCOMING_PATCHES.md` as a shared backlog for future AI runs.
* **One App / Feature Per Cycle:** Narrow prompts prevent agents from reading unrelated DEX classes.

---

## 4. Quick Local Commands (Human Cheat Sheet)

```bash
# 1. Check environment & workspace health
python tools/pipeline.py doctor

# 2. Refresh AI skills from Morphe-Patches-SKILL
npx github:VoidPanther0/Morphe-Patches-SKILL --update .

# 3. Build patches (.mpp) locally
./gradlew buildAndroid

# 4. Run full build -> static gate -> apply -> install -> A/B test
python tools/pipeline.py loop --package com.example.app --install --ab

# 5. Verify fingerprints & repo checks before commit
python tools/verify.py --all
```

---

## 5. Git Commit Conventions (Skipping CI When Needed)

* **Docs-only updates** (like `HUMAN_AI_GUIDE.md`, `README.md`, `UPCOMING_PATCHES.md`): include `[skip ci]` in the commit message so GitHub Actions does not trigger an unnecessary build/release run.
* **Patch code updates** (`patches/`, `extensions/`): use standard Conventional Commits (`feat:`, `fix:`, `chore:`) without `[skip ci]` so semantic-release and `.mpp` builds run automatically.
