package h2;

import g1.s;

/* JADX INFO: loaded from: C:\Users\admin\Desktop\安卓相机源码\_work_target\unmmp_out\classes_restored.dex */
public final class d extends s {

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    private final float f4089c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    private final int f4090d;

    d(float f4, float f5, float f6) {
        this(f4, f5, f6, 1);
    }

    private d(float f4, float f5, float f6, int i4) {
        super(f4, f5);
        this.f4089c = f6;
        this.f4090d = i4;
    }

    boolean f(float f4, float f5, float f6) {
        if (Math.abs(f5 - d()) > f4 || Math.abs(f6 - c()) > f4) {
            return false;
        }
        float fAbs = Math.abs(f4 - this.f4089c);
        return fAbs <= 1.0f || fAbs <= this.f4089c;
    }

    d g(float f4, float f5, float f6) {
        int i4 = this.f4090d;
        int i5 = i4 + 1;
        float fC = (i4 * c()) + f5;
        float f7 = i5;
        return new d(fC / f7, ((this.f4090d * d()) + f4) / f7, ((this.f4090d * this.f4089c) + f6) / f7, i5);
    }

    int h() {
        return this.f4090d;
    }

    public float i() {
        return this.f4089c;
    }
}
