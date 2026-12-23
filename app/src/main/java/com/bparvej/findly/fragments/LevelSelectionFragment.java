package com.bparvej.findly.fragments;

import android.content.Intent;
import android.os.Bundle;
import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;

import androidx.annotation.NonNull;
import androidx.annotation.Nullable;
import androidx.fragment.app.Fragment;
import androidx.recyclerview.widget.GridLayoutManager;
import androidx.recyclerview.widget.RecyclerView;

import com.bparvej.findly.R;
import com.bparvej.findly.activities.GameplayActivity;
import com.bparvej.findly.adapters.LevelAdapter;
import com.bparvej.findly.data.GameRepository;
import com.bparvej.findly.models.LevelProgressEntity;

import java.util.HashMap;
import java.util.Map;

public class LevelSelectionFragment extends Fragment {

    private RecyclerView recyclerView;
    private GameRepository repository;

    @Nullable
    @Override
    public View onCreateView(@NonNull LayoutInflater inflater, @Nullable ViewGroup container, @Nullable Bundle savedInstanceState) {
        View view = inflater.inflate(R.layout.fragment_level_selection, container, false);

        recyclerView = view.findViewById(R.id.rv_levels);
        recyclerView.setLayoutManager(new GridLayoutManager(requireContext(), 4));
        repository = new GameRepository(requireContext());

        return view;
    }

    @Override
    public void onResume() {
        super.onResume();
        loadLevels();
    }

    private void loadLevels() {
        repository.getPlayerProgress(playerProgress -> {
            if (!isAdded() || playerProgress == null) return;

            int highestUnlocked = playerProgress.highestUnlockedLevel;

            repository.getAllLevelProgress(progressList -> {
                if (!isAdded()) return;

                Map<Integer, LevelProgressEntity> progressMap = new HashMap<>();
                if (progressList != null) {
                    for (LevelProgressEntity lp : progressList) {
                        progressMap.put(lp.levelId, lp);
                    }
                }

                LevelAdapter adapter = new LevelAdapter(100, highestUnlocked, progressMap, levelId -> {
                    Intent intent = new Intent(requireContext(), GameplayActivity.class);
                    intent.putExtra("level_id", levelId);
                    startActivity(intent);
                });

                recyclerView.setAdapter(adapter);
            });
        });
    }
}
