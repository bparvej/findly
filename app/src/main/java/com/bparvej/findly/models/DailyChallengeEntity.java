package com.bparvej.findly.models;

import androidx.annotation.NonNull;
import androidx.room.Entity;
import androidx.room.PrimaryKey;

@Entity(tableName = "daily_challenge_progress")
public class DailyChallengeEntity {
    @PrimaryKey
    @NonNull
    public String dateKey;
    public int challengeId;
    public boolean completed;
    public boolean rewardClaimed;

    public DailyChallengeEntity(@NonNull String dateKey, int challengeId, boolean completed, boolean rewardClaimed) {
        this.dateKey = dateKey;
        this.challengeId = challengeId;
        this.completed = completed;
        this.rewardClaimed = rewardClaimed;
    }
}
