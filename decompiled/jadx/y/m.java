package y;

import android.view.View;
import android.view.ViewGroup;

/* JADX INFO: loaded from: C:\Users\admin\Desktop\安卓相机源码\_work_target\unmmp_out\classes_restored.dex */
public class m {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    private int f6535a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    private int f6536b;

    public m(ViewGroup viewGroup) {
    }

    public int a() {
        return this.f6535a | this.f6536b;
    }

    public void b(View view, View view2, int i4) {
        c(view, view2, i4, 0);
    }

    public void c(View view, View view2, int i4, int i5) {
        if (i5 == 1) {
            this.f6536b = i4;
        } else {
            this.f6535a = i4;
        }
    }

    public void d(View view, int i4) {
        if (i4 == 1) {
            this.f6536b = 0;
        } else {
            this.f6535a = 0;
        }
    }
}
