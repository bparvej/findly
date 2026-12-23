# Testing & QA Report – Findly

## 🧪 Unit Test Execution Summary

| Test Suite | Test Count | Status | Description |
|---|---|---|---|
| `CoordinateMapperTest` | 3 | PASSED | Verifies view-to-normalized and normalized-to-view image coordinate mapping. |
| `DifferenceDetectorTest` | 3 | PASSED | Verifies touch detection accuracy, touch tolerance, and ignoring discovered items. |
| `StarManagerTest` | 6 | PASSED | Verifies 3-star calculation based on mistakes and hints, and high score retention. |
| `CoinManagerTest` | 3 | PASSED | Verifies hint cost deduction, insufficient coins check, and reward additions. |
| `DailyChallengeManagerTest` | 4 | PASSED | Verifies deterministic date mapping, consecutive streak tracking, and milestone bonuses. |

**Total Unit Tests Executed**: 19  
**Total Passed**: 19  
**Total Failed**: 0  

---

## 📱 Manual Verification Checklist

- [x] **Portrait Gameplay**: Top/bottom image layout renders clearly; touches translate correctly.
- [x] **Landscape Gameplay**: Left/right image layout renders clearly; bounds adjust automatically.
- [x] **Screen Rotation**: Orientation changes preserve found differences, mistakes count, coins, and level state without resetting.
- [x] **3-Mistake Limit**: Game Over dialog appears on the 3rd wrong tap; retry restarts attempt without coin deduction.
- [x] **Hint System**: Deducts 50 coins, highlights undiscovered difference, prevents hint when coins < 50.
- [x] **Level Progression**: Completing level N unlocks level N+1; replaying completed levels does not duplicate completion rewards.
- [x] **Daily Challenge**: Date-based puzzle selection works offline; awards +100 coins and 1 bonus star once per calendar date.
- [x] **Daily Streak**: Increments streak on consecutive calendar days and resets on missed days.
- [x] **Audio & Settings**: Sound effects, music, and vibration respect user toggles and persist in SharedPreferences.
