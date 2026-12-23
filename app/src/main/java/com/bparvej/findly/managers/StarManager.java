package com.bparvej.findly.managers;

public class StarManager {

    public static int calculateStars(int mistakes, int hintsUsed) {
        if (mistakes >= 3) {
            return 0; // Game Over
        }

        int baseStars;
        if (mistakes == 0) {
            baseStars = 3;
        } else if (mistakes == 1) {
            baseStars = 2;
        } else {
            baseStars = 1;
        }

        // Cap at 2 stars if hints were used
        if (hintsUsed > 0 && baseStars > 2) {
            baseStars = 2;
        }

        return baseStars;
    }

    public static int getBestStars(int currentBest, int newEarnedStars) {
        return Math.max(currentBest, newEarnedStars);
    }
}
