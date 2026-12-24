package com.bparvej.findly.game;

import android.content.Context;
import android.graphics.Bitmap;
import android.graphics.Canvas;
import android.graphics.Color;
import android.graphics.Paint;
import android.graphics.PointF;
import android.graphics.RectF;
import android.os.SystemClock;
import android.util.AttributeSet;
import android.view.MotionEvent;
import android.view.View;

import com.bparvej.findly.models.Difference;
import com.bparvej.findly.models.LevelConfig;

public class GameView extends View {

    private Bitmap originalBitmap;
    private Bitmap modifiedBitmap;
    private LevelConfig levelConfig;
    private GameEngine gameEngine;

    private final RectF rectImage1 = new RectF();
    private final RectF rectImage2 = new RectF();

    private final Paint bitmapPaint = new Paint(Paint.ANTI_ALIAS_FLAG | Paint.FILTER_BITMAP_FLAG);
    private final Paint framePaint = new Paint(Paint.ANTI_ALIAS_FLAG);
    private final Paint correctCirclePaint = new Paint(Paint.ANTI_ALIAS_FLAG);
    private final Paint correctInnerPaint = new Paint(Paint.ANTI_ALIAS_FLAG);
    private final Paint hintCirclePaint = new Paint(Paint.ANTI_ALIAS_FLAG);
    private final Paint wrongPaint = new Paint(Paint.ANTI_ALIAS_FLAG);

    private float wrongTapNormX = -1;
    private float wrongTapNormY = -1;
    private long wrongTapTime = 0;
    private static final long WRONG_TAP_DURATION_MS = 600;

    public GameView(Context context) {
        super(context);
        init();
    }

    public GameView(Context context, AttributeSet attrs) {
        super(context, attrs);
        init();
    }

    public GameView(Context context, AttributeSet attrs, int defStyleAttr) {
        super(context, attrs, defStyleAttr);
        init();
    }

    private void init() {
        framePaint.setStyle(Paint.Style.STROKE);
        framePaint.setColor(Color.parseColor("#4A90E2"));
        framePaint.setStrokeWidth(6f);

        correctCirclePaint.setStyle(Paint.Style.STROKE);
        correctCirclePaint.setColor(Color.parseColor("#00E676")); // Vibrant Green
        correctCirclePaint.setStrokeWidth(8f);

        correctInnerPaint.setStyle(Paint.Style.FILL);
        correctInnerPaint.setColor(Color.parseColor("#3300E676")); // Semi-transparent green

        hintCirclePaint.setStyle(Paint.Style.STROKE);
        hintCirclePaint.setColor(Color.parseColor("#FFEA00")); // Pulsing Yellow
        hintCirclePaint.setStrokeWidth(10f);

        wrongPaint.setStyle(Paint.Style.STROKE);
        wrongPaint.setColor(Color.parseColor("#FF1744")); // Red
        wrongPaint.setStrokeWidth(8f);
        wrongPaint.setStrokeCap(Paint.Cap.ROUND);
    }

    public void setupGame(Bitmap original, Bitmap modified, LevelConfig config, GameEngine engine) {
        this.originalBitmap = original;
        this.modifiedBitmap = modified;
        this.levelConfig = config;
        this.gameEngine = engine;
        requestLayout();
        invalidate();
    }

    public void showWrongTap(float normX, float normY) {
        this.wrongTapNormX = normX;
        this.wrongTapNormY = normY;
        this.wrongTapTime = SystemClock.uptimeMillis();

        // Screen Shake Animation on Wrong Selection
        this.animate()
                .translationX(24f)
                .setDuration(40)
                .withEndAction(() -> this.animate()
                        .translationX(-24f)
                        .setDuration(40)
                        .withEndAction(() -> this.animate()
                                .translationX(12f)
                                .setDuration(40)
                                .withEndAction(() -> this.animate()
                                        .translationX(-12f)
                                        .setDuration(40)
                                        .withEndAction(() -> this.setTranslationX(0f))
                                        .start())
                                .start())
                        .start())
                .start();

        invalidate();
    }

    @Override
    protected void onSizeChanged(int w, int h, int oldw, int oldh) {
        super.onSizeChanged(w, h, oldw, oldh);
        calculateImageBounds(w, h);
    }

    private void calculateImageBounds(int viewW, int viewH) {
        if (originalBitmap == null || viewW <= 0 || viewH <= 0) {
            return;
        }

        float imgW = originalBitmap.getWidth();
        float imgH = originalBitmap.getHeight();

        boolean isLandscape = viewW > viewH;

        if (isLandscape) {
            // Horizontal layout: Image 1 on Left, Image 2 on Right
            float availW = viewW / 2.0f - 16f;
            float availH = viewH - 16f;

            float scale = Math.min(availW / imgW, availH / imgH);
            float drawW = imgW * scale;
            float drawH = imgH * scale;

            float top = (viewH - drawH) / 2.0f;

            // Image 1 (Left)
            float left1 = (availW - drawW) / 2.0f + 8f;
            rectImage1.set(left1, top, left1 + drawW, top + drawH);

            // Image 2 (Right)
            float left2 = viewW / 2.0f + (availW - drawW) / 2.0f + 8f;
            rectImage2.set(left2, top, left2 + drawW, top + drawH);
        } else {
            // Vertical layout: Image 1 on Top, Image 2 on Bottom
            float availW = viewW - 16f;
            float availH = viewH / 2.0f - 16f;

            float scale = Math.min(availW / imgW, availH / imgH);
            float drawW = imgW * scale;
            float drawH = imgH * scale;

            float left = (viewW - drawW) / 2.0f;

            // Image 1 (Top)
            float top1 = (availH - drawH) / 2.0f + 8f;
            rectImage1.set(left, top1, left + drawW, top1 + drawH);

            // Image 2 (Bottom)
            float top2 = viewH / 2.0f + (availH - drawH) / 2.0f + 8f;
            rectImage2.set(left, top2, left + drawW, top2 + drawH);
        }
    }

    @Override
    public boolean onTouchEvent(MotionEvent event) {
        if (event.getAction() == MotionEvent.ACTION_DOWN) {
            float x = event.getX();
            float y = event.getY();

            PointF normPoint = null;
            if (rectImage1.contains(x, y)) {
                normPoint = CoordinateMapper.viewToNormalized(x, y, rectImage1);
            } else if (rectImage2.contains(x, y)) {
                normPoint = CoordinateMapper.viewToNormalized(x, y, rectImage2);
            }

            if (normPoint != null && gameEngine != null) {
                gameEngine.handleTouch(normPoint.x, normPoint.y);
                invalidate();
                return true;
            }
        }
        return super.onTouchEvent(event);
    }

    @Override
    protected void onDraw(Canvas canvas) {
        super.onDraw(canvas);

        if (originalBitmap == null || modifiedBitmap == null || levelConfig == null) {
            return;
        }

        // Draw Image 1 and Image 2
        canvas.drawBitmap(originalBitmap, null, rectImage1, bitmapPaint);
        canvas.drawBitmap(modifiedBitmap, null, rectImage2, bitmapPaint);

        // Draw Border Frames
        canvas.drawRoundRect(rectImage1, 12f, 12f, framePaint);
        canvas.drawRoundRect(rectImage2, 12f, 12f, framePaint);

        // Draw Discovered & Highlighted Differences on BOTH images
        if (levelConfig.differences != null) {
            for (Difference diff : levelConfig.differences) {
                if (diff.discovered) {
                    drawDifferenceCircle(canvas, diff, rectImage1, false);
                    drawDifferenceCircle(canvas, diff, rectImage2, false);
                } else if (diff.highlighted) {
                    drawDifferenceCircle(canvas, diff, rectImage1, true);
                    drawDifferenceCircle(canvas, diff, rectImage2, true);
                }
            }
        }

        // Draw Wrong Tap indicator 'X' if recent
        long now = SystemClock.uptimeMillis();
        if (wrongTapNormX >= 0 && (now - wrongTapTime) < WRONG_TAP_DURATION_MS) {
            drawWrongTapX(canvas, wrongTapNormX, wrongTapNormY, rectImage1);
            drawWrongTapX(canvas, wrongTapNormX, wrongTapNormY, rectImage2);
            postInvalidateDelayed(30);
        }
    }

    private void drawDifferenceCircle(Canvas canvas, Difference diff, RectF imageBounds, boolean isHint) {
        PointF pt = CoordinateMapper.normalizedToView(diff.x, diff.y, imageBounds);
        float radius = CoordinateMapper.calculatePixelRadius(diff.radius, imageBounds, 32f);

        if (isHint) {
            long time = SystemClock.uptimeMillis();
            float pulse = 1.0f + 0.15f * (float) Math.sin(time / 150.0);
            canvas.drawCircle(pt.x, pt.y, radius * pulse, hintCirclePaint);
            postInvalidateDelayed(40);
        } else {
            canvas.drawCircle(pt.x, pt.y, radius, correctInnerPaint);
            canvas.drawCircle(pt.x, pt.y, radius, correctCirclePaint);
        }
    }

    private void drawWrongTapX(Canvas canvas, float normX, float normY, RectF imageBounds) {
        PointF pt = CoordinateMapper.normalizedToView(normX, normY, imageBounds);
        float size = 24f;

        canvas.drawLine(pt.x - size, pt.y - size, pt.x + size, pt.y + size, wrongPaint);
        canvas.drawLine(pt.x + size, pt.y - size, pt.x - size, pt.y + size, wrongPaint);
    }
}
