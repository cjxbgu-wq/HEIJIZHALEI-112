package g0;

import android.graphics.Matrix;
import android.graphics.Rect;
import android.os.Build;
import android.util.Property;
import android.view.View;

/* JADX INFO: loaded from: C:\Users\admin\Desktop\安卓相机源码\_work_target\unmmp_out\classes_restored.dex */
class y {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    private static final e0 f3890a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    static final Property<View, Float> f3891b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    static final Property<View, Rect> f3892c;

    static class a extends Property<View, Float> {
        a(Class cls, String str) {
            super(cls, str);
        }

        @Override // android.util.Property
        /* JADX INFO: renamed from: a, reason: merged with bridge method [inline-methods] */
        public Float get(View view) {
            return Float.valueOf(y.c(view));
        }

        @Override // android.util.Property
        /* JADX INFO: renamed from: b, reason: merged with bridge method [inline-methods] */
        public void set(View view, Float f4) {
            y.g(view, f4.floatValue());
        }
    }

    static class b extends Property<View, Rect> {
        b(Class cls, String str) {
            super(cls, str);
        }

        @Override // android.util.Property
        /* JADX INFO: renamed from: a, reason: merged with bridge method [inline-methods] */
        public Rect get(View view) {
            return y.p.n(view);
        }

        @Override // android.util.Property
        /* JADX INFO: renamed from: b, reason: merged with bridge method [inline-methods] */
        public void set(View view, Rect rect) {
            y.p.g0(view, rect);
        }
    }

    static {
        f3890a = Build.VERSION.SDK_INT >= 29 ? new d0() : new c0();
        f3891b = new a(Float.class, "translationAlpha");
        f3892c = new b(Rect.class, "clipBounds");
    }

    static void a(View view) {
        f3890a.a(view);
    }

    static x b(View view) {
        return new w(view);
    }

    static float c(View view) {
        return f3890a.b(view);
    }

    static h0 d(View view) {
        return new g0(view);
    }

    static void e(View view) {
        f3890a.c(view);
    }

    static void f(View view, int i4, int i5, int i6, int i7) {
        f3890a.d(view, i4, i5, i6, i7);
    }

    static void g(View view, float f4) {
        f3890a.e(view, f4);
    }

    static void h(View view, int i4) {
        f3890a.f(view, i4);
    }

    static void i(View view, Matrix matrix) {
        f3890a.g(view, matrix);
    }

    static void j(View view, Matrix matrix) {
        f3890a.h(view, matrix);
    }
}
