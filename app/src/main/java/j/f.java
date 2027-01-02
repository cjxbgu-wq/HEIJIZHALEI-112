package j;

import android.graphics.drawable.Drawable;

/* JADX INFO: loaded from: C:\Users\admin\Desktop\安卓相机源码\_work_target\unmmp_out\classes_restored.dex */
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
}
