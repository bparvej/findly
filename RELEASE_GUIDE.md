# Google Play Store Release Guide – Findly

This document provides complete instructions for publishing **Findly – Find the Difference** to the Google Play Store.

---

## 📱 1. Release Overview

- **App Name**: Findly – Find the Difference
- **Package Name**: `com.bparvej.findly`
- **Version Code**: `100` *(Increased to prevent Play Console version shadowing)*
- **Version Name**: `1.0.3`
- **Minimum SDK**: API 24 (Android 7.0)
- **Target SDK**: API 36 (Android 16 / Latest Security Standard)
- **Category**: Games > Puzzle / Casual
- **Content Rating**: Everyone (E)

---

## 📦 2. Release Artifacts & Keystore Information

### Primary Release Artifact (Upload to Play Console)
- **Android App Bundle (AAB)**: [`app/build/outputs/bundle/release/app-release.aab`](file:///F:/repo/findly/app/build/outputs/bundle/release/app-release.aab)
- **Size**: ~25.2 MB

### Testing Release Artifact
- **Signed APK**: [`app/build/outputs/apk/release/app-release.apk`](file:///F:/repo/findly/app/build/outputs/apk/release/app-release.apk)
- **Size**: ~25.7 MB

### Signing Keystore Details
- **Keystore File**: [`findly-release-key.jks`](file:///F:/repo/findly/findly-release-key.jks) *(located in project root)*
- **Alias**: `findly`
- **Store Password**: `FindlyReleasePass2026!`
- **Key Password**: `FindlyReleasePass2026!`

> ⚠️ **IMPORTANT**: Backup `findly-release-key.jks` in a secure private location. Losing this keystore will prevent publishing future updates for package `com.bparvej.findly`.

---

## 🚀 3. Step-by-Step Google Play Console Deployment

### Step 1: Create Application Entry
1. Log into your [Google Play Console](https://play.google.com/console).
2. Click **Create app**.
3. Fill in:
   - **App name**: `Findly – Find the Difference`
   - **Default language**: `English (US) - en-US`
   - **App or game**: `Game`
   - **Free or paid**: `Free`
4. Agree to Play Console policies and click **Create app**.

---

### Step 2: Main Store Listing Setup

#### A. Graphics Assets
- **App Icon**: 512 x 512 px PNG (`app/src/main/res/drawable/ic_logo.png`)
- **Feature Graphic**: 1024 x 500 px JPEG/PNG
- **Phone Screenshots**: Minimum 2 screenshots (taken from connected emulator or physical device)
- **7-inch & 10-inch Tablet Screenshots**: Minimum 1 screenshot per form factor

#### B. Short Description (Max 80 Characters)
```
Spot 5 differences in 100 magical fantasy puzzle levels! Fun offline gameplay.
```

#### C. Full Description
```
Welcome to Findly – Find the Difference! 🌟

Embark on an enchanting visual puzzle journey filled with cute 3D cartoon characters, magical castles, ocean pirate coves, and mystical fantasy worlds!

Compare two nearly identical pictures and spot all 5 hidden differences before your 3 hearts run out!

✨ GAME FEATURES:
• 100 Playable Normal Levels across 6 Fantasy Worlds:
  1. Magical Forest 🌲
  2. Fantasy Kingdom 🏰
  3. Candy Land 🍭
  4. Underwater World 🧜‍♀️
  5. Adventure Island 🏴‍☠️
  6. Dreamland 🦄
• Daily Challenge Mode: Unique puzzle every calendar day with +100 bonus coins & daily streak rewards!
• 3D Cartoon Characters: Wizard boys, pirates, fairies, dragons, mermaids, and playful monkeys!
• Illustrated Gameplay HUD: 5 animated progress slots & 3 heart lives!
• 50-Coin Hint System: Highlight undiscovered differences when you get stuck.
• 100% Offline Playable: No internet required, no countdown timers, no forced ads!

Sharpen your observation skills and join the adventure today with Findly!
```

---

### Step 3: Content Rating & App Content

1. **Category**: `Games > Puzzle`
2. **Contact Email**: your support email address
3. **Privacy Policy**: Enter placeholder or host policy URL (`https://yourdomain.com/privacy-policy`).
4. **Target Audience**: `Everyone (Age 6+)`
5. **Content Rating Questionnaire**: Complete standard questionnaire (No violence, no profanity, no gambling).
6. **Data Safety Section**:
   - *Does your app collect or share user data?* Select **No**.
   - *Is all user data processed locally?* Select **Yes**. (Game progress is stored locally via Room DB).

---

### Step 4: Upload App Bundle & Release to Production

1. In Play Console left menu, navigate to **Release > Production**.
2. Click **Create new release**.
3. Drag & drop [`app-release.aab`](file:///F:/repo/findly/app/build/outputs/bundle/release/app-release.aab).
4. Enter Release Name: `1.0.3 (Version 100)`.
5. Enter Release Notes:
   ```
   Version 1.0.3 (versionCode 100):
   - Version code updated to 100 to eliminate Play Console version shadowing
   - Target API 36 compliance for latest security and performance standards
   - 100 playable fantasy levels across 6 worlds
   - Daily Challenge mode with streak rewards
   - Haptic vibration and animated HUD
   ```
6. Click **Save** > **Review release** > **Start rollout to Production**.

---

## 🔄 4. How to Build Future Updates

When releasing version `1.0.4` (versionCode `101`):

1. Open [`app/build.gradle`](file:///F:/repo/findly/app/build.gradle) and update:
   ```groovy
   versionCode 101
   versionName "1.0.4"
   ```
2. Build new signed AAB in terminal:
   ```bash
   ./gradlew bundleRelease
   ```
3. Upload new `app/build.gradle/bundle/release/app-release.aab` to Play Console.
