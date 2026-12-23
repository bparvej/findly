package com.bparvej.findly;

import com.bparvej.findly.managers.DailyChallengeManager;
import com.bparvej.findly.models.DailyStreakEntity;

import org.junit.Test;

import static org.junit.Assert.*;

public class DailyChallengeManagerTest {

    @Test
    public void testDeterministicChallengeId() {
        int id1 = DailyChallengeManager.getChallengeIdForDate("2026-04-10");
        int id2 = DailyChallengeManager.getChallengeIdForDate("2026-04-10");

        assertEquals(id1, id2);
        assertTrue(id1 >= 1 && id1 <= 30);
    }

    @Test
    public void testStreakIncrementConsecutiveDays() {
        DailyStreakEntity streak = new DailyStreakEntity();
        streak.currentStreak = 2;
        streak.lastCompletedDateKey = "2026-04-09";

        int newStreak = DailyChallengeManager.calculateNewStreak(streak, "2026-04-10");
        assertEquals(3, newStreak);
    }

    @Test
    public void testStreakResetOnMissedDay() {
        DailyStreakEntity streak = new DailyStreakEntity();
        streak.currentStreak = 5;
        streak.lastCompletedDateKey = "2026-04-01";

        int newStreak = DailyChallengeManager.calculateNewStreak(streak, "2026-04-10");
        assertEquals(1, newStreak);
    }

    @Test
    public void testMilestoneBonusClaim() {
        DailyStreakEntity streak = new DailyStreakEntity();
        streak.currentStreak = 0;
        streak.claimedMilestonesCsv = "";

        int bonus1 = DailyChallengeManager.checkAndClaimMilestoneBonus(streak, 1);
        assertEquals(25, bonus1);

        int bonus1Again = DailyChallengeManager.checkAndClaimMilestoneBonus(streak, 1);
        assertEquals(0, bonus1Again); // Already claimed
    }
}
