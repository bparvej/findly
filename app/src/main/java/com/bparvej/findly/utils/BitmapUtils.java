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

        // 3. Fallback: Draw rich 3D cartoon scene with group of characters (1-8 people) for each unique level!
        return createCartoonGroupCharacterScene(config, isModified);
    }

    private static Bitmap createCartoonGroupCharacterScene(LevelConfig config, boolean isModified) {
        int width = 800;
        int height = 600;
        Bitmap bitmap = Bitmap.createBitmap(width, height, Bitmap.Config.ARGB_8888);
        Canvas canvas = new Canvas(bitmap);
        Paint paint = new Paint(Paint.ANTI_ALIAS_FLAG);

        int levelId = config != null ? config.levelId : 1;
        int themeIndex = (levelId - 1) % 10; // 10 distinct character-filled themes

        switch (themeIndex) {
            case 0: // Level 1, 11, 21... Hospital View (Doctor, Nurse, Patients)
                drawHospitalScene(canvas, paint);
                break;
            case 1: // Level 2, 12, 22... Convocation / Graduation Group Photo
                drawGraduationScene(canvas, paint);
                break;
            case 2: // Level 3, 13, 23... Tropical Surfers on an Island
                drawSurferIslandScene(canvas, paint);
                break;
            case 3: // Level 4, 14, 24... Jungle Explorers at Ancient Ruins
                drawJungleExplorersScene(canvas, paint);
                break;
            case 4: // Level 5, 15, 25... Pirates on a Pirate Ship
                drawPirateShipScene(canvas, paint);
                break;
            case 5: // Level 6, 16, 26... Space Station Astronauts
                drawSpaceStationScene(canvas, paint);
                break;
            case 6: // Level 7, 17, 27... Circus Carnival Performance
                drawCircusCarnivalScene(canvas, paint);
                break;
            case 7: // Level 8, 18, 28... Cozy Bakery & Pastry Shop
                drawBakeryShopScene(canvas, paint);
                break;
            case 8: // Level 9, 19, 29... Music Band Live Concert
                drawMusicBandScene(canvas, paint);
                break;
            case 9: // Level 10, 20, 30... Detective & Police Mystery Scene
                drawDetectivePoliceScene(canvas, paint);
                break;
        }

        // Draw 5 Controlled Differences matching level config
        if (config != null && config.differences != null) {
            for (Difference d : config.differences) {
                float cx = d.x * width;
                float cy = d.y * height;
                drawLevelSpecificDifference(canvas, paint, themeIndex, d.id, cx, cy, isModified);
            }
        }

        return bitmap;
    }

    // --- Scene 1: Hospital View (Doctor, Nurse, Patients) ---
    private static void drawHospitalScene(Canvas canvas, Paint paint) {
        // Hospital Room Background
        canvas.drawColor(Color.parseColor("#E0F2F1"));
        paint.setColor(Color.parseColor("#B2DFDB"));
        canvas.drawRect(0, 420, 800, 600, paint); // Floor

        // Red Cross Banner
        paint.setColor(Color.WHITE);
        canvas.drawRoundRect(new RectF(330, 30, 470, 110), 16, 16, paint);
        paint.setColor(Color.parseColor("#FF5252"));
        canvas.drawRect(385, 45, 415, 95, paint);
        canvas.drawRect(360, 60, 440, 80, paint);

        // Heart Monitor Machine
        paint.setColor(Color.parseColor("#37474F"));
        canvas.drawRoundRect(new RectF(620, 140, 760, 320), 12, 12, paint);
        paint.setColor(Color.parseColor("#00E676"));
        canvas.drawRect(640, 160, 740, 240, paint);

        // Characters: 1. Doctor (White Coat)
        drawPerson(canvas, paint, 220, 320, Color.parseColor("#FFFFFF"), Color.parseColor("#1E88E5"), "Doctor");

        // Characters: 2. Nurse (Pink/Blue Scrubs)
        drawPerson(canvas, paint, 400, 330, Color.parseColor("#80CBC4"), Color.parseColor("#00796B"), "Nurse");

        // Characters: 3. Patient with Leg Cast
        drawPerson(canvas, paint, 560, 340, Color.parseColor("#FFF59D"), Color.parseColor("#F57F17"), "Patient");
        paint.setColor(Color.parseColor("#ECEFF1"));
        canvas.drawRoundRect(new RectF(545, 450, 575, 540), 10, 10, paint); // Leg Cast
    }

    // --- Scene 2: Convocation / Graduation Ceremony ---
    private static void drawGraduationScene(Canvas canvas, Paint paint) {
        // Stage & Blue Curtain Background
        canvas.drawColor(Color.parseColor("#1A237E"));
        paint.setColor(Color.parseColor("#283593"));
        canvas.drawRect(0, 440, 800, 600, paint); // Stage Floor

        // Banner: CONGRADUATIONS
        paint.setColor(Color.parseColor("#FFD54F"));
        canvas.drawRoundRect(new RectF(200, 30, 600, 100), 20, 20, paint);

        // 4 Graduates Group Photo
        drawPerson(canvas, paint, 180, 330, Color.parseColor("#0D47A1"), Color.parseColor("#FFD54F"), "Graduate 1");
        drawPerson(canvas, paint, 330, 310, Color.parseColor("#0D47A1"), Color.parseColor("#FF5252"), "Graduate 2");
        drawPerson(canvas, paint, 480, 320, Color.parseColor("#0D47A1"), Color.parseColor("#00E676"), "Graduate 3");
        drawPerson(canvas, paint, 630, 340, Color.parseColor("#4A148C"), Color.parseColor("#FFD54F"), "Dean");

        // Graduation Caps
        drawGraduationCap(canvas, paint, 180, 190);
        drawGraduationCap(canvas, paint, 330, 170);
        drawGraduationCap(canvas, paint, 480, 180);
        drawGraduationCap(canvas, paint, 630, 200);
    }

    // --- Scene 3: Tropical Surfers on an Island ---
    private static void drawSurferIslandScene(Canvas canvas, Paint paint) {
        // Sea & Sky
        LinearGradient ocean = new LinearGradient(0, 0, 0, 400, Color.parseColor("#80DEEA"), Color.parseColor("#0097A7"), Shader.TileMode.CLAMP);
        paint.setShader(ocean);
        canvas.drawRect(0, 0, 800, 600, paint);
        paint.setShader(null);

        // Sandy Beach
        paint.setColor(Color.parseColor("#FFF59D"));
        canvas.drawCircle(400, 800, 580, paint);

        // Palm Tree
        paint.setColor(Color.parseColor("#6D4C41"));
        canvas.drawRect(680, 220, 710, 480, paint);
        paint.setColor(Color.parseColor("#388E3C"));
        canvas.drawCircle(695, 200, 75, paint);

        // Surfers Group
        drawPerson(canvas, paint, 240, 360, Color.parseColor("#FF7043"), Color.parseColor("#00E676"), "Surfer 1");
        drawPerson(canvas, paint, 440, 370, Color.parseColor("#29B6F6"), Color.parseColor("#FFD54F"), "Surfer 2");

        // Surfboards
        paint.setColor(Color.parseColor("#FF4081"));
        canvas.drawOval(new RectF(160, 260, 200, 480), paint);
        paint.setColor(Color.parseColor("#FFEB3B"));
        canvas.drawOval(new RectF(500, 270, 540, 490), paint);
    }

    // --- Scene 4: Jungle Explorers at Ancient Ruins ---
    private static void drawJungleExplorersScene(Canvas canvas, Paint paint) {
        canvas.drawColor(Color.parseColor("#C8E6C9"));

        // Ancient Mayan Stone Temple
        paint.setColor(Color.parseColor("#78909C"));
        canvas.drawRect(250, 150, 550, 450, paint);
        paint.setColor(Color.parseColor("#546E7A"));
        canvas.drawRect(300, 100, 500, 150, paint);

        // Vines & Trees
        paint.setColor(Color.parseColor("#2E7D32"));
        canvas.drawCircle(100, 200, 120, paint);
        canvas.drawCircle(700, 200, 120, paint);

        // Explorer Group
        drawPerson(canvas, paint, 200, 350, Color.parseColor("#D7CCC8"), Color.parseColor("#8D6E63"), "Explorer 1");
        drawPerson(canvas, paint, 600, 360, Color.parseColor("#A1887F"), Color.parseColor("#4E342E"), "Explorer 2");
    }

    // --- Scene 5: Pirates on a Pirate Ship ---
    private static void drawPirateShipScene(Canvas canvas, Paint paint) {
        canvas.drawColor(Color.parseColor("#E0F7FA"));

        // Pirate Ship Deck & Mast
        paint.setColor(Color.parseColor("#5D4037"));
        canvas.drawRect(0, 380, 800, 600, paint);
        paint.setColor(Color.parseColor("#3E2723"));
        canvas.drawRect(380, 50, 420, 380, paint);

        // Jolly Roger Black Flag
        paint.setColor(Color.BLACK);
        canvas.drawRect(420, 70, 560, 150, paint);

        // Pirate Crew
        drawPerson(canvas, paint, 260, 300, Color.parseColor("#D32F2F"), Color.parseColor("#212121"), "Captain");
        drawPerson(canvas, paint, 540, 310, Color.parseColor("#1976D2"), Color.parseColor("#FFFFFF"), "Pirate 2");
    }

    // --- Scene 6: Space Station Astronauts ---
    private static void drawSpaceStationScene(Canvas canvas, Paint paint) {
        canvas.drawColor(Color.parseColor("#0D47A1"));

        // Stars
        paint.setColor(Color.WHITE);
        canvas.drawCircle(100, 80, 4, paint);
        canvas.drawCircle(700, 120, 5, paint);
        canvas.drawCircle(300, 200, 3, paint);

        // Saturn Planet
        paint.setColor(Color.parseColor("#FFD54F"));
        canvas.drawCircle(650, 220, 50, paint);

        // Astronaut Spacewalkers
        drawPerson(canvas, paint, 250, 300, Color.WHITE, Color.parseColor("#29B6F6"), "Astronaut 1");
        drawPerson(canvas, paint, 500, 320, Color.WHITE, Color.parseColor("#FF9800"), "Astronaut 2");
    }

    // --- Scene 7: Circus Carnival Performance ---
    private static void drawCircusCarnivalScene(Canvas canvas, Paint paint) {
        canvas.drawColor(Color.parseColor("#FFF8E1"));

        // Red & White Tent Backdrop
        paint.setColor(Color.parseColor("#D32F2F"));
        canvas.drawRect(0, 0, 800, 350, paint);

        // Performers (Ringmaster & Juggler)
        drawPerson(canvas, paint, 280, 320, Color.BLACK, Color.parseColor("#D32F2F"), "Ringmaster");
        drawPerson(canvas, paint, 520, 330, Color.parseColor("#FFEB3B"), Color.parseColor("#7C4DFF"), "Juggler");
    }

    // --- Scene 8: Cozy Bakery & Pastry Shop ---
    private static void drawBakeryShopScene(Canvas canvas, Paint paint) {
        canvas.drawColor(Color.parseColor("#FFF3E0"));

        // Bakery Counter
        paint.setColor(Color.parseColor("#A1887F"));
        canvas.drawRect(100, 360, 700, 550, paint);

        // Bakers
        drawPerson(canvas, paint, 300, 280, Color.WHITE, Color.parseColor("#FF7043"), "Chef");
        drawPerson(canvas, paint, 500, 290, Color.WHITE, Color.parseColor("#8D6E63"), "Assistant");
    }

    // --- Scene 9: Music Band Live Concert ---
    private static void drawMusicBandScene(Canvas canvas, Paint paint) {
        canvas.drawColor(Color.parseColor("#212121"));

        // Stage Lights & Band
        drawPerson(canvas, paint, 200, 320, Color.parseColor("#E91E63"), Color.BLACK, "Guitarist");
        drawPerson(canvas, paint, 400, 300, Color.parseColor("#00E676"), Color.BLACK, "Vocalist");
        drawPerson(canvas, paint, 600, 320, Color.parseColor("#FFC107"), Color.BLACK, "Bassist");
    }

    // --- Scene 10: Detective & Police Mystery ---
    private static void drawDetectivePoliceScene(Canvas canvas, Paint paint) {
        canvas.drawColor(Color.parseColor("#1A237E"));

        // Police Car & Detective
        paint.setColor(Color.parseColor("#0D47A1"));
        canvas.drawRoundRect(new RectF(450, 300, 750, 480), 20, 20, paint);

        drawPerson(canvas, paint, 250, 310, Color.parseColor("#5D4037"), Color.parseColor("#3E2723"), "Detective");
        drawPerson(canvas, paint, 390, 320, Color.parseColor("#1565C0"), Color.BLACK, "Officer");
    }

    // --- Helper: Draw 3D Cartoon Character Person ---
    private static void drawPerson(Canvas canvas, Paint paint, float x, float y, int shirtColor, int accentColor, String role) {
        // Body / Shirt
        paint.setColor(shirtColor);
        canvas.drawRoundRect(new RectF(x - 30, y - 10, x + 30, y + 80), 16, 16, paint);

        // Head
        paint.setColor(Color.parseColor("#FFCC80")); // Skin Tone
        canvas.drawCircle(x, y - 35, 35, paint);

        // Eyes
        paint.setColor(Color.parseColor("#263238"));
        canvas.drawCircle(x - 12, y - 40, 5, paint);
        canvas.drawCircle(x + 12, y - 40, 5, paint);

        // Smile
        paint.setStyle(Paint.Style.STROKE);
        paint.setStrokeWidth(3f);
        canvas.drawArc(new RectF(x - 12, y - 35, x + 12, y - 20), 0, 180, false, paint);
        paint.setStyle(Paint.Style.FILL);

        // Hair / Accent
        paint.setColor(accentColor);
        canvas.drawArc(new RectF(x - 36, y - 72, x + 36, y - 35), 180, 180, true, paint);
    }

    private static void drawGraduationCap(Canvas canvas, Paint paint, float x, float y) {
        paint.setColor(Color.parseColor("#212121"));
        Path cap = new Path();
        cap.moveTo(x - 35, y);
        cap.lineTo(x, y - 20);
        cap.lineTo(x + 35, y);
        cap.lineTo(x, y + 20);
        canvas.drawPath(cap, paint);
    }

    // --- Render Controlled 5 Differences per Level ---
    private static void drawLevelSpecificDifference(Canvas canvas, Paint paint, int themeIndex, int diffId, float cx, float cy, boolean isModified) {
        switch (diffId) {
            case 1: // Top-Left Character Detail
                paint.setColor(isModified ? Color.parseColor("#FFD54F") : Color.parseColor("#FF1744"));
                canvas.drawCircle(cx, cy, 22, paint);
                break;
            case 2: // Center-Right Object Present vs Missing
                if (!isModified) {
                    paint.setColor(Color.parseColor("#00E676"));
                    canvas.drawCircle(cx, cy, 20, paint);
                }
                break;
            case 3: // Middle Accessory Color
                paint.setColor(isModified ? Color.parseColor("#29B6F6") : Color.parseColor("#AA00FF"));
                canvas.drawCircle(cx, cy, 22, paint);
                break;
            case 4: // Top-Right Environment Detail
                if (!isModified) {
                    paint.setColor(Color.parseColor("#FFC107"));
                    canvas.drawCircle(cx, cy, 18, paint);
                }
                break;
            case 5: // Bottom-Left Foreground Object
                paint.setColor(isModified ? Color.parseColor("#EC407A") : Color.parseColor("#76FF03"));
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
