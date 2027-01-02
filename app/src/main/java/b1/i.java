package b1;

import android.graphics.RectF;
import java.util.Arrays;

/* JADX INFO: loaded from: C:\Users\admin\Desktop\安卓相机源码\_work_target\unmmp_out\classes_restored.dex */
public final class i implements c {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    private final float f2182a;

    public i(float f4) {
        this.f2182a = f4;
    }

    @Override // b1.c
    public float a(RectF rectF) {
        return this.f2182a * rectF.height();
    }

    public boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        return (obj instanceof i) && this.f2182a == ((i) obj).f2182a;
    }

    public int hashCode() {
        return Arrays.hashCode(new Object[]{Float.valueOf(this.f2182a)});
    }
}
