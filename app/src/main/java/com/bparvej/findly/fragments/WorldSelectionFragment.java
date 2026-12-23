package com.bparvej.findly.fragments;

import android.os.Bundle;
import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;

import androidx.annotation.NonNull;
import androidx.annotation.Nullable;
import androidx.fragment.app.Fragment;
import androidx.recyclerview.widget.LinearLayoutManager;
import androidx.recyclerview.widget.RecyclerView;

import com.bparvej.findly.R;
import com.bparvej.findly.activities.MainActivity;
import com.bparvej.findly.adapters.WorldAdapter;
import com.bparvej.findly.data.GameRepository;
import com.bparvej.findly.models.LevelProgressEntity;
import com.bparvej.findly.models.World;

import java.util.HashMap;
import java.util.List;
import java.util.Map;

public class WorldSelectionFragment extends Fragment {

    private RecyclerView recyclerView;
    private GameRepository repository;

    @Nullable
    @Override
    public View onCreateView(@NonNull LayoutInflater inflater, @Nullable ViewGroup container, @Nullable Bundle savedInstanceState) {
        View view = inflater.inflate(R.layout.fragment_world_selection, container, false);

        recyclerView = view.findViewById(R.id.rv_worlds);
        recyclerView.setLayoutManager(new LinearLayoutManager(requireContext()));
        repository = new GameRepository(requireContext());

        return view;
    }

    @Override
    public void onResume() {
        super.onResume();
        loadWorldsProgress();
    }

    private void loadWorldsProgress() {
        repository.getAllLevelProgress(progressList -> {
            if (!isAdded()) return;

            Map<Integer, Integer> worldCompletedMap = new HashMap<>();
            List<World> worlds = World.getFantasyWorlds();

            if (progressList != null) {
                for (LevelProgressEntity lp : progressList) {
                    if (lp.completed) {
                        for (World w : worlds) {
                            if (lp.levelId >= w.startLevel && lp.levelId <= w.endLevel) {
                                int current = worldCompletedMap.containsKey(w.id) ? worldCompletedMap.get(w.id) : 0;
                                worldCompletedMap.put(w.id, current + 1);
                                break;
                            }
                        }
                    }
                }
            }

            WorldAdapter adapter = new WorldAdapter(worlds, worldCompletedMap, world -> {
                if (getActivity() instanceof MainActivity) {
                    ((MainActivity) getActivity()).navigateToTab(R.id.nav_levels);
                }
            });

            recyclerView.setAdapter(adapter);
        });
    }
}
