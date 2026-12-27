Luma TV Check 1.2.0 — verified build and emulator QA
- Signed APK, apksigner v2/v3 pass; native signing certificate retained.
- Isolated Medium_Phone_API_37.0 Android 17 emulator, app surface 1280x720. Install baseline 1.1.1 then upgrade via adb install -r 1.2.0: both Success.
- Captured real current screenshots: menu, uniformity, HDR capabilities/no advertised formats on emulator, SDR dark and bright steps, motion, links, gradients/patterns, stereo, system.
- Pixel assertions pass: full-field black and 128 gray, monotonic horizontal and vertical grayscale gradients, dark and bright gradients, all 8 SDR dark and all 8 bright exact gray levels.
- Motion position changed across 2 real captures, target present after speed change; not an actual FPS, Hz or response-time test.
- QR from real links screenshot successfully decoded with jsQR: https://www.tiktok.com/@luma.by.ingraveyard
- App process alive after test; no matching AndroidRuntime fatal error. Stereo page navigation only, audio output not retested. Real TV validation of new 1.2.0 tests pending. User confirmed 1.1.1 working on physical TV.