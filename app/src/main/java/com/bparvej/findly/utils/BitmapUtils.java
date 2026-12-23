package com.bparvej.findly.utils;

import android.content.Context;
import android.graphics.Bitmap;
import android.graphics.BitmapFactory;
import android.graphics.Canvas;
import android.graphics.Color;
import android.graphics.Paint;
import android.graphics.Path;
import android.graphics.RectF;

import com.bparvej.findly.models.Difference;
import com.bparvej.findly.models.LevelConfig;

import java.io.InputStream;

public class BitmapUtils {

    public static Bitmap loadLevelBitmap(Context context, String imageName, boolean isModified, LevelConfig config) {
        // 1. Try loading from assets
        try {
            String path = "levels/images/" + imageName + ".webp";
            InputStream is = context.getAssets().open(path);
            Bitmap bm = BitmapFactory.decodeStream(is);
            is.close();
            if (bm != null) return bm;
        } catch (Exception ignored) {}

        try {
            String path = "levels/images/" + imageName + ".png";
            InputStream is = context.getAssets().open(path);
            Bitmap bm = BitmapFactory.decodeStream(is);
            is.close();
            if (bm != null) return bm;
        } catch (Exception ignored) {}

        // 2. Generate high quality 3D cartoon scene dynamically with 5 differences
        return createSyntheticSceneBitmap(config, isModified);
    }

    private static Bitmap createSyntheticSceneBitmap(LevelConfig config, boolean isModified) {
        int width = 800;
        int height = 600;
        Bitmap bitmap = Bitmap.createBitmap(width, height, Bitmap.Config.ARGB_8888);
        Canvas canvas = new Canvas(bitmap);

        Paint paint = new Paint(Paint.ANTI_ALIAS_FLAG);

        // Sky background gradient
        int worldId = config != null ? config.worldId : 1;
        switch (worldId) {
            case 1: // Magical Forest
                canvas.drawColor(Color.parseColor("#E8F5E9"));
                break;
            case 2: // Fantasy Kingdom
                canvas.drawColor(Color.parseColor("#EDE7F6"));
                break;
            case 3: // Candy Land
                canvas.drawColor(Color.parseColor("#FCE4EC"));
                break;
            case 4: // Underwater
                canvas.drawColor(Color.parseColor("#E0F7FA"));
                break;
            case 5: // Adventure Island
                canvas.drawColor(Color.parseColor("#FFF3E0"));
                break;
            default: // Dreamland
                canvas.drawColor(Color.parseColor("#F3E5F5"));
                break;
        }

        // Base scenery: Hills
        paint.setColor(Color.parseColor("#81C784"));
        canvas.drawCircle(200, 700, 450, paint);
        paint.setColor(Color.parseColor("#66BB6A"));
        canvas.drawCircle(650, 750, 500, paint);

        // Sun
        paint.setColor(Color.parseColor("#FFD54F"));
        canvas.drawCircle(680, 120, 70, paint);

        // Castle/Tree in center
        paint.setColor(Color.parseColor("#8D6E63"));
        canvas.drawRect(350, 250, 450, 450, paint); // Tree trunk / Castle tower
        paint.setColor(Color.parseColor("#4CAF50"));
        canvas.drawCircle(400, 220, 100, paint); // Tree canopy

        // If modified scene, alter the 5 specific difference locations!
        if (config != null && config.differences != null) {
            for (Difference d : config.differences) {
                float cx = d.x * width;
                float cy = d.y * height;

                if (!isModified) {
                    // Draw original object at position
                    drawSceneObject(canvas, paint, d.id, cx, cy, false);
                } else {
                    // Draw modified or omitted object at position
                    drawSceneObject(canvas, paint, d.id, cx, cy, true);
                }
            }
        }

        return bitmap;
    }

    private static void drawSceneObject(Canvas canvas, Paint paint, int diffId, float cx, float cy, boolean isModified) {
        switch (diffId) {
            case 1:
                // Diff 1: Red Mushroom / Yellow Mushroom
                paint.setColor(isModified ? Color.parseColor("#FFD54F") : Color.parseColor("#FF5252"));
                canvas.drawCircle(cx, cy, 22, paint);
                paint.setColor(Color.WHITE);
                canvas.drawCircle(cx - 6, cy - 6, 5, paint);
                break;
            case 2:
                // Diff 2: Flying Bird (present vs missing)
                if (!isModified) {
                    paint.setColor(Color.parseColor("#37474F"));
                    paint.setStyle(Paint.Style.STROKE);
                    paint.setStrokeWidth(4f);
                    Path path = new Path();
                    path.moveTo(cx - 15, cy);
                    path.quadTo(cx - 7, cy - 12, cx, cy);
                    path.quadTo(cx + 7, cy - 12, cx + 15, cy);
                    canvas.drawPath(path, paint);
                    paint.setStyle(Paint.Style.FILL);
                }
                break;
            case 3:
                // Diff 3: Golden Star vs Blue Gem
                paint.setColor(isModified ? Color.parseColor("#29B6F6") : Color.parseColor("#FFCA28"));
                canvas.drawCircle(cx, cy, 20, paint);
                break;
            case 4:
                // Diff 4: Apple on tree (present vs missing)
                if (!isModified) {
                    paint.setColor(Color.parseColor("#E53935"));
                    canvas.drawCircle(cx, cy, 18, paint);
                }
                break;
            case 5:
                // Diff 5: Flower (Pink vs Purple)
                paint.setColor(isModified ? Color.parseColor("#AB47BC") : Color.parseColor("#EC407A"));
                canvas.drawCircle(cx, cy, 24, paint);
                paint.setColor(Color.YELLOW);
                canvas.drawCircle(cx, cy, 8, paint);
                break;
        }
    }

    public static void recycleBitmap(Bitmap bitmap) {
        if (bitmap != null && !bitmap.isRecycled()) {
            bitmap.recycle();
        }
    }
}
