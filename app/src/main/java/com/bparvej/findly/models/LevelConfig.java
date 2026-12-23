package com.bparvej.findly.models;

import java.io.Serializable;
import java.util.ArrayList;
import java.util.List;

public class LevelConfig implements Serializable {
    public int levelId;
    public int worldId;
    public String title;
    public String imageLeft;
    public String imageRight;
    public int differenceCount;
    public List<Difference> differences;

    public LevelConfig() {
        this.differences = new ArrayList<>();
    }
}
