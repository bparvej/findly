package com.bparvej.findly.adapters;

import android.content.Context;
import android.graphics.Color;
import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.widget.TextView;

import androidx.annotation.NonNull;
import androidx.cardview.widget.CardView;
import androidx.core.content.ContextCompat;
import androidx.recyclerview.widget.RecyclerView;

import com.bparvej.findly.R;
import com.bparvej.findly.models.LevelProgressEntity;

import java.util.List;
import java.util.Map;

public class LevelAdapter extends RecyclerView.Adapter<LevelAdapter.LevelViewHolder> {

    public interface OnLevelClickListener {
        void onLevelClick(int levelId);
    }

    private final int totalLevels;
    private final int highestUnlocked;
    private final Map<Integer, LevelProgressEntity> progressMap;
    private final OnLevelClickListener listener;

    public LevelAdapter(int totalLevels, int highestUnlocked, Map<Integer, LevelProgressEntity> progressMap, OnLevelClickListener listener) {
        this.totalLevels = totalLevels;
        this.highestUnlocked = highestUnlocked;
        this.progressMap = progressMap;
        this.listener = listener;
    }

    @NonNull
    @Override
    public LevelViewHolder onCreateViewHolder(@NonNull ViewGroup parent, int viewType) {
        View view = LayoutInflater.from(parent.getContext()).inflate(R.layout.item_level, parent, false);
        return new LevelViewHolder(view);
    }

    @Override
    public void onBindViewHolder(@NonNull LevelViewHolder holder, int position) {
        int levelId = position + 1;
        Context ctx = holder.itemView.getContext();

        holder.tvLevelNumber.setText(String.valueOf(levelId));

        boolean isUnlocked = levelId <= highestUnlocked;
        LevelProgressEntity progress = progressMap != null ? progressMap.get(levelId) : null;
        boolean isCompleted = progress != null && progress.completed;
        int stars = progress != null ? progress.bestStars : 0;

        if (!isUnlocked) {
            holder.cardView.setCardBackgroundColor(Color.parseColor("#37474F")); // Dim gray locked
            holder.tvLevelStatus.setText("LOCKED");
            holder.tvLevelStars.setText("");
            holder.itemView.setAlpha(0.6f);
        } else {
            holder.itemView.setAlpha(1.0f);
            if (isCompleted) {
                holder.cardView.setCardBackgroundColor(Color.parseColor("#2E7D32")); // Completed green
                holder.tvLevelStatus.setText("COMPLETED");
            } else {
                holder.cardView.setCardBackgroundColor(ContextCompat.getColor(ctx, R.color.primary));
                holder.tvLevelStatus.setText("UNLOCKED");
            }

            StringBuilder starStr = new StringBuilder();
            for (int i = 0; i < 3; i++) {
                if (i < stars) {
                    starStr.append("★");
                } else {
                    starStr.append("☆");
                }
            }
            holder.tvLevelStars.setText(starStr.toString());
        }

        holder.itemView.setOnClickListener(v -> {
            if (isUnlocked && listener != null) {
                listener.onLevelClick(levelId);
            }
        });
    }

    @Override
    public int getItemCount() {
        return totalLevels;
    }

    static class LevelViewHolder extends RecyclerView.ViewHolder {
        CardView cardView;
        TextView tvLevelNumber, tvLevelStars, tvLevelStatus;

        public LevelViewHolder(@NonNull View itemView) {
            super(itemView);
            cardView = (CardView) itemView;
            tvLevelNumber = itemView.findViewById(R.id.tv_level_number);
            tvLevelStars = itemView.findViewById(R.id.tv_level_stars);
            tvLevelStatus = itemView.findViewById(R.id.tv_level_status);
        }
    }
}
