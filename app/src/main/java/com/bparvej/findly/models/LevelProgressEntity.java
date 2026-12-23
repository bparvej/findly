package com.bparvej.findly.models;

import androidx.room.Entity;
import androidx.room.PrimaryKey;

@Entity(tableName = "level_progress")
public class LevelProgressEntity {
    @PrimaryKey
    public int levelId;
    public boolean completed;
    public int bestStars;
    public int bestMistakes;
    public int hintsUsed;

    public LevelProgressEntity() {}

    @androidx.room.Ignore
    public LevelProgressEntity(int levelId, boolean completed, int bestStars, int bestMistakes, int hintsUsed) {
        this.levelId = levelId;
        this.completed = completed;
        this.bestStars = bestStars;
        this.bestMistakes = bestMistakes;
        this.hintsUsed = hintsUsed;
    }
}
