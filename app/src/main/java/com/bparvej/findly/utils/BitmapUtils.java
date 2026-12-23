package com.bparvej.findly.utils;

import android.content.Context;
import android.graphics.Bitmap;
import android.graphics.BitmapFactory;
import android.graphics.Canvas;
import android.graphics.Color;
import android.graphics.LinearGradient;
import android.graphics.Paint;
import android.graphics.Path;
import android.graphics.RectF;
import android.graphics.Shader;

import com.bparvej.findly.models.Difference;
import com.bparvej.findly.models.LevelConfig;

import java.io.InputStream;

public class BitmapUtils {

    public static Bitmap loadLevelBitmap(Context context, String imageName, boolean isModified, LevelConfig config) {
        // 1. Try loading real WebP asset
        try {
            String path = "levels/images/" + imageName + ".webp";
            InputStream is = context.getAssets().open(path);
            Bitmap bm = BitmapFactory.decodeStream(is);
            is.close();
            if (bm != null) return bm;
        } catch (Exception ignored) {}

        // 2. Try loading PNG asset
        try {
            String path = "levels/images/" + imageName + ".png";
            InputStream is = context.getAssets().open(path);
            Bitmap bm = BitmapFactory.decodeStream(is);
            is.close();
            if (bm != null) return bm;
        } catch (Exception ignored) {}

        // 3. Fallback: Draw rich 3D cartoon fantasy character artwork scene
        return createCartoonCharacterScene(config, isModified);
    }

    private static Bitmap createCartoonCharacterScene(LevelConfig config, boolean isModified) {
        int width = 800;
        int height = 600;
        Bitmap bitmap = Bitmap.createBitmap(width, height, Bitmap.Config.ARGB_8888);
        Canvas canvas = new Canvas(bitmap);

        Paint paint = new Paint(Paint.ANTI_ALIAS_FLAG);
        int worldId = config != null ? config.worldId : 1;

        // Render World Environment Background & Characters
        switch (worldId) {
            case 1: // Magical Forest
                drawMagicalForest(canvas, paint);
                break;
            case 2: // Fantasy Kingdom
                drawFantasyKingdom(canvas, paint);
                break;
            case 3: // Candy Land
                drawCandyLand(canvas, paint);
                break;
            case 4: // Underwater World
                drawUnderwaterWorld(canvas, paint);
                break;
            case 5: // Adventure Island
                drawAdventureIsland(canvas, paint);
                break;
            default: // Dreamland
                drawDreamland(canvas, paint);
                break;
        }

        // Draw the 5 Controlled Differences based on level config
        if (config != null && config.differences != null) {
            for (Difference d : config.differences) {
                float cx = d.x * width;
                float cy = d.y * height;
                drawWorldSpecificDifference(canvas, paint, worldId, d.id, cx, cy, isModified);
            }
        }

        return bitmap;
    }

    // --- World 1: Magical Forest ---
    private static void drawMagicalForest(Canvas canvas, Paint paint) {
        // Sky Gradient
        LinearGradient skyGradient = new LinearGradient(0, 0, 0, 400, Color.parseColor("#B2EBF2"), Color.parseColor("#E8F5E9"), Shader.TileMode.CLAMP);
        paint.setShader(skyGradient);
        canvas.drawRect(0, 0, 800, 600, paint);
        paint.setShader(null);

        // Sun
        paint.setColor(Color.parseColor("#FFE082"));
        canvas.drawCircle(700, 100, 60, paint);

        // Rolling Hills
        paint.setColor(Color.parseColor("#81C784"));
        canvas.drawCircle(250, 700, 480, paint);
        paint.setColor(Color.parseColor("#4CAF50"));
        canvas.drawCircle(650, 750, 520, paint);

        // Magic Trees
        paint.setColor(Color.parseColor("#795548"));
        canvas.drawRect(180, 260, 240, 480, paint);
        paint.setColor(Color.parseColor("#2E7D32"));
        canvas.drawCircle(210, 220, 90, paint);

        // Fox Wizard Character (Center-Left)
        drawFoxWizard(canvas, paint, 380, 380);
    }

    private static void drawFoxWizard(Canvas canvas, Paint paint, float x, float y) {
        // Body
        paint.setColor(Color.parseColor("#FF7043"));
        canvas.drawRoundRect(new RectF(x - 40, y - 20, x + 40, y + 80), 20, 20, paint);

        // White Chest
        paint.setColor(Color.WHITE);
        canvas.drawRoundRect(new RectF(x - 20, y + 10, x + 20, y + 70), 15, 15, paint);

        // Head
        paint.setColor(Color.parseColor("#FF7043"));
        canvas.drawCircle(x, y - 30, 45, paint);

        // Ears
        Path earL = new Path();
        earL.moveTo(x - 40, y - 50);
        earL.lineTo(x - 20, y - 90);
        earL.lineTo(x - 5, y - 60);
        canvas.drawPath(earL, paint);

        Path earR = new Path();
        earR.moveTo(x + 40, y - 50);
        earR.lineTo(x + 20, y - 90);
        earR.lineTo(x + 5, y - 60);
        canvas.drawPath(earR, paint);

        // Wizard Hat
        paint.setColor(Color.parseColor("#6A1B9A"));
        Path hat = new Path();
        hat.moveTo(x - 50, y - 65);
        hat.lineTo(x, y - 130);
        hat.lineTo(x + 50, y - 65);
        canvas.drawPath(hat, paint);

        // Eyes
        paint.setColor(Color.parseColor("#263238"));
        canvas.drawCircle(x - 15, y - 35, 7, paint);
        canvas.drawCircle(x + 15, y - 35, 7, paint);

        // Magic Wand
        paint.setColor(Color.parseColor("#8D6E63"));
        canvas.drawRect(x + 45, y - 40, x + 53, y + 60, paint);
        paint.setColor(Color.parseColor("#FFD54F"));
        canvas.drawCircle(x + 49, y - 45, 12, paint);
    }

    // --- World 2: Fantasy Kingdom ---
    private static void drawFantasyKingdom(Canvas canvas, Paint paint) {
        // Sky
        canvas.drawColor(Color.parseColor("#EDE7F6"));

        // Castle Wall & Towers
        paint.setColor(Color.parseColor("#90A4AE"));
        canvas.drawRect(100, 200, 220, 500, paint);
        canvas.drawRect(580, 200, 700, 500, paint);
        canvas.drawRect(200, 280, 600, 500, paint);

        // Castle Roof Cones
        paint.setColor(Color.parseColor("#E53935"));
        Path coneL = new Path();
        coneL.moveTo(100, 200);
        coneL.lineTo(160, 100);
        coneL.lineTo(220, 200);
        canvas.drawPath(coneL, paint);

        // Cute Baby Dragon Character
        drawBabyDragon(canvas, paint, 400, 360);
    }

    private static void drawBabyDragon(Canvas canvas, Paint paint, float x, float y) {
        // Body
        paint.setColor(Color.parseColor("#4CAF50"));
        canvas.drawCircle(x, y, 60, paint);

        // Belly
        paint.setColor(Color.parseColor("#C8E6C9"));
        canvas.drawCircle(x, y + 10, 38, paint);

        // Cute Wings
        paint.setColor(Color.parseColor("#81C784"));
        canvas.drawCircle(x - 65, y - 10, 25, paint);
        canvas.drawCircle(x + 65, y - 10, 25, paint);

        // Eyes
        paint.setColor(Color.WHITE);
        canvas.drawCircle(x - 20, y - 20, 14, paint);
        canvas.drawCircle(x + 20, y - 20, 14, paint);
        paint.setColor(Color.BLACK);
        canvas.drawCircle(x - 20, y - 20, 6, paint);
        canvas.drawCircle(x + 20, y - 20, 6, paint);
    }

    // --- World 3: Candy Land ---
    private static void drawCandyLand(Canvas canvas, Paint paint) {
        canvas.drawColor(Color.parseColor("#FCE4EC"));

        // Chocolate Hills
        paint.setColor(Color.parseColor("#8D6E63"));
        canvas.drawCircle(300, 700, 500, paint);
        paint.setColor(Color.parseColor("#EC407A"));
        canvas.drawCircle(700, 750, 500, paint);

        // Lollipop Trees
        paint.setColor(Color.WHITE);
        canvas.drawRect(140, 260, 160, 450, paint);
        paint.setColor(Color.parseColor("#FF4081"));
        canvas.drawCircle(150, 240, 65, paint);

        // Gingerbread Character
        drawGingerbreadMan(canvas, paint, 460, 380);
    }

    private static void drawGingerbreadMan(Canvas canvas, Paint paint, float x, float y) {
        paint.setColor(Color.parseColor("#D7CCC8"));
        canvas.drawRoundRect(new RectF(x - 50, y - 70, x + 50, y + 70), 30, 30, paint);
        canvas.drawCircle(x, y - 80, 45, paint);

        // Icing Smile & Eyes
        paint.setColor(Color.WHITE);
        canvas.drawCircle(x - 15, y - 90, 6, paint);
        canvas.drawCircle(x + 15, y - 90, 6, paint);
        canvas.drawCircle(x, y - 20, 8, paint);
        canvas.drawCircle(x, y + 20, 8, paint);
    }

    // --- World 4: Underwater World ---
    private static void drawUnderwaterWorld(Canvas canvas, Paint paint) {
        canvas.drawColor(Color.parseColor("#00838F"));

        // Seabed Sand
        paint.setColor(Color.parseColor("#FFF59D"));
        canvas.drawCircle(400, 850, 600, paint);

        // Coral & Bubbles
        paint.setColor(Color.parseColor("#FF4081"));
        canvas.drawCircle(120, 460, 50, paint);
        canvas.drawCircle(680, 480, 60, paint);

        // Mermaid Character
        drawMermaid(canvas, paint, 400, 320);
    }

    private static void drawMermaid(Canvas canvas, Paint paint, float x, float y) {
        // Tail
        paint.setColor(Color.parseColor("#00E676"));
        Path tail = new Path();
        tail.moveTo(x, y);
        tail.lineTo(x - 60, y + 100);
        tail.lineTo(x + 60, y + 100);
        canvas.drawPath(tail, paint);

        // Head & Hair
        paint.setColor(Color.parseColor("#FF80AB"));
        canvas.drawCircle(x, y - 40, 45, paint);
        paint.setColor(Color.parseColor("#FFD166"));
        canvas.drawCircle(x, y - 50, 35, paint);
    }

    // --- World 5: Adventure Island ---
    private static void drawAdventureIsland(Canvas canvas, Paint paint) {
        canvas.drawColor(Color.parseColor("#E0F7FA"));

        // Island & Palm Tree
        paint.setColor(Color.parseColor("#FFE082"));
        canvas.drawCircle(400, 800, 550, paint);

        paint.setColor(Color.parseColor("#6D4C41"));
        canvas.drawRect(620, 200, 650, 480, paint);
        paint.setColor(Color.parseColor("#388E3C"));
        canvas.drawCircle(635, 180, 80, paint);

        // Pirate Monkey
        drawPirateMonkey(canvas, paint, 320, 380);
    }

    private static void drawPirateMonkey(Canvas canvas, Paint paint, float x, float y) {
        paint.setColor(Color.parseColor("#8D6E63"));
        canvas.drawCircle(x, y, 55, paint);
        paint.setColor(Color.parseColor("#D7CCC8"));
        canvas.drawCircle(x, y + 10, 35, paint);

        // Pirate Hat
        paint.setColor(Color.parseColor("#212121"));
        canvas.drawRect(x - 50, y - 75, x + 50, y - 45, paint);
    }

    // --- World 6: Dreamland ---
    private static void drawDreamland(Canvas canvas, Paint paint) {
        canvas.drawColor(Color.parseColor("#311B92"));

        // Floating Moon
        paint.setColor(Color.parseColor("#FFF59D"));
        canvas.drawCircle(680, 140, 70, paint);

        // Clouds
        paint.setColor(Color.WHITE);
        canvas.drawCircle(250, 480, 90, paint);
        canvas.drawCircle(400, 500, 110, paint);
        canvas.drawCircle(550, 480, 90, paint);

        // Unicorn Character
        drawUnicorn(canvas, paint, 380, 330);
    }

    private static void drawUnicorn(Canvas canvas, Paint paint, float x, float y) {
        paint.setColor(Color.WHITE);
        canvas.drawCircle(x, y, 60, paint);

        // Horn
        paint.setColor(Color.parseColor("#FFD54F"));
        Path horn = new Path();
        horn.moveTo(x - 10, y - 55);
        horn.lineTo(x, y - 110);
        horn.lineTo(x + 10, y - 55);
        canvas.drawPath(horn, paint);

        // Rainbow Mane
        paint.setColor(Color.parseColor("#FF4081"));
        canvas.drawCircle(x - 35, y - 30, 25, paint);
    }

    // --- World Specific Controlled Differences (1 to 5) ---
    private static void drawWorldSpecificDifference(Canvas canvas, Paint paint, int worldId, int diffId, float cx, float cy, boolean isModified) {
        switch (diffId) {
            case 1:
                // Diff 1: Hat / Accessory Color Difference
                paint.setColor(isModified ? Color.parseColor("#FF9F1C") : Color.parseColor("#9C27B0"));
                canvas.drawCircle(cx, cy, 24, paint);
                break;
            case 2:
                // Diff 2: Present vs Missing Creature / Bird in Sky
                if (!isModified) {
                    paint.setColor(Color.parseColor("#FFD54F"));
                    canvas.drawCircle(cx, cy, 20, paint);
                }
                break;
            case 3:
                // Diff 3: Magic Gem / Star Color
                paint.setColor(isModified ? Color.parseColor("#00E676") : Color.parseColor("#FF1744"));
                canvas.drawCircle(cx, cy, 22, paint);
                break;
            case 4:
                // Diff 4: Present vs Missing Fruit / Flower
                if (!isModified) {
                    paint.setColor(Color.parseColor("#EC407A"));
                    canvas.drawCircle(cx, cy, 18, paint);
                }
                break;
            case 5:
                // Diff 5: Spot Pattern / Ornament Color
                paint.setColor(isModified ? Color.parseColor("#29B6F6") : Color.parseColor("#FFEB3B"));
                canvas.drawCircle(cx, cy, 24, paint);
                break;
        }
    }

    public static void recycleBitmap(Bitmap bitmap) {
        if (bitmap != null && !bitmap.isRecycled()) {
            bitmap.recycle();
        }
    }
}
