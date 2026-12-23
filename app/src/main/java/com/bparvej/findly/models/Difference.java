package com.bparvej.findly.models;

import java.io.Serializable;

public class Difference implements Serializable {
    public int id;
    public float x; // Normalized 0.0 to 1.0
    public float y; // Normalized 0.0 to 1.0
    public float radius; // Normalized radius 0.0 to 1.0 (e.g., 0.05)
    public boolean discovered;
    public boolean highlighted;

    public Difference() {}

    public Difference(int id, float x, float y, float radius) {
        this.id = id;
        this.x = x;
        this.y = y;
        this.radius = radius;
        this.discovered = false;
        this.highlighted = false;
    }
}
