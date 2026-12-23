package com.bparvej.findly.data;

import androidx.room.Dao;
import androidx.room.Insert;
import androidx.room.OnConflictStrategy;
import androidx.room.Query;
import androidx.room.Update;

import com.bparvej.findly.models.DailyChallengeEntity;
import com.bparvej.findly.models.DailyStreakEntity;
import com.bparvej.findly.models.LevelProgressEntity;
import com.bparvej.findly.models.PlayerProgressEntity;

import java.util.List;

@Dao
public interface ProgressDao {

    // Player Progress
    @Query("SELECT * FROM player_progress WHERE playerId = 1 LIMIT 1")
    PlayerProgressEntity getPlayerProgress();

    @Insert(onConflict = OnConflictStrategy.REPLACE)
    void insertOrUpdatePlayerProgress(PlayerProgressEntity playerProgress);

    // Level Progress
    @Query("SELECT * FROM level_progress WHERE levelId = :levelId LIMIT 1")
    LevelProgressEntity getLevelProgress(int levelId);

    @Query("SELECT * FROM level_progress")
    List<LevelProgressEntity> getAllLevelProgress();

    @Insert(onConflict = OnConflictStrategy.REPLACE)
    void insertOrUpdateLevelProgress(LevelProgressEntity levelProgress);

    // Daily Challenge Progress
    @Query("SELECT * FROM daily_challenge_progress WHERE dateKey = :dateKey LIMIT 1")
    DailyChallengeEntity getDailyChallengeProgress(String dateKey);

    @Insert(onConflict = OnConflictStrategy.REPLACE)
    void insertOrUpdateDailyChallenge(DailyChallengeEntity dailyChallenge);

    // Daily Streak Progress
    @Query("SELECT * FROM daily_streak WHERE id = 1 LIMIT 1")
    DailyStreakEntity getDailyStreak();

    @Insert(onConflict = OnConflictStrategy.REPLACE)
    void insertOrUpdateDailyStreak(DailyStreakEntity streak);
}
