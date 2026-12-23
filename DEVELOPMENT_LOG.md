# Development Log – Findly

## Project Information
- **Application**: Findly – Find the Difference
- **Package**: `com.bparvej.findly`
- **Language**: Java ONLY
- **UI Technology**: Native Android XML + Custom View Canvas
- **Minimum SDK**: API 24 (Android 7.0)

---

## Execution Phases & Milestones

### Phase 1 – Project Audit and Foundation
- Configured root `build.gradle`, `settings.gradle`, `gradle.properties`, and `app/build.gradle`.
- Configured `JAVA_HOME` with JDK 17 and Gradle wrapper 8.11.1.
- Created base XML resource files (`strings.xml`, `colors.xml`, `themes.xml`) and `AndroidManifest.xml`.

### Phase 2 – Data & Persistence Layer
- Created Room entities: `PlayerProgressEntity`, `LevelProgressEntity`, `DailyChallengeEntity`, `DailyStreakEntity`.
- Created `ProgressDao` interface and `AppDatabase`.
- Created `GameRepository` managing thread execution and callbacks.
- Created `CoinManager`, `StarManager`, `SettingsManager`, and `SoundManager`.

### Phase 3 – Game Engine & Custom View
- Created `Difference` and `LevelConfig` POJOs.
- Implemented `CoordinateMapper` for letterboxed image bounds to normalized coordinate `[0.0, 1.0]` conversion.
- Implemented `DifferenceDetector` with touch tolerance radius.
- Implemented `GameEngine` state machine.
- Created `GameView` custom view supporting dual portrait/landscape layout, green circle highlights, hint pulses, and wrong tap indicators.

### Phase 4 – UI & Navigation Screens
- Implemented `MainActivity` with bottom navigation.
- Created `HomeFragment`, `WorldSelectionFragment`, `LevelSelectionFragment`, and `SettingsFragment`.
- Implemented `WorldAdapter` and `LevelAdapter`.
- Implemented `GameplayActivity` with status headers, pause dialog, game over dialog, and level completion dialog.

### Phase 5 – Daily Challenge & Streak System
- Implemented `DateUtils` for calendar date key calculation and day differences.
- Created `DailyChallengeManager` for date-to-challenge mapping and streak milestone bonus logic.
- Implemented `DailyChallengeActivity` supporting daily completion rewards (+100 coins, 1 bonus star) and streak tracking.

### Phase 6 – Assets & Level Data
- Generated 100 level JSON configuration files in `assets/levels/level_001.json` through `level_100.json`.
- Generated 30 daily challenge JSON configuration files (`daily_001.json` through `daily_030.json`).
- Built `BitmapUtils` with dynamic 3D cartoon fantasy canvas renderer as procedural fallback.
- Created vector drawables for app launcher icon (`ic_launcher.xml`, `ic_launcher_round.xml`).

### Phase 7 – Testing & Verification
- Created unit tests: `CoordinateMapperTest`, `DifferenceDetectorTest`, `StarManagerTest`, `CoinManagerTest`, `DailyChallengeManagerTest`.
- Executed `./gradlew test` -> **BUILD SUCCESSFUL**, all unit tests passed.

---

## Asset Inventory
- **Level Configurations**: 100 JSON configuration files (5 differences per level) + 30 Daily Challenge files.
- **Visual Assets**: Adaptive vector launcher icons and procedural 3D cartoon canvas renderer.
- **Audio Assets**: SoundPool / MediaPlayer wrapper with configurable user audio toggles.
