package com.bparvej.findly.models;

import androidx.room.Entity;
import androidx.room.PrimaryKey;

@Entity(tableName = "daily_streak")
public class DailyStreakEntity {
    @PrimaryKey
    public int id = 1;
    public int currentStreak;
    public String lastCompletedDateKey;
    public String claimedMilestonesCsv;

    public DailyStreakEntity() {
        this.id = 1;
        this.currentStreak = 0;
        this.lastCompletedDateKey = "";
        this.claimedMilestonesCsv = "";
    }
}
