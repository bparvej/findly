package com.bparvej.findly.fragments;

import android.content.Intent;
import android.os.Bundle;
import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.widget.TextView;

import androidx.annotation.NonNull;
import androidx.annotation.Nullable;
import androidx.fragment.app.Fragment;

import com.bparvej.findly.R;
import com.bparvej.findly.activities.DailyChallengeActivity;
import com.bparvej.findly.activities.GameplayActivity;
import com.bparvej.findly.activities.MainActivity;
import com.bparvej.findly.data.GameRepository;

public class HomeFragment extends Fragment {

    private TextView tvCoins;
    private TextView tvStars;
    private GameRepository repository;
    private int highestUnlockedLevel = 1;

    @Nullable
    @Override
    public View onCreateView(@NonNull LayoutInflater inflater, @Nullable ViewGroup container, @Nullable Bundle savedInstanceState) {
        View view = inflater.inflate(R.layout.fragment_home, container, false);

        tvCoins = view.findViewById(R.id.tv_home_coins);
        tvStars = view.findViewById(R.id.tv_home_stars);
        repository = new GameRepository(requireContext());

        view.findViewById(R.id.btn_main_play).setOnClickListener(v -> {
            Intent intent = new Intent(requireContext(), GameplayActivity.class);
            intent.putExtra("level_id", highestUnlockedLevel);
            startActivity(intent);
        });

        view.findViewById(R.id.btn_main_daily).setOnClickListener(v -> {
            Intent intent = new Intent(requireContext(), DailyChallengeActivity.class);
            startActivity(intent);
        });

        view.findViewById(R.id.btn_main_worlds).setOnClickListener(v -> {
            if (getActivity() instanceof MainActivity) {
                ((MainActivity) getActivity()).navigateToTab(R.id.nav_worlds);
            }
        });

        return view;
    }

    @Override
    public void onResume() {
        super.onResume();
        loadPlayerProgress();
    }

    private void loadPlayerProgress() {
        repository.getPlayerProgress(progress -> {
            if (progress != null && isAdded()) {
                tvCoins.setText(String.valueOf(progress.coins));
                tvStars.setText(String.valueOf(progress.totalStars));
                highestUnlockedLevel = progress.highestUnlockedLevel;
            }
        });
    }
}
