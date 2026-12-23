package com.bparvej.findly.game;

import java.io.Serializable;

public class GameState implements Serializable {
    public int levelId;
    public int mistakesCount;
    public int hintsUsedCount;
    public int foundCount;
    public boolean isGameOver;
    public boolean isLevelCompleted;
    public boolean[] discoveredFlags;

    public GameState() {}

    public GameState(int levelId, int mistakesCount, int hintsUsedCount, int foundCount,
                     boolean isGameOver, boolean isLevelCompleted, boolean[] discoveredFlags) {
        this.levelId = levelId;
        this.mistakesCount = mistakesCount;
        this.hintsUsedCount = hintsUsedCount;
        this.foundCount = foundCount;
        this.isGameOver = isGameOver;
        this.isLevelCompleted = isLevelCompleted;
        this.discoveredFlags = discoveredFlags;
    }
}
