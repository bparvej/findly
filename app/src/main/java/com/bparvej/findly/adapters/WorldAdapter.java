package com.bparvej.findly.adapters;

import android.content.Context;
import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.widget.ProgressBar;
import android.widget.TextView;

import androidx.annotation.NonNull;
import androidx.cardview.widget.CardView;
import androidx.core.content.ContextCompat;
import androidx.recyclerview.widget.RecyclerView;

import com.bparvej.findly.R;

import com.bparvej.findly.models.World;

import java.util.List;
import java.util.Map;

public class WorldAdapter extends RecyclerView.Adapter<WorldAdapter.WorldViewHolder> {

    public interface OnWorldClickListener {
        void onWorldClick(World world);
    }

    private final List<World> worlds;
    private final Map<Integer, Integer> worldCompletedMap; // WorldId -> completed count
    private final OnWorldClickListener listener;

    public WorldAdapter(List<World> worlds, Map<Integer, Integer> worldCompletedMap, OnWorldClickListener listener) {
        this.worlds = worlds;
        this.worldCompletedMap = worldCompletedMap;
        this.listener = listener;
    }

    @NonNull
    @Override
    public WorldViewHolder onCreateViewHolder(@NonNull ViewGroup parent, int viewType) {
        View view = LayoutInflater.from(parent.getContext()).inflate(R.layout.item_world, parent, false);
        return new WorldViewHolder(view);
    }

    @Override
    public void onBindViewHolder(@NonNull WorldViewHolder holder, int position) {
        World world = worlds.get(position);
        Context ctx = holder.itemView.getContext();

        holder.tvTitle.setText(world.id + ". " + world.title);
        holder.tvLevels.setText("Levels " + world.startLevel + "-" + world.endLevel);

        int totalInWorld = (world.endLevel - world.startLevel + 1);
        int completedInWorld = worldCompletedMap.containsKey(world.id) ? worldCompletedMap.get(world.id) : 0;

        holder.tvProgress.setText("Progress: " + completedInWorld + " / " + totalInWorld);
        holder.progressBar.setMax(totalInWorld);
        holder.progressBar.setProgress(completedInWorld);

        holder.cardView.setCardBackgroundColor(ContextCompat.getColor(ctx, world.colorRes));

        holder.itemView.setOnClickListener(v -> {
            if (listener != null) {
                listener.onWorldClick(world);
            }
        });
    }

    @Override
    public int getItemCount() {
        return worlds != null ? worlds.size() : 0;
    }

    static class WorldViewHolder extends RecyclerView.ViewHolder {
        CardView cardView;
        TextView tvTitle, tvLevels, tvProgress;
        ProgressBar progressBar;

        public WorldViewHolder(@NonNull View itemView) {
            super(itemView);
            cardView = (CardView) itemView;
            tvTitle = itemView.findViewById(R.id.tv_world_title);
            tvLevels = itemView.findViewById(R.id.tv_world_levels);
            tvProgress = itemView.findViewById(R.id.tv_world_progress);
            progressBar = itemView.findViewById(R.id.progress_world);
        }
    }
}
