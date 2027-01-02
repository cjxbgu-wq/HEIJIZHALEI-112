package g0;

import android.annotation.SuppressLint;
import android.view.View;

/* JADX INFO: loaded from: C:\Users\admin\Desktop\安卓相机源码\_work_target\unmmp_out\classes_restored.dex */
class z extends e0 {

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    private static boolean f3893c = true;

    z() {
    }

    @Override // g0.e0
    public void a(View view) {
    }

    @Override // g0.e0
    @SuppressLint({"NewApi"})
    public float b(View view) {
        if (f3893c) {
            try {
                return view.getTransitionAlpha();
            } catch (NoSuchMethodError unused) {
                f3893c = false;
            }
        }
        return view.getAlpha();
    }

    @Override // g0.e0
    public void c(View view) {
    }

    @Override // g0.e0
    @SuppressLint({"NewApi"})
    public void e(View view, float f4) {
        if (f3893c) {
            try {
                view.setTransitionAlpha(f4);
                return;
            } catch (NoSuchMethodError unused) {
                f3893c = false;
            }
        }
        view.setAlpha(f4);
    }
}
