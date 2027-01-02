package h2;

import g1.s;

/* JADX INFO: loaded from: C:\Users\admin\Desktop\安卓相机源码\_work_target\unmmp_out\classes_restored.dex */
public final class a extends s {

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    private final float f4077c;

    a(float f4, float f5, float f6) {
        super(f4, f5);
        this.f4077c = f6;
    }

    boolean f(float f4, float f5, float f6) {
        if (Math.abs(f5 - d()) > f4 || Math.abs(f6 - c()) > f4) {
            return false;
        }
        float fAbs = Math.abs(f4 - this.f4077c);
        return fAbs <= 1.0f || fAbs <= this.f4077c;
    }

    a g(float f4, float f5, float f6) {
        return new a((c() + f5) / 2.0f, (d() + f4) / 2.0f, (this.f4077c + f6) / 2.0f);
    }
}
