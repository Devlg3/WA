# Companion Connect — Android prototype

A native Java Android prototype targeting Android 5.1.1 (API 22) and newer.

## Current prototype scope

- App-local PIN/text-password gate (prototype-level protection only).
- Basic home screen and WhatsApp integration status/information.
- No third-party WhatsApp protocol, account credential collection, QR interception, or unofficial session handling.

## WhatsApp integration status

**Not implemented.** This APK cannot register itself as an authorised WhatsApp linked device. It does not read/send WhatsApp messages, sync groups, transfer WhatsApp media, or place WhatsApp voice/video calls. A legitimate connection must use an official supported WhatsApp client or eligible Meta Business APIs. Meta APIs do not provide full personal WhatsApp parity, and ordinary existing group access is not generally exposed.

The APK can still be built and installed as a UI/security prototype on Android 5.1.1. Actual compatibility and performance must be tested on the Oppo A37f.

## Build using GitHub Actions

This repository includes `.github/workflows/build-apk.yml` at the repository root. Upload the contents of this ZIP to a new GitHub repository, then:

1. Open the repository's **Actions** tab.
2. Select **Build Android APK**.
3. Select **Run workflow** (or push to `main`/`master`).
4. When the workflow completes, open its run and download the `companion-connect-debug-apk` artifact.
5. Extract `app-debug.apk` and install it on the test device. Android may ask permission to install apps from that source.

The workflow builds a debug APK. It is not a Play Store release and is not signed with a production key.

## Local build requirements

- JDK 17
- Gradle 8.7
- Android SDK Platform 35 and Build Tools 35.0.0

From this directory run `gradle assembleDebug`.
