package com.bparvej.findly.game;

import com.bparvej.findly.managers.StarManager;
import com.bparvej.findly.models.Difference;
import com.bparvej.findly.models.LevelConfig;

public class GameEngine {

    public interface GameEventListener {
        void onDifferenceFound(Difference difference, int remainingCount);
        void onMistake(int mistakesCount, float touchNormX, float touchNormY);
        void onGameOver();
        void onLevelCompleted(int starsEarned, int totalFound);
        void onHintRevealed(Difference difference);
    }

    private LevelConfig levelConfig;
    private GameEventListener listener;

    private int mistakesCount = 0;
    private int hintsUsedCount = 0;
    private int foundCount = 0;
    private boolean isGameOver = false;
    private boolean isLevelCompleted = false;

    public GameEngine() {}

    public void initLevel(LevelConfig levelConfig, GameEventListener listener) {
        this.levelConfig = levelConfig;
        this.listener = listener;
        this.mistakesCount = 0;
        this.hintsUsedCount = 0;
        this.foundCount = 0;
        this.isGameOver = false;
        this.isLevelCompleted = false;

        if (levelConfig != null && levelConfig.differences != null) {
            for (Difference d : levelConfig.differences) {
                d.discovered = false;
                d.highlighted = false;
            }
        }
    }

    public boolean handleTouch(float normX, float normY) {
        if (isGameOver || isLevelCompleted || levelConfig == null) {
            return false;
        }

        Difference match = DifferenceDetector.findMatch(normX, normY, levelConfig.differences);

        if (match != null) {
            match.discovered = true;
            match.highlighted = false;
            foundCount++;
            int remaining = levelConfig.differenceCount - foundCount;

            if (listener != null) {
                listener.onDifferenceFound(match, remaining);
            }

            if (foundCount >= levelConfig.differenceCount) {
                isLevelCompleted = true;
                int stars = StarManager.calculateStars(mistakesCount, hintsUsedCount);
                if (listener != null) {
                    listener.onLevelCompleted(stars, foundCount);
                }
            }
            return true;
        } else {
            mistakesCount++;
            if (listener != null) {
                listener.onMistake(mistakesCount, normX, normY);
            }

            if (mistakesCount >= 3) {
                isGameOver = true;
                if (listener != null) {
                    listener.onGameOver();
                }
            }
            return false;
        }
    }

    public Difference useHint() {
        if (isGameOver || isLevelCompleted || levelConfig == null || levelConfig.differences == null) {
            return null;
        }

        for (Difference diff : levelConfig.differences) {
            if (!diff.discovered) {
                diff.highlighted = true;
                hintsUsedCount++;
                if (listener != null) {
                    listener.onHintRevealed(diff);
                }
                return diff;
            }
        }
        return null;
    }

    public GameState saveState() {
        if (levelConfig == null || levelConfig.differences == null) {
            return new GameState(1, mistakesCount, hintsUsedCount, foundCount, isGameOver, isLevelCompleted, new boolean[0]);
        }
        boolean[] flags = new boolean[levelConfig.differences.size()];
        for (int i = 0; i < levelConfig.differences.size(); i++) {
            flags[i] = levelConfig.differences.get(i).discovered;
        }
        return new GameState(levelConfig.levelId, mistakesCount, hintsUsedCount, foundCount, isGameOver, isLevelCompleted, flags);
    }

    public void restoreState(GameState state) {
        if (state == null || levelConfig == null || levelConfig.differences == null) {
            return;
        }
        this.mistakesCount = state.mistakesCount;
        this.hintsUsedCount = state.hintsUsedCount;
        this.foundCount = state.foundCount;
        this.isGameOver = state.isGameOver;
        this.isLevelCompleted = state.isLevelCompleted;

        if (state.discoveredFlags != null) {
            for (int i = 0; i < Math.min(state.discoveredFlags.length, levelConfig.differences.size()); i++) {
                levelConfig.differences.get(i).discovered = state.discoveredFlags[i];
            }
        }
    }

    public int getMistakesCount() {
        return mistakesCount;
    }

    public int getFoundCount() {
        return foundCount;
    }

    public int getHintsUsedCount() {
        return hintsUsedCount;
    }

    public boolean isGameOver() {
        return isGameOver;
    }

    public boolean isLevelCompleted() {
        return isLevelCompleted;
    }

    public LevelConfig getLevelConfig() {
        return levelConfig;
    }
}
