package com.bparvej.findly;

import com.bparvej.findly.managers.StarManager;

import org.junit.Test;

import static org.junit.Assert.*;

public class StarManagerTest {

    @Test
    public void testPerfectStars() {
        int stars = StarManager.calculateStars(0, 0);
        assertEquals(3, stars);
    }

    @Test
    public void testOneMistakeStars() {
        int stars = StarManager.calculateStars(1, 0);
        assertEquals(2, stars);
    }

    @Test
    public void testTwoMistakesStars() {
        int stars = StarManager.calculateStars(2, 0);
        assertEquals(1, stars);
    }

    @Test
    public void testHintsUsedCapsStarsAtTwo() {
        int stars = StarManager.calculateStars(0, 1);
        assertEquals(2, stars);
    }

    @Test
    public void testGameOverZeroStars() {
        int stars = StarManager.calculateStars(3, 0);
        assertEquals(0, stars);
    }

    @Test
    public void testGetBestStars() {
        assertEquals(3, StarManager.getBestStars(2, 3));
        assertEquals(3, StarManager.getBestStars(3, 1));
    }
}
