package y;

import android.graphics.Rect;
import android.view.Gravity;

/* JADX INFO: loaded from: C:\Users\admin\Desktop\安卓相机源码\_work_target\unmmp_out\classes_restored.dex */
public final class c {
    public static void a(int i4, int i5, int i6, Rect rect, Rect rect2, int i7) {
        Gravity.apply(i4, i5, i6, rect, rect2, i7);
    }

    public static int b(int i4, int i5) {
        return Gravity.getAbsoluteGravity(i4, i5);
    }
}
