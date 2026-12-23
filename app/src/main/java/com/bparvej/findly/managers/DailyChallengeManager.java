package com.bparvej.findly.managers;

import com.bparvej.findly.models.DailyStreakEntity;
import com.bparvej.findly.utils.DateUtils;

import java.util.Arrays;
import java.util.HashSet;
import java.util.Set;

public class DailyChallengeManager {

    public static final int TOTAL_DAILY_CHALLENGES = 30;

    public static int getChallengeIdForDate(String dateKey) {
        if (dateKey == null || dateKey.isEmpty()) {
            dateKey = DateUtils.getTodayDateKey();
        }
        int hash = Math.abs(dateKey.hashCode());
        return (hash % TOTAL_DAILY_CHALLENGES) + 1;
    }

    public static int calculateNewStreak(DailyStreakEntity streak, String todayDateKey) {
        if (streak == null) {
            return 1;
        }

        if (todayDateKey.equals(streak.lastCompletedDateKey)) {
            return streak.currentStreak; // Already completed today
        }

        long daysDiff = DateUtils.getDayDifference(streak.lastCompletedDateKey, todayDateKey);

        if (daysDiff == 1) {
            return streak.currentStreak + 1; // Consecutive day!
        } else {
            return 1; // Streak reset to 1
        }
    }

    public static int checkAndClaimMilestoneBonus(DailyStreakEntity streak, int currentStreak) {
        if (streak == null) return 0;

        Set<String> claimed = new HashSet<>();
        if (streak.claimedMilestonesCsv != null && !streak.claimedMilestonesCsv.isEmpty()) {
            claimed.addAll(Arrays.asList(streak.claimedMilestonesCsv.split(",")));
        }

        int bonus = 0;
        String milestoneKey = "";

        if (currentStreak >= 30 && !claimed.contains("30")) {
            bonus = 500;
            milestoneKey = "30";
        } else if (currentStreak >= 7 && !claimed.contains("7")) {
            bonus = 150;
            milestoneKey = "7";
        } else if (currentStreak >= 3 && !claimed.contains("3")) {
            bonus = 50;
            milestoneKey = "3";
        } else if (currentStreak >= 1 && !claimed.contains("1")) {
            bonus = 25;
            milestoneKey = "1";
        }

        if (bonus > 0 && !milestoneKey.isEmpty()) {
            claimed.add(milestoneKey);
            StringBuilder sb = new StringBuilder();
            for (String s : claimed) {
                if (sb.length() > 0) sb.append(",");
                sb.append(s);
            }
            streak.claimedMilestonesCsv = sb.toString();
        }

        return bonus;
    }
}
