package com.bparvej.findly.managers;

import android.content.Context;

import com.bparvej.findly.models.Difference;
import com.bparvej.findly.models.LevelConfig;
import com.google.gson.Gson;

import java.io.InputStream;
import java.nio.charset.StandardCharsets;
import java.util.ArrayList;
import java.util.List;

public class LevelManager {

    private final Context context;
    private final Gson gson;

    public LevelManager(Context context) {
        this.context = context.getApplicationContext();
        this.gson = new Gson();
    }

    public LevelConfig loadLevel(int levelId) {
        String fileName = String.format("levels/level_%03d.json", levelId);
        try {
            InputStream is = context.getAssets().open(fileName);
            int size = is.available();
            byte[] buffer = new byte[size];
            is.read(buffer);
            is.close();
            String json = new String(buffer, StandardCharsets.UTF_8);
            return gson.fromJson(json, LevelConfig.class);
        } catch (Exception e) {
            // Generate valid procedural fallback LevelConfig with 5 differences
            return createFallbackLevelConfig(levelId);
        }
    }

    public LevelConfig loadDailyChallengeLevel(int challengeId) {
        String fileName = String.format("levels/daily_%03d.json", challengeId);
        try {
            InputStream is = context.getAssets().open(fileName);
            int size = is.available();
            byte[] buffer = new byte[size];
            is.read(buffer);
            is.close();
            String json = new String(buffer, StandardCharsets.UTF_8);
            return gson.fromJson(json, LevelConfig.class);
        } catch (Exception e) {
            LevelConfig config = createFallbackLevelConfig(900 + challengeId);
            config.title = "Daily Challenge #" + challengeId;
            return config;
        }
    }

    private LevelConfig createFallbackLevelConfig(int levelId) {
        LevelConfig config = new LevelConfig();
        config.levelId = levelId;

        // Determine World
        if (levelId <= 20) {
            config.worldId = 1;
            config.title = "Magical Forest";
        } else if (levelId <= 40) {
            config.worldId = 2;
            config.title = "Fantasy Kingdom";
        } else if (levelId <= 55) {
            config.worldId = 3;
            config.title = "Candy Land";
        } else if (levelId <= 70) {
            config.worldId = 4;
            config.title = "Underwater World";
        } else if (levelId <= 85) {
            config.worldId = 5;
            config.title = "Adventure Island";
        } else {
            config.worldId = 6;
            config.title = "Dreamland";
        }

        config.imageLeft = String.format("level_%03d_original", levelId);
        config.imageRight = String.format("level_%03d_modified", levelId);
        config.differenceCount = 5;

        List<Difference> diffs = new ArrayList<>();
        // 5 deterministic difference coordinates spread across 2D normalized space
        diffs.add(new Difference(1, 0.25f, 0.30f, 0.05f));
        diffs.add(new Difference(2, 0.65f, 0.45f, 0.05f));
        diffs.add(new Difference(3, 0.40f, 0.70f, 0.05f));
        diffs.add(new Difference(4, 0.78f, 0.22f, 0.05f));
        diffs.add(new Difference(5, 0.15f, 0.80f, 0.05f));

        config.differences = diffs;
        return config;
    }
}
