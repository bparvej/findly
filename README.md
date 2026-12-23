# Findly – Find the Difference

**Findly – Find the Difference** is a native Android visual puzzle game built entirely in **Java** and **Android XML Layouts**. 

Designed with a 3D cartoon fantasy aesthetic, players compare two nearly identical pictures to discover five hidden differences before making three mistakes.

---

## 🌟 Key Features

- **100 Playable Normal Levels**: Spread across 6 fantasy worlds:
  1. *Magical Forest* (Levels 1–20)
  2. *Fantasy Kingdom* (Levels 21–40)
  3. *Candy Land* (Levels 41–55)
  4. *Underwater World* (Levels 56–70)
  5. *Adventure Island* (Levels 71–85)
  6. *Dreamland* (Levels 86–100)
- **Daily Challenge Mode**: Date-based puzzle generator offering a unique challenge each calendar day, +100 daily coins, bonus stars, and consecutive daily streak milestone rewards.
- **Custom Game Engine**: Built on Android `Canvas` and `GameView`, featuring normalized touch coordinate mapping `[0.0, 1.0]`, letterboxing transformation matrices, animated green circle highlights, and red mistake feedback.
- **Coin & Star Economy**: 
  - 50 coins per first completion of a normal level
  - 100 coins per daily challenge completion
  - 50 coins hint system (temporarily highlights an undiscovered difference)
  - 3-Star scoring system based on mistakes and hint usage
- **Responsive Orientation**: Fluidly supports both Portrait (vertical split) and Landscape (horizontal split) orientations without resetting state or losing game progress.
- **Local Persistence**: Powered by **Room Database** and **SharedPreferences** for saving player progress, completed levels, high star scores, daily challenges, and user audio settings.
- **100% Offline Gameplay**: No internet connection required. Zero timers or forced ads in the MVP.

---

## 🛠️ Architecture & Tech Stack

- **Language**: Java 17
- **UI Framework**: Native Android XML layouts & Custom View Canvas rendering
- **Minimum SDK**: Android 7.0 (API 24)
- **Target SDK**: Android 14 (API 34)
- **Database**: Room Persistence Library (`androidx.room`)
- **JSON Parser**: Google Gson (`com.google.code.gson`)
- **Audio Engine**: `SoundPool` for sound effects and `MediaPlayer` for background music
- **Build System**: Gradle 8.11.1 with Android Gradle Plugin (AGP) 8.7.2

---

## 🚀 Building & Running

1. **Prerequisites**:
   - JDK 17
   - Android SDK Platform 34
   - Android Studio Iguana or newer

2. **Command Line Build**:
   ```bash
   ./gradlew assembleDebug
   ```

3. **Run Unit Tests**:
   ```bash
   ./gradlew test
   ```

---

## 📜 Documentation

- [`DEVELOPMENT_LOG.md`](file:///F:/repo/findly/DEVELOPMENT_LOG.md): Complete phase-by-phase implementation record.
- [`TESTING.md`](file:///F:/repo/findly/TESTING.md): QA test plan, unit test results, and manual verification matrix.
