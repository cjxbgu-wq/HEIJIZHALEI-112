package d0;

import android.view.animation.Interpolator;

/* JADX INFO: loaded from: C:\Users\admin\Desktop\安卓相机源码\_work_target\unmmp_out\classes_restored.dex */
abstract class d implements Interpolator {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    private final float[] f3578a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    private final float f3579b;

    protected d(float[] fArr) {
        this.f3578a = fArr;
        this.f3579b = 1.0f / (fArr.length - 1);
    }

    @Override // android.animation.TimeInterpolator
    public float getInterpolation(float f4) {
        if (f4 >= 1.0f) {
            return 1.0f;
        }
        if (f4 <= 0.0f) {
            return 0.0f;
        }
        float[] fArr = this.f3578a;
        int iMin = Math.min((int) ((fArr.length - 1) * f4), fArr.length - 2);
        float f5 = this.f3579b;
        float f6 = (f4 - (iMin * f5)) / f5;
        float[] fArr2 = this.f3578a;
        return fArr2[iMin] + (f6 * (fArr2[iMin + 1] - fArr2[iMin]));
    }
}
