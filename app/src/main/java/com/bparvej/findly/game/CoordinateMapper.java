package com.bparvej.findly.game;

import android.graphics.PointF;
import android.graphics.RectF;

public class CoordinateMapper {

    public static float viewToNormalizedX(float touchX, float left, float width) {
        if (width <= 0 || touchX < left || touchX > left + width) {
            return -1.0f;
        }
        float normX = (touchX - left) / width;
        return Math.max(0.0f, Math.min(1.0f, normX));
    }

    public static float viewToNormalizedY(float touchY, float top, float height) {
        if (height <= 0 || touchY < top || touchY > top + height) {
            return -1.0f;
        }
        float normY = (touchY - top) / height;
        return Math.max(0.0f, Math.min(1.0f, normY));
    }

    public static float normalizedToViewX(float normX, float left, float width) {
        return left + (normX * width);
    }

    public static float normalizedToViewY(float normY, float top, float height) {
        return top + (normY * height);
    }

    public static PointF viewToNormalized(float touchX, float touchY, RectF imageBounds) {
        if (imageBounds == null) return null;
        float nx = viewToNormalizedX(touchX, imageBounds.left, imageBounds.width());
        float ny = viewToNormalizedY(touchY, imageBounds.top, imageBounds.height());
        if (nx < 0 || ny < 0) return null;
        return new PointF(nx, ny);
    }

    public static PointF normalizedToView(float normX, float normY, RectF imageBounds) {
        if (imageBounds == null) return new PointF(0, 0);
        float vx = normalizedToViewX(normX, imageBounds.left, imageBounds.width());
        float vy = normalizedToViewY(normY, imageBounds.top, imageBounds.height());
        return new PointF(vx, vy);
    }

    public static float calculatePixelRadius(float normRadius, RectF imageBounds, float minPixelRadius) {
        if (imageBounds == null) return minPixelRadius;
        float minDimension = Math.min(imageBounds.width(), imageBounds.height());
        float pixelRadius = normRadius * minDimension;
        return Math.max(pixelRadius, minPixelRadius);
    }
}
