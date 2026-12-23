package com.bparvej.findly.activities;

import android.graphics.Bitmap;
import android.os.Bundle;
import android.view.LayoutInflater;
import android.view.View;
import android.widget.TextView;
import android.widget.Toast;

import androidx.annotation.NonNull;
import androidx.appcompat.app.AlertDialog;
import androidx.appcompat.app.AppCompatActivity;

import com.bparvej.findly.R;
import com.bparvej.findly.data.GameRepository;
import com.bparvej.findly.game.GameEngine;
import com.bparvej.findly.game.GameState;
import com.bparvej.findly.game.GameView;
import com.bparvej.findly.managers.CoinManager;
import com.bparvej.findly.managers.DailyChallengeManager;
import com.bparvej.findly.managers.LevelManager;
import com.bparvej.findly.managers.SoundManager;
import com.bparvej.findly.models.DailyChallengeEntity;
import com.bparvej.findly.models.DailyStreakEntity;
import com.bparvej.findly.models.Difference;
import com.bparvej.findly.models.LevelConfig;
import com.bparvej.findly.models.PlayerProgressEntity;
import com.bparvej.findly.utils.BitmapUtils;
import com.bparvej.findly.utils.DateUtils;

public class DailyChallengeActivity extends AppCompatActivity implements GameEngine.GameEventListener {

    private String todayDateKey;
    private int challengeId;

    private LevelConfig levelConfig;
    private GameEngine gameEngine;
    private GameView gameView;

    private TextView tvDailyTitle;
    private TextView tvDailyStreak;
    private TextView tvFoundCount;
    private TextView tvCoins;

    private Bitmap originalBitmap;
    private Bitmap modifiedBitmap;

    private GameRepository repository;
    private SoundManager soundManager;
    private PlayerProgressEntity playerProgress;
    private DailyChallengeEntity challengeEntity;
    private DailyStreakEntity streakEntity;

    private AlertDialog activeDialog;

    @Override
    protected void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        setContentView(R.layout.activity_daily_challenge);

        todayDateKey = DateUtils.getTodayDateKey();
        challengeId = DailyChallengeManager.getChallengeIdForDate(todayDateKey);

        repository = new GameRepository(this);
        soundManager = SoundManager.getInstance(this);

        tvDailyTitle = findViewById(R.id.tv_daily_title);
        tvDailyStreak = findViewById(R.id.tv_daily_streak);
        tvFoundCount = findViewById(R.id.tv_daily_found_count);
        tvCoins = findViewById(R.id.tv_daily_coins);
        gameView = findViewById(R.id.daily_game_view);

        findViewById(R.id.btn_daily_back).setOnClickListener(v -> finish());
        findViewById(R.id.btn_daily_hint).setOnClickListener(v -> handleHintClick());

        LevelManager levelManager = new LevelManager(this);
        levelConfig = levelManager.loadDailyChallengeLevel(challengeId);

        tvDailyTitle.setText("Daily Challenge - " + todayDateKey);

        originalBitmap = BitmapUtils.loadLevelBitmap(this, levelConfig.imageLeft, false, levelConfig);
        modifiedBitmap = BitmapUtils.loadLevelBitmap(this, levelConfig.imageRight, true, levelConfig);

        gameEngine = new GameEngine();
        gameEngine.initLevel(levelConfig, this);
        gameView.setupGame(originalBitmap, modifiedBitmap, levelConfig, gameEngine);

        if (savedInstanceState != null) {
            GameState savedState = (GameState) savedInstanceState.getSerializable("game_state");
            if (savedState != null) {
                gameEngine.restoreState(savedState);
            }
        }

        updateUIStatus();
        loadDailyData();
    }

    private void loadDailyData() {
        repository.getPlayerProgress(progress -> {
            if (progress != null) {
                this.playerProgress = progress;
                tvCoins.setText(String.valueOf(playerProgress.coins));
            }
        });

        repository.getDailyChallenge(todayDateKey, dc -> {
            this.challengeEntity = dc;
        });

        repository.getDailyStreak(streak -> {
            this.streakEntity = streak;
            int streakCount = streak != null ? streak.currentStreak : 0;
            tvDailyStreak.setText("Streak: " + streakCount + " Days");
        });
    }

    private void updateUIStatus() {
        if (gameEngine != null && levelConfig != null) {
            tvFoundCount.setText("Found: " + gameEngine.getFoundCount() + " / " + levelConfig.differenceCount);
        }
    }

    private void handleHintClick() {
        if (playerProgress == null) return;

        if (!CoinManager.canAffordHint(playerProgress)) {
            Toast.makeText(this, R.string.insufficient_coins, Toast.LENGTH_SHORT).show();
            return;
        }

        if (gameEngine.useHint() != null) {
            CoinManager.deductHintCoins(playerProgress);
            tvCoins.setText(String.valueOf(playerProgress.coins));
            repository.savePlayerProgress(playerProgress, null);
            Toast.makeText(this, R.string.hint_used, Toast.LENGTH_SHORT).show();
        }
    }

    @Override
    public void onDifferenceFound(Difference difference, int remainingCount) {
        soundManager.playCorrectSound();
        updateUIStatus();
    }

    @Override
    public void onMistake(int mistakesCount, float touchNormX, float touchNormY) {
        soundManager.playWrongSound();
        gameView.showWrongTap(touchNormX, touchNormY);
        updateUIStatus();
    }

    @Override
    public void onGameOver() {
        soundManager.playGameOverSound();
        showGameOverDialog();
    }

    @Override
    public void onLevelCompleted(int starsEarned, int totalFound) {
        soundManager.playLevelCompleteSound();

        boolean firstTimeToday = challengeEntity == null || !challengeEntity.rewardClaimed;

        int bonusCoins = 0;
        int newStreak = 1;

        if (firstTimeToday) {
            // 1. Award 100 coins + 1 bonus star
            if (playerProgress != null) {
                CoinManager.addCoins(playerProgress, CoinManager.DAILY_CHALLENGE_REWARD);
                playerProgress.totalStars += 1;
            }

            // 2. Update Streak
            newStreak = DailyChallengeManager.calculateNewStreak(streakEntity, todayDateKey);
            if (streakEntity == null) streakEntity = new DailyStreakEntity();
            streakEntity.currentStreak = newStreak;
            streakEntity.lastCompletedDateKey = todayDateKey;

            // 3. Milestone bonus
            bonusCoins = DailyChallengeManager.checkAndClaimMilestoneBonus(streakEntity, newStreak);
            if (bonusCoins > 0 && playerProgress != null) {
                CoinManager.addCoins(playerProgress, bonusCoins);
            }

            repository.savePlayerProgress(playerProgress, null);
            repository.saveDailyStreak(streakEntity, null);

            DailyChallengeEntity dc = new DailyChallengeEntity(todayDateKey, challengeId, true, true);
            repository.saveDailyChallenge(dc, null);
        }

        showDailyCompleteDialog(firstTimeToday ? CoinManager.DAILY_CHALLENGE_REWARD : 0, bonusCoins, newStreak);
    }

    @Override
    public void onHintRevealed(Difference difference) {
        soundManager.playHintSound();
        gameView.invalidate();
    }

    private void showGameOverDialog() {
        dismissActiveDialog();

        View view = LayoutInflater.from(this).inflate(R.layout.dialog_game_over, null);
        AlertDialog dialog = new AlertDialog.Builder(this)
                .setView(view)
                .setCancelable(false)
                .create();

        view.findViewById(R.id.btn_game_over_retry).setOnClickListener(v -> {
            dialog.dismiss();
            recreate();
        });
        view.findViewById(R.id.btn_game_over_levels).setOnClickListener(v -> {
            dialog.dismiss();
            finish();
        });

        activeDialog = dialog;
        dialog.show();
    }

    private void showDailyCompleteDialog(int rewardCoins, int bonusCoins, int streak) {
        dismissActiveDialog();

        View view = LayoutInflater.from(this).inflate(R.layout.dialog_level_complete, null);
        AlertDialog dialog = new AlertDialog.Builder(this)
                .setView(view)
                .setCancelable(false)
                .create();

        TextView tvStars = view.findViewById(R.id.tv_complete_stars);
        TextView tvReward = view.findViewById(R.id.tv_complete_reward);

        tvStars.setText("★ BONUS STAR!");

        if (rewardCoins > 0) {
            String text = "+" + rewardCoins + " Daily Coins! Streak: " + streak + " Days!";
            if (bonusCoins > 0) {
                text += "\nMilestone Bonus: +" + bonusCoins + " Coins!";
            }
            tvReward.setText(text);
        } else {
            tvReward.setText("Already Completed Today!");
        }

        view.findViewById(R.id.btn_complete_next).setVisibility(View.GONE);
        TextView btnMenu = view.findViewById(R.id.btn_complete_menu);
        btnMenu.setText("Done");
        btnMenu.setOnClickListener(v -> {
            dialog.dismiss();
            finish();
        });

        activeDialog = dialog;
        dialog.show();
    }

    private void dismissActiveDialog() {
        if (activeDialog != null && activeDialog.isShowing()) {
            activeDialog.dismiss();
            activeDialog = null;
        }
    }

    @Override
    protected void onSaveInstanceState(@NonNull Bundle outState) {
        super.onSaveInstanceState(outState);
        if (gameEngine != null) {
            outState.putSerializable("game_state", gameEngine.saveState());
        }
    }

    @Override
    protected void onDestroy() {
        super.onDestroy();
        dismissActiveDialog();
        BitmapUtils.recycleBitmap(originalBitmap);
        BitmapUtils.recycleBitmap(modifiedBitmap);
    }
}
