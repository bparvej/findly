package com.bparvej.findly.activities;

import android.content.Intent;
import android.graphics.Bitmap;
import android.os.Bundle;
import android.view.LayoutInflater;
import android.view.View;
import android.widget.ImageView;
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
import com.bparvej.findly.managers.LevelManager;
import com.bparvej.findly.managers.SoundManager;
import com.bparvej.findly.managers.StarManager;
import com.bparvej.findly.models.Difference;
import com.bparvej.findly.models.LevelConfig;
import com.bparvej.findly.models.LevelProgressEntity;
import com.bparvej.findly.models.PlayerProgressEntity;
import com.bparvej.findly.utils.BitmapUtils;

public class GameplayActivity extends AppCompatActivity implements GameEngine.GameEventListener {

    private int levelId = 1;
    private LevelConfig levelConfig;
    private GameEngine gameEngine;
    private GameView gameView;

    private TextView tvLevelTitle;
    private TextView tvWorldTitle;
    private TextView tvCoins;

    private ImageView[] slotViews;
    private ImageView[] heartViews;

    private Bitmap originalBitmap;
    private Bitmap modifiedBitmap;

    private GameRepository repository;
    private SoundManager soundManager;
    private PlayerProgressEntity playerProgress;
    private LevelProgressEntity levelProgress;

    private AlertDialog activeDialog;

    @Override
    protected void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        setContentView(R.layout.activity_gameplay);

        levelId = getIntent().getIntExtra("level_id", 1);

        repository = new GameRepository(this);
        soundManager = SoundManager.getInstance(this);

        tvLevelTitle = findViewById(R.id.tv_game_level_title);
        tvWorldTitle = findViewById(R.id.tv_game_world_title);
        tvCoins = findViewById(R.id.tv_game_coins);
        gameView = findViewById(R.id.game_view);

        slotViews = new ImageView[]{
                findViewById(R.id.iv_slot_1),
                findViewById(R.id.iv_slot_2),
                findViewById(R.id.iv_slot_3),
                findViewById(R.id.iv_slot_4),
                findViewById(R.id.iv_slot_5)
        };

        heartViews = new ImageView[]{
                findViewById(R.id.iv_heart_1),
                findViewById(R.id.iv_heart_2),
                findViewById(R.id.iv_heart_3)
        };

        findViewById(R.id.btn_game_pause).setOnClickListener(v -> showPauseDialog());
        findViewById(R.id.btn_game_hint).setOnClickListener(v -> handleHintClick());

        LevelManager levelManager = new LevelManager(this);
        levelConfig = levelManager.loadLevel(levelId);

        tvLevelTitle.setText("Level " + levelId);
        tvWorldTitle.setText(levelConfig != null ? levelConfig.title : "");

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
        loadProgressData();
    }

    private void loadProgressData() {
        repository.getPlayerProgress(progress -> {
            if (progress != null) {
                this.playerProgress = progress;
                tvCoins.setText(String.valueOf(playerProgress.coins));
            }
        });

        repository.getLevelProgress(levelId, lp -> {
            this.levelProgress = lp;
        });
    }

    private void updateUIStatus() {
        if (gameEngine == null || levelConfig == null) return;

        int found = gameEngine.getFoundCount();
        int mistakes = gameEngine.getMistakesCount();
        int remainingLives = Math.max(0, 3 - mistakes);

        // Update 5 Difference Slots
        if (slotViews != null) {
            for (int i = 0; i < slotViews.length; i++) {
                ImageView slot = slotViews[i];
                if (slot == null) continue;
                if (i < found) {
                    if (slot.getTag() == null || !slot.getTag().equals("discovered")) {
                        slot.setTag("discovered");
                        slot.setBackgroundResource(R.drawable.slot_discovered);
                        slot.setImageResource(R.drawable.ic_check);
                        slot.animate().scaleX(1.2f).scaleY(1.2f).setDuration(150).withEndAction(() -> {
                            slot.animate().scaleX(1.0f).scaleY(1.0f).setDuration(150).start();
                        }).start();
                    }
                } else {
                    slot.setTag("undiscovered");
                    slot.setBackgroundResource(R.drawable.slot_undiscovered);
                    slot.setImageResource(R.drawable.ic_question);
                }
            }
        }

        // Update 3 Heart Lives
        if (heartViews != null) {
            for (int i = 0; i < heartViews.length; i++) {
                ImageView heart = heartViews[i];
                if (heart == null) continue;
                if (i < remainingLives) {
                    heart.setImageResource(R.drawable.ic_heart);
                } else {
                    if (heart.getTag() == null || !heart.getTag().equals("lost")) {
                        heart.setTag("lost");
                        heart.animate().scaleX(0.7f).scaleY(0.7f).alpha(0.5f).setDuration(200).withEndAction(() -> {
                            heart.setImageResource(R.drawable.ic_heart_empty);
                            heart.setAlpha(1.0f);
                            heart.setScaleX(1.0f);
                            heart.setScaleY(1.0f);
                        }).start();
                    }
                }
            }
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

        boolean firstTimeCompletion = levelProgress == null || !levelProgress.completed;

        if (firstTimeCompletion && playerProgress != null) {
            CoinManager.addCoins(playerProgress, CoinManager.NORMAL_LEVEL_REWARD);
            playerProgress.totalStars += starsEarned;
            if (levelId >= playerProgress.highestUnlockedLevel) {
                playerProgress.highestUnlockedLevel = levelId + 1;
            }
            repository.savePlayerProgress(playerProgress, null);
        } else if (levelProgress != null && playerProgress != null) {
            int prevStars = levelProgress.bestStars;
            if (starsEarned > prevStars) {
                playerProgress.totalStars += (starsEarned - prevStars);
                repository.savePlayerProgress(playerProgress, null);
            }
        }

        int newBestStars = levelProgress != null ? StarManager.getBestStars(levelProgress.bestStars, starsEarned) : starsEarned;
        LevelProgressEntity updatedLp = new LevelProgressEntity(
                levelId,
                true,
                newBestStars,
                gameEngine.getMistakesCount(),
                gameEngine.getHintsUsedCount()
        );
        repository.saveLevelProgress(updatedLp, null);

        showLevelCompleteDialog(starsEarned, firstTimeCompletion ? CoinManager.NORMAL_LEVEL_REWARD : 0);
    }

    @Override
    public void onHintRevealed(Difference difference) {
        soundManager.playHintSound();
        gameView.invalidate();
    }

    private void showPauseDialog() {
        dismissActiveDialog();

        View view = LayoutInflater.from(this).inflate(R.layout.dialog_pause, null);
        AlertDialog dialog = new AlertDialog.Builder(this)
                .setView(view)
                .setCancelable(false)
                .create();

        view.findViewById(R.id.btn_dialog_resume).setOnClickListener(v -> dialog.dismiss());
        view.findViewById(R.id.btn_dialog_restart).setOnClickListener(v -> {
            dialog.dismiss();
            recreate();
        });
        view.findViewById(R.id.btn_dialog_levels).setOnClickListener(v -> {
            dialog.dismiss();
            finish();
        });

        activeDialog = dialog;
        dialog.show();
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

    private void showLevelCompleteDialog(int stars, int coinsAwarded) {
        dismissActiveDialog();

        View view = LayoutInflater.from(this).inflate(R.layout.dialog_level_complete, null);
        AlertDialog dialog = new AlertDialog.Builder(this)
                .setView(view)
                .setCancelable(false)
                .create();

        TextView tvStars = view.findViewById(R.id.tv_complete_stars);
        TextView tvReward = view.findViewById(R.id.tv_complete_reward);

        StringBuilder starText = new StringBuilder();
        for (int i = 0; i < 3; i++) {
            if (i < stars) starText.append("★");
            else starText.append("☆");
        }
        tvStars.setText(starText.toString());

        if (coinsAwarded > 0) {
            tvReward.setText("+" + coinsAwarded + " Coins!");
        } else {
            tvReward.setText("Replayed Completed Level");
        }

        view.findViewById(R.id.btn_complete_next).setOnClickListener(v -> {
            dialog.dismiss();
            if (levelId < 100) {
                Intent intent = new Intent(this, GameplayActivity.class);
                intent.putExtra("level_id", levelId + 1);
                startActivity(intent);
            }
            finish();
        });

        view.findViewById(R.id.btn_complete_menu).setOnClickListener(v -> {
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
