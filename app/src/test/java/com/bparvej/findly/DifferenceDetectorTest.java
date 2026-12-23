package com.bparvej.findly;

import com.bparvej.findly.game.DifferenceDetector;
import com.bparvej.findly.models.Difference;

import org.junit.Test;

import java.util.ArrayList;
import java.util.List;

import static org.junit.Assert.*;

public class DifferenceDetectorTest {

    @Test
    public void testFindMatchSuccessful() {
        List<Difference> diffs = new ArrayList<>();
        diffs.add(new Difference(1, 0.25f, 0.30f, 0.05f));
        diffs.add(new Difference(2, 0.65f, 0.45f, 0.05f));

        Difference match = DifferenceDetector.findMatch(0.24f, 0.29f, diffs);
        assertNotNull(match);
        assertEquals(1, match.id);
    }

    @Test
    public void testFindMatchMiss() {
        List<Difference> diffs = new ArrayList<>();
        diffs.add(new Difference(1, 0.25f, 0.30f, 0.05f));

        Difference match = DifferenceDetector.findMatch(0.90f, 0.90f, diffs);
        assertNull(match);
    }

    @Test
    public void testIgnoreDiscoveredDifference() {
        List<Difference> diffs = new ArrayList<>();
        Difference d1 = new Difference(1, 0.25f, 0.30f, 0.05f);
        d1.discovered = true;
        diffs.add(d1);

        Difference match = DifferenceDetector.findMatch(0.25f, 0.30f, diffs);
        assertNull(match);
    }
}
