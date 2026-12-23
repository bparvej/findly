package com.bparvej.findly.fragments;

import android.os.Bundle;
import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;

import androidx.annotation.NonNull;
import androidx.annotation.Nullable;
import androidx.appcompat.app.AlertDialog;
import androidx.fragment.app.Fragment;

import com.bparvej.findly.R;
import com.bparvej.findly.managers.SettingsManager;
import com.bparvej.findly.managers.SoundManager;
import com.google.android.material.switchmaterial.SwitchMaterial;

public class SettingsFragment extends Fragment {

    private SettingsManager settingsManager;
    private SoundManager soundManager;

    @Nullable
    @Override
    public View onCreateView(@NonNull LayoutInflater inflater, @Nullable ViewGroup container, @Nullable Bundle savedInstanceState) {
        View view = inflater.inflate(R.layout.fragment_settings, container, false);

        settingsManager = new SettingsManager(requireContext());
        soundManager = SoundManager.getInstance(requireContext());

        SwitchMaterial switchSound = view.findViewById(R.id.switch_sound);
        SwitchMaterial switchMusic = view.findViewById(R.id.switch_music);
        SwitchMaterial switchVibration = view.findViewById(R.id.switch_vibration);

        switchSound.setChecked(settingsManager.isSoundEnabled());
        switchMusic.setChecked(settingsManager.isMusicEnabled());
        switchVibration.setChecked(settingsManager.isVibrationEnabled());

        switchSound.setOnCheckedChangeListener((buttonView, isChecked) -> {
            settingsManager.setSoundEnabled(isChecked);
        });

        switchMusic.setOnCheckedChangeListener((buttonView, isChecked) -> {
            settingsManager.setMusicEnabled(isChecked);
            if (isChecked) {
                soundManager.startBackgroundMusic();
            } else {
                soundManager.pauseBackgroundMusic();
            }
        });

        switchVibration.setOnCheckedChangeListener((buttonView, isChecked) -> {
            settingsManager.setVibrationEnabled(isChecked);
        });

        view.findViewById(R.id.btn_about).setOnClickListener(v -> showAboutDialog());

        return view;
    }

    private void showAboutDialog() {
        new AlertDialog.Builder(requireContext())
                .setTitle(R.string.settings_about)
                .setMessage(R.string.about_dialog_message)
                .setPositiveButton("OK", null)
                .show();
    }
}
