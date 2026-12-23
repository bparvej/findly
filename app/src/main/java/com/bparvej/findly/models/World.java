package com.bparvej.findly.models;

import com.bparvej.findly.R;

import java.util.ArrayList;
import java.util.List;

public class World {
    public int id;
    public String title;
    public String description;
    public int startLevel;
    public int endLevel;
    public int colorRes;

    public World(int id, String title, String description, int startLevel, int endLevel, int colorRes) {
        this.id = id;
        this.title = title;
        this.description = description;
        this.startLevel = startLevel;
        this.endLevel = endLevel;
        this.colorRes = colorRes;
    }

    public static List<World> getFantasyWorlds() {
        List<World> worlds = new ArrayList<>();
        worlds.add(new World(1, "Magical Forest", "Animals, trees & magic", 1, 20, R.color.world_forest));
        worlds.add(new World(2, "Fantasy Kingdom", "Castles, dragons & knights", 21, 40, R.color.world_kingdom));
        worlds.add(new World(3, "Candy Land", "Sweets, toys & colorful houses", 41, 55, R.color.world_candy));
        worlds.add(new World(4, "Underwater World", "Mermaids & sea creatures", 56, 70, R.color.world_underwater));
        worlds.add(new World(5, "Adventure Island", "Pirates, treasure & jungle", 71, 85, R.color.world_adventure));
        worlds.add(new World(6, "Dreamland", "Magical creatures & dreamscapes", 86, 100, R.color.world_dreamland));
        return worlds;
    }
}
