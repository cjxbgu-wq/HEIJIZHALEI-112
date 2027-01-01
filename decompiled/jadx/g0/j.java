package g0;

import android.animation.TypeEvaluator;
import android.graphics.Rect;

/* JADX INFO: loaded from: C:\Users\admin\Desktop\安卓相机源码\_work_target\unmmp_out\classes_restored.dex */
class j implements TypeEvaluator<Rect> {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    private Rect f3831a;

    j() {
    }

    @Override // android.animation.TypeEvaluator
    /* JADX INFO: renamed from: a, reason: merged with bridge method [inline-methods] */
    public Rect evaluate(float f4, Rect rect, Rect rect2) {
        int i4 = rect.left;
        int i5 = i4 + ((int) ((rect2.left - i4) * f4));
        int i6 = rect.top;
        int i7 = i6 + ((int) ((rect2.top - i6) * f4));
        int i8 = rect.right;
        int i9 = i8 + ((int) ((rect2.right - i8) * f4));
        int i10 = rect.bottom;
        int i11 = i10 + ((int) ((rect2.bottom - i10) * f4));
        Rect rect3 = this.f3831a;
        if (rect3 == null) {
            return new Rect(i5, i7, i9, i11);
        }
        rect3.set(i5, i7, i9, i11);
        return this.f3831a;
    }
}
