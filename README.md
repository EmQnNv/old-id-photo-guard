# New-hire onboarding (step-up check)

Asks a hire for a face check only when a risk rule fires, so most sessions are never interrupted.

## Decisions

**Everything runs on the device.** HR matches a new starter to the photo they supplied during onboarding. A phone at the HR desk should keep working when the network does not, and biometric images should not travel for a simple check.

**Liveness before the match.** A spoof should never get a similarity score to argue about.

**One thing per project.** `RiskRules.needsFace` looks at the event (amount, new device, unusual hour, location jump). If it fires, the `StepUpViewModel` moves to `NeedFace`, runs identify with liveness, and only clears the session when the face matches the account that is signed in.

**Thresholds live in one file.** `Policy.kt`, because the right numbers depend on your cameras: 0.80 for matching and 0.55 for liveness are where I started.

**Passport and ID photos are often years old. Expect a lower score than a fresh selfie and review borderline cases by eye.**

## Setup

- [ ] `app/libs/` needs the FaceOnLive aar; it comes from https://github.com/FaceOnLive/Face-Recognition-SDK-Android.
- [ ] Request a licence with your device's machine code (`FaceSdk.machineCode(context)`), then add `face.license=...` to `local.properties`.
- [ ] Open the folder in Android Studio (Hedgehog or newer, JDK 17) and let Gradle sync.
- [ ] Use a physical device; liveness needs a real camera.
- [ ] Press the two buttons: a small action clears at once, the big one from a new device asks for a face check.

## Credit and related

Built on the on-device FaceOnLive SDK ([Android SDK](https://github.com/FaceOnLive/Face-Recognition-SDK-Android), [liveness SDK](https://github.com/FaceOnLive/Face-Liveness-Detection-SDK-Android)). Nothing is uploaded for the check itself.

If a face check is only one step in your onboarding (ID scan, liveness, then match), the [idv-agent](https://github.com/faceonlive/idv-agent) repo chains those together on the server side.
