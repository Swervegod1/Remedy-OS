# Remedy OS · AEGIS Home 0.1

## Help fund the next classroom test

Can a learner predict the distance around a can with a ruler and a piece of string? Stemple Media Group is building Remedy OS around activities that start on a phone and continue away from it.

**[Sponsor the pilot or offer a device](https://github.com/Swervegod1/Remedy-OS/issues/1)** · [Try the lesson](https://remedy-os.chaste4442.chatgpt.site/lesson.html) · [Campaign page](https://remedy-os.chaste4442.chatgpt.site) · [Media kit](press/README.md)

We're seeking funding for Android device testing, educator-reviewed lessons and a comparison of active screen time, task completion and next-day recall. The first browser lesson has passed automated tests. On-device results and health benefits remain unverified.

An offline Android and desktop pilot for hands-on learning. [Printable worksheet](out/worksheet.pdf) · [Architecture](docs/REMEDY-AEGIS-S26-Spec.md) · [Test results](verification.txt)

![Geometry lesson preview](out/home.png)

Open web/index.html in Chromium, or install the test APK as an ordinary app on a spare Android 10+ device. Keep One UI as default until on-device testing. Tap Self-test, then try a lesson in airplane mode. The Android Apps menu includes Home settings. To revert choose One UI Home under Settings → Apps → Choose default apps → Home app. Removing the app deletes local records. The pilot signing key is temporary, so a future build may require uninstalling first.

## Scope
Kotlin WebView hosts a self-contained paper lesson with a Rust WebAssembly rubric shared with desktop. This pilot substitutes for Compose/JNI and Slint. Only Home is present. Dept 5 provides one original printable worksheet. Dept 8 supplies simulated numbers, no USB. Input is manual with an optional disposable drawing pad. Scoring depends on partner attestation. No OCR, camera grading, local LLM, voice recognition, screen time sensing, background health controls, Linux VM setup or mesh. Read aloud requests a local English voice from the installed engine. No claim about third-party keyboard, voice engine or print service behavior.

Use sample data only. The vault keeps one manual AES-GCM checkpoint with PBKDF2-SHA256, independent salt and nonce per save, in origin storage. No Keystore, SQLCipher, recovery or automatic save. Browser storage can be cleared or tied to a file path. Reality mode is a black page, not a system lock. Power or normal timeout turns the display off.

## Rebuild from this folder
Linux with Java 21, Python 3, zip, keytool and Rust 1.85.0 with wasm32-unknown-unknown. Set TOOLS to a directory containing android-35/android.jar (platform 35), android-15/ (Build Tools 35.0.0) and kotlinc/ (Kotlin 2.0.21). Set KEYFILE to your private signing keystore path outside the project and SIGNPASS in your local environment. Run bash scripts/build.sh. The script creates a pilot key if missing. Preserve it privately for updates. Never distribute the key. Edit core/template.html, not the generated page.

## Verification
Run python scripts/verify_compatibility.py with Playwright and Chromium, optionally setting CHROME to a compatible binary. Actual run used headless Chromium 131. See verification.txt. No device, health or commercial readiness claims. Before switching Home, verify application list, Settings access, back behavior, rotation, dark page exit, print preview, cold restart, offline speech and emergency access on the test device. Do not place emergency test calls.
