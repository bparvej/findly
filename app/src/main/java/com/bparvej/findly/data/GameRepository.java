package com.bparvej.findly.data;

import android.content.Context;
import android.os.Handler;
import android.os.Looper;

import com.bparvej.findly.models.DailyChallengeEntity;
import com.bparvej.findly.models.DailyStreakEntity;
import com.bparvej.findly.models.LevelProgressEntity;
import com.bparvej.findly.models.PlayerProgressEntity;

import java.util.List;
import java.util.concurrent.ExecutorService;
import java.util.concurrent.Executors;

public class GameRepository {

    private final ProgressDao dao;
    private final ExecutorService executor;
    private final Handler mainHandler;

    public interface Callback<T> {
        void onResult(T result);
    }

    public GameRepository(Context context) {
        AppDatabase db = AppDatabase.getInstance(context);
        this.dao = db.progressDao();
        this.executor = Executors.newSingleThreadExecutor();
        this.mainHandler = new Handler(Looper.getMainLooper());
    }

    public void getPlayerProgress(Callback<PlayerProgressEntity> callback) {
        executor.execute(() -> {
            PlayerProgressEntity progress = dao.getPlayerProgress();
            if (progress == null) {
                progress = new PlayerProgressEntity();
                dao.insertOrUpdatePlayerProgress(progress);
            }
            PlayerProgressEntity finalProgress = progress;
            mainHandler.post(() -> callback.onResult(finalProgress));
        });
    }

    public PlayerProgressEntity getPlayerProgressSync() {
        PlayerProgressEntity progress = dao.getPlayerProgress();
        if (progress == null) {
            progress = new PlayerProgressEntity();
            dao.insertOrUpdatePlayerProgress(progress);
        }
        return progress;
    }

    public void savePlayerProgress(PlayerProgressEntity progress, Runnable onDone) {
        executor.execute(() -> {
            dao.insertOrUpdatePlayerProgress(progress);
            if (onDone != null) {
                mainHandler.post(onDone);
            }
        });
    }

    public void getLevelProgress(int levelId, Callback<LevelProgressEntity> callback) {
        executor.execute(() -> {
            LevelProgressEntity levelProgress = dao.getLevelProgress(levelId);
            mainHandler.post(() -> callback.onResult(levelProgress));
        });
    }

    public LevelProgressEntity getLevelProgressSync(int levelId) {
        return dao.getLevelProgress(levelId);
    }

    public void getAllLevelProgress(Callback<List<LevelProgressEntity>> callback) {
        executor.execute(() -> {
            List<LevelProgressEntity> list = dao.getAllLevelProgress();
            mainHandler.post(() -> callback.onResult(list));
        });
    }

    public List<LevelProgressEntity> getAllLevelProgressSync() {
        return dao.getAllLevelProgress();
    }

    public void saveLevelProgress(LevelProgressEntity levelProgress, Runnable onDone) {
        executor.execute(() -> {
            dao.insertOrUpdateLevelProgress(levelProgress);
            if (onDone != null) {
                mainHandler.post(onDone);
            }
        });
    }

    public void getDailyChallenge(String dateKey, Callback<DailyChallengeEntity> callback) {
        executor.execute(() -> {
            DailyChallengeEntity challenge = dao.getDailyChallengeProgress(dateKey);
            mainHandler.post(() -> callback.onResult(challenge));
        });
    }

    public void saveDailyChallenge(DailyChallengeEntity challenge, Runnable onDone) {
        executor.execute(() -> {
            dao.insertOrUpdateDailyChallenge(challenge);
            if (onDone != null) {
                mainHandler.post(onDone);
            }
        });
    }

    public void getDailyStreak(Callback<DailyStreakEntity> callback) {
        executor.execute(() -> {
            DailyStreakEntity streak = dao.getDailyStreak();
            if (streak == null) {
                streak = new DailyStreakEntity();
                dao.insertOrUpdateDailyStreak(streak);
            }
            DailyStreakEntity finalStreak = streak;
            mainHandler.post(() -> callback.onResult(finalStreak));
        });
    }

    public void saveDailyStreak(DailyStreakEntity streak, Runnable onDone) {
        executor.execute(() -> {
            dao.insertOrUpdateDailyStreak(streak);
            if (onDone != null) {
                mainHandler.post(onDone);
            }
        });
    }
}
