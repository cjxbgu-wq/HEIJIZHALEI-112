package pkg_j;

import android.graphics.ColorFilter;
import android.graphics.PixelFormat;
import android.graphics.drawable.Drawable;

class f extends Drawable {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    private static final double f4172a = Math.cos(Math.toRadians(45.0d));

    static float a(float f4, float f5, boolean z4) {
        return z4 ? (float) (((double) f4) + ((1.0d - f4172a) * ((double) f5))) : f4;
    }

    static float b(float f4, float f5, boolean z4) {
        float f6 = f4 * 1.5f;
        return z4 ? (float) (((double) f6) + ((1.0d - f4172a) * ((double) f5))) : f6;
    }

    @Override
    public void draw(android.graphics.Canvas canvas) {
    }

    @Override
    public void setAlpha(int i4) {
    }

    @Override
    public void setColorFilter(ColorFilter colorFilter) {
    }

    @Override
    public int getOpacity() {
        return PixelFormat.TRANSLUCENT;
    }
}
