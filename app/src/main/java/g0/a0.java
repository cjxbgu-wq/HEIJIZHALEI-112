package g0;

import android.annotation.SuppressLint;
import android.graphics.Matrix;
import android.view.View;

/* JADX INFO: loaded from: C:\Users\admin\Desktop\安卓相机源码\_work_target\unmmp_out\classes_restored.dex */
class a0 extends z {

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    private static boolean f3762d = true;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    private static boolean f3763e = true;

    a0() {
    }

    @Override // g0.e0
    @SuppressLint({"NewApi"})
    public void g(View view, Matrix matrix) {
        if (f3762d) {
            try {
                view.transformMatrixToGlobal(matrix);
            } catch (NoSuchMethodError unused) {
                f3762d = false;
            }
        }
    }

    @Override // g0.e0
    @SuppressLint({"NewApi"})
    public void h(View view, Matrix matrix) {
        if (f3763e) {
            try {
                view.transformMatrixToLocal(matrix);
            } catch (NoSuchMethodError unused) {
                f3763e = false;
            }
        }
    }
}
