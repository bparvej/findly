package com.bparvej.findly.game;

import com.bparvej.findly.models.Difference;

import java.util.List;

public class DifferenceDetector {

    // Minimum normalized radius for touch tolerance to ensure comfortable touch gameplay
    private static final float MIN_TOUCH_TOLERANCE_RADIUS = 0.065f;

    public static Difference findMatch(float normTouchX, float normTouchY, List<Difference> differences) {
        if (differences == null) {
            return null;
        }

        Difference closestMatch = null;
        double minDistance = Double.MAX_VALUE;

        for (Difference diff : differences) {
            if (diff.discovered) {
                continue; // Skip already found
            }

            double dist = Math.hypot(normTouchX - diff.x, normTouchY - diff.y);
            float effectiveRadius = Math.max(diff.radius, MIN_TOUCH_TOLERANCE_RADIUS);

            if (dist <= effectiveRadius) {
                if (dist < minDistance) {
                    minDistance = dist;
                    closestMatch = diff;
                }
            }
        }

        return closestMatch;
    }
}
