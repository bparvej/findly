package com.bparvej.findly;

import android.app.Application;

import com.bparvej.findly.data.AppDatabase;
import com.bparvej.findly.managers.SoundManager;

public class FindlyApplication extends Application {

    @Override
    public void onCreate() {
        super.onCreate();
        AppDatabase.getInstance(this);
        SoundManager.getInstance(this);
    }
}
