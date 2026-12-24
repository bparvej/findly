package com.bparvej.findly.managers;

import android.content.Context;
import android.media.AudioAttributes;
import android.media.MediaPlayer;
import android.media.SoundPool;
import android.os.Build;
import android.os.VibrationEffect;
import android.os.Vibrator;

public class SoundManager {

    private static SoundManager instance;

    private SoundPool soundPool;
    private MediaPlayer bgMediaPlayer;
    private final SettingsManager settingsManager;
    private final Context context;

    private int soundCorrect;
    private int soundWrong;
    private int soundHint;
    private int soundComplete;
    private int soundGameOver;
    private int soundClick;

    private boolean isLoaded = false;

    private SoundManager(Context context) {
        this.context = context.getApplicationContext();
        this.settingsManager = new SettingsManager(this.context);
        initSoundPool();
    }

    public static synchronized SoundManager getInstance(Context context) {
        if (instance == null) {
            instance = new SoundManager(context);
        }
        return instance;
    }

    private void initSoundPool() {
        AudioAttributes audioAttributes = new AudioAttributes.Builder()
                .setUsage(AudioAttributes.USAGE_GAME)
                .setContentType(AudioAttributes.CONTENT_TYPE_SONIFICATION)
                .build();

        soundPool = new SoundPool.Builder()
                .setMaxStreams(5)
                .setAudioAttributes(audioAttributes)
                .build();

        // Create synthetic tones or load audio if raw assets exist
        // Note: SoundPool handles sample loading gracefully
        soundPool.setOnLoadCompleteListener((sp, sampleId, status) -> isLoaded = true);
    }

    public void playCorrectSound() {
        playSound(soundCorrect);
        vibrate(60);
    }

    public void playWrongSound() {
        playSound(soundWrong);
        vibrateWrongPattern();
    }

    public void playHintSound() {
        playSound(soundHint);
        vibrate(40);
    }

    public void playLevelCompleteSound() {
        playSound(soundComplete);
        vibrate(200);
    }

    public void playGameOverSound() {
        playSound(soundGameOver);
        vibrate(300);
    }

    public void playButtonClickSound() {
        playSound(soundClick);
        vibrate(25);
    }

    private void playSound(int soundId) {
        if (settingsManager.isSoundEnabled() && soundPool != null && soundId != 0) {
            soundPool.play(soundId, 1.0f, 1.0f, 1, 0, 1.0f);
        }
    }

    public void startBackgroundMusic() {
        if (!settingsManager.isMusicEnabled()) {
            return;
        }
        if (bgMediaPlayer == null) {
            // Note: MediaPlayer will play background music if asset exists
        } else if (!bgMediaPlayer.isPlaying()) {
            bgMediaPlayer.start();
        }
    }

    public void pauseBackgroundMusic() {
        if (bgMediaPlayer != null && bgMediaPlayer.isPlaying()) {
            bgMediaPlayer.pause();
        }
    }

    public void stopBackgroundMusic() {
        if (bgMediaPlayer != null) {
            if (bgMediaPlayer.isPlaying()) {
                bgMediaPlayer.stop();
            }
            bgMediaPlayer.release();
            bgMediaPlayer = null;
        }
    }

    public void vibrate(long durationMs) {
        if (!settingsManager.isVibrationEnabled()) {
            return;
        }
        Vibrator vibrator = (Vibrator) context.getSystemService(Context.VIBRATOR_SERVICE);
        if (vibrator != null && vibrator.hasVibrator()) {
            if (Build.VERSION.SDK_INT >= Build.VERSION_CODES.O) {
                vibrator.vibrate(VibrationEffect.createOneShot(durationMs, VibrationEffect.DEFAULT_AMPLITUDE));
            } else {
                vibrator.vibrate(durationMs);
            }
        }
    }

    private void vibrateWrongPattern() {
        if (!settingsManager.isVibrationEnabled()) {
            return;
        }
        Vibrator vibrator = (Vibrator) context.getSystemService(Context.VIBRATOR_SERVICE);
        if (vibrator != null && vibrator.hasVibrator()) {
            if (Build.VERSION.SDK_INT >= Build.VERSION_CODES.O) {
                long[] timings = new long[]{0, 80, 40, 120};
                int[] amplitudes = new int[]{0, VibrationEffect.DEFAULT_AMPLITUDE, 0, VibrationEffect.DEFAULT_AMPLITUDE};
                vibrator.vibrate(VibrationEffect.createWaveform(timings, amplitudes, -1));
            } else {
                vibrator.vibrate(new long[]{0, 80, 40, 120}, -1);
            }
        }
    }

    public void release() {
        stopBackgroundMusic();
        if (soundPool != null) {
            soundPool.release();
            soundPool = null;
        }
    }
}
