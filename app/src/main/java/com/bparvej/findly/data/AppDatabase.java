package com.bparvej.findly.data;

import android.content.Context;

import androidx.room.Database;
import androidx.room.Room;
import androidx.room.RoomDatabase;

import com.bparvej.findly.models.DailyChallengeEntity;
import com.bparvej.findly.models.DailyStreakEntity;
import com.bparvej.findly.models.LevelProgressEntity;
import com.bparvej.findly.models.PlayerProgressEntity;

@Database(entities = {
        PlayerProgressEntity.class,
        LevelProgressEntity.class,
        DailyChallengeEntity.class,
        DailyStreakEntity.class
}, version = 1, exportSchema = false)
public abstract class AppDatabase extends RoomDatabase {

    private static volatile AppDatabase INSTANCE;

    public abstract ProgressDao progressDao();

    public static AppDatabase getInstance(Context context) {
        if (INSTANCE == null) {
            synchronized (AppDatabase.class) {
                if (INSTANCE == null) {
                    INSTANCE = Room.databaseBuilder(
                            context.getApplicationContext(),
                            AppDatabase.class,
                            "findly_database.db"
                    ).fallbackToDestructiveMigration().build();
                }
            }
        }
        return INSTANCE;
    }
}
