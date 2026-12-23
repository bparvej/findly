package com.bparvej.findly;

import com.bparvej.findly.game.CoordinateMapper;

import org.junit.Test;

import static org.junit.Assert.*;

public class CoordinateMapperTest {

    @Test
    public void testViewToNormalizedInsideBounds() {
        float left = 100f, top = 200f, width = 400f, height = 400f;
        float normX = CoordinateMapper.viewToNormalizedX(300f, left, width);
        float normY = CoordinateMapper.viewToNormalizedY(400f, top, height);

        assertEquals(0.5f, normX, 0.001f);
        assertEquals(0.5f, normY, 0.001f);
    }

    @Test
    public void testViewToNormalizedOutOfBounds() {
        float left = 100f, top = 200f, width = 400f, height = 400f;
        float normX = CoordinateMapper.viewToNormalizedX(50f, left, width);

        assertEquals(-1.0f, normX, 0.001f);
    }

    @Test
    public void testNormalizedToView() {
        float left = 100f, top = 200f, width = 400f, height = 400f;
        float viewX = CoordinateMapper.normalizedToViewX(0.25f, left, width);
        float viewY = CoordinateMapper.normalizedToViewY(0.75f, top, height);

        assertEquals(200f, viewX, 0.001f);
        assertEquals(500f, viewY, 0.001f);
    }
}
