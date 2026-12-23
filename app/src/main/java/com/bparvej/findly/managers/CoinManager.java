package com.bparvej.findly.managers;

import com.bparvej.findly.models.PlayerProgressEntity;

public class CoinManager {

    public static final int HINT_COST = 50;
    public static final int NORMAL_LEVEL_REWARD = 50;
    public static final int DAILY_CHALLENGE_REWARD = 100;

    public static synchronized boolean canAffordHint(PlayerProgressEntity playerProgress) {
        return playerProgress != null && playerProgress.coins >= HINT_COST;
    }

    public static synchronized boolean deductHintCoins(PlayerProgressEntity playerProgress) {
        if (canAffordHint(playerProgress)) {
            playerProgress.coins -= HINT_COST;
            return true;
        }
        return false;
    }

    public static synchronized void addCoins(PlayerProgressEntity playerProgress, int amount) {
        if (playerProgress != null && amount > 0) {
            playerProgress.coins += amount;
        }
    }
}
