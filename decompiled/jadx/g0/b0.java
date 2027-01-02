package g0;

import android.annotation.SuppressLint;
import android.view.View;

/* JADX INFO: loaded from: C:\Users\admin\Desktop\安卓相机源码\_work_target\unmmp_out\classes_restored.dex */
class b0 extends a0 {

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    private static boolean f3764f = true;

    b0() {
    }

    @Override // g0.e0
    @SuppressLint({"NewApi"})
    public void d(View view, int i4, int i5, int i6, int i7) {
        if (f3764f) {
            try {
                view.setLeftTopRightBottom(i4, i5, i6, i7);
            } catch (NoSuchMethodError unused) {
                f3764f = false;
            }
        }
    }
}
