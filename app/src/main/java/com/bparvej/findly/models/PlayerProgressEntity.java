package com.bparvej.findly.models;

import androidx.room.Entity;
import androidx.room.PrimaryKey;

@Entity(tableName = "player_progress")
public class PlayerProgressEntity {
    @PrimaryKey
    public int playerId = 1;
    public int coins;
    public int totalStars;
    public int highestUnlockedLevel;

    public PlayerProgressEntity() {
        this.playerId = 1;
        this.coins = 200;
        this.totalStars = 0;
        this.highestUnlockedLevel = 1;
    }
}
