package androidx.appcompat.widget;
import android.content.Context;
import android.content.res.ColorStateList;
import android.graphics.PorterDuff;
import android.graphics.PorterDuffColorFilter;
import android.graphics.drawable.Drawable;
import android.graphics.drawable.LayerDrawable;

public final class j {

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    private static final PorterDuff.Mode f1037b = PorterDuff.Mode.SRC_IN;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    private static j f1038c;

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    private m0 f1039a;

    static class a implements m0.c {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        private final int[] f1040a = {pkg_a.e.S, pkg_a.e.Q, pkg_a.e.f46a};

        /* JADX INFO: renamed from: b, reason: collision with root package name */
        private final int[] f1041b = {pkg_a.e.f60o, pkg_a.e.B, pkg_a.e.f65t, pkg_a.e.f61p, pkg_a.e.f62q, pkg_a.e.f64s, pkg_a.e.f63r};

        /* JADX INFO: renamed from: c, reason: collision with root package name */
        private final int[] f1042c = {pkg_a.e.P, pkg_a.e.R, pkg_a.e.f56k, pkg_a.e.I, pkg_a.e.J, pkg_a.e.L, pkg_a.e.N, pkg_a.e.K, pkg_a.e.M, pkg_a.e.O};

        /* JADX INFO: renamed from: d, reason: collision with root package name */
        private final int[] f1043d = {pkg_a.e.f68w, pkg_a.e.f54i, pkg_a.e.f67v};

        /* JADX INFO: renamed from: e, reason: collision with root package name */
        private final int[] f1044e = {pkg_a.e.H, pkg_a.e.T};

        /* JADX INFO: renamed from: f, reason: collision with root package name */
        private final int[] f1045f = {pkg_a.e.f48c, pkg_a.e.f52g, pkg_a.e.f49d, pkg_a.e.f53h};

        a() {
        }

        private boolean f(int[] iArr, int i4) {
            for (int i5 : iArr) {
                if (i5 == i4) {
                    return true;
                }
            }
            return false;
        }

        private ColorStateList g(Context context) {
            return h(context, 0);
        }

        private ColorStateList h(Context context, int i4) {
            int iB = r0.b(context, pkg_a.a.f21v);
            return new ColorStateList(new int[][]{r0.f1160b, r0.f1163e, r0.f1161c, r0.f1167i}, new int[]{r0.a(context, pkg_a.a.f19t), pkg_q.a.b(iB, i4), pkg_q.a.b(iB, i4), i4});
        }

        private ColorStateList i(Context context) {
            return h(context, r0.b(context, pkg_a.a.f18s));
        }

        private ColorStateList j(Context context) {
            return h(context, r0.b(context, pkg_a.a.f19t));
        }

        private ColorStateList k(Context context) {
            int[][] iArr = new int[3][];
            int[] iArr2 = new int[3];
            int i4 = pkg_a.a.f23x;
            ColorStateList colorStateListD = r0.d(context, i4);
            if (colorStateListD == null || !colorStateListD.isStateful()) {
                iArr[0] = r0.f1160b;
                iArr2[0] = r0.a(context, i4);
                iArr[1] = r0.f1164f;
                iArr2[1] = r0.b(context, pkg_a.a.f20u);
                iArr[2] = r0.f1167i;
                iArr2[2] = r0.b(context, i4);
            } else {
                iArr[0] = r0.f1160b;
                iArr2[0] = colorStateListD.getColorForState(iArr[0], 0);
                iArr[1] = r0.f1164f;
                iArr2[1] = r0.b(context, pkg_a.a.f20u);
                iArr[2] = r0.f1167i;
                iArr2[2] = colorStateListD.getDefaultColor();
            }
            return new ColorStateList(iArr, iArr2);
        }

        private void l(Drawable drawable, int i4, PorterDuff.Mode mode) {
            if (e0.a(drawable)) {
                drawable = drawable.mutate();
            }
            if (mode == null) {
                mode = j.f1037b;
            }
            drawable.setColorFilter(j.e(i4, mode));
        }

        @Override // androidx.appcompat.widget.m0.c
        public Drawable a(m0 m0Var, Context context, int i4) {
            if (i4 == pkg_a.e.f55j) {
                return new LayerDrawable(new Drawable[]{m0Var.i(context, pkg_a.e.f54i), m0Var.i(context, pkg_a.e.f56k)});
            }
            return null;
        }

        /* JADX WARN: Code duplicated, block: B:21:0x0050  */
        /* JADX WARN: Code duplicated, block: B:23:0x0056  */
        /* JADX WARN: Code duplicated, block: B:26:0x0067  */
        /* JADX WARN: Code duplicated, block: B:28:0x006b A[RETURN] */
        @Override // androidx.appcompat.widget.m0.c
        public boolean b(Context context, int i4, Drawable drawable) {
            int iRound = -1;
            boolean z4 = false;
            PorterDuff.Mode mode = j.f1037b;
            boolean zF = f(this.f1040a, i4);
            int i5 = android.R.attr.colorBackground;
            if (zF) {
                i5 = pkg_a.a.f22w;
            } else if (f(this.f1042c, i4)) {
                i5 = pkg_a.a.f20u;
            } else {
                if (!f(this.f1043d, i4)) {
                    if (i4 == pkg_a.e.f66u) {
                        i5 = android.R.attr.colorForeground;
                        iRound = Math.round(40.8f);
                        z4 = true;
                    } else if (i4 != pkg_a.e.f57l) {
                        iRound = -1;
                        z4 = false;
                        i5 = 0;
                    }
                    if (z4) {
                        return false;
                    }
                    if (e0.a(drawable)) {
                        drawable = drawable.mutate();
                    }
                    drawable.setColorFilter(j.e(r0.b(context, i5), mode));
                    if (iRound != -1) {
                        drawable.setAlpha(iRound);
                    }
                    return true;
                }
                mode = PorterDuff.Mode.MULTIPLY;
            }
            iRound = -1;
            z4 = true;
            if (z4) {
                return false;
            }
            if (e0.a(drawable)) {
                drawable = drawable.mutate();
            }
            drawable.setColorFilter(j.e(r0.b(context, i5), mode));
            if (iRound != -1) {
                drawable.setAlpha(iRound);
            }
            return true;
        }

        @Override // androidx.appcompat.widget.m0.c
        public ColorStateList c(Context context, int i4) {
            if (i4 == pkg_a.e.f58m) {
                return pkg_c.a.a(context, pkg_a.c.f30d);
            }
            if (i4 == pkg_a.e.G) {
                return pkg_c.a.a(context, pkg_a.c.f33g);
            }
            if (i4 == pkg_a.e.F) {
                return k(context);
            }
            if (i4 == pkg_a.e.f51f) {
                return j(context);
            }
            if (i4 == pkg_a.e.f47b) {
                return g(context);
            }
            if (i4 == pkg_a.e.f50e) {
                return i(context);
            }
            if (i4 == pkg_a.e.D || i4 == pkg_a.e.E) {
                return pkg_c.a.a(context, pkg_a.c.f32f);
            }
            if (f(this.f1041b, i4)) {
                return r0.d(context, pkg_a.a.f22w);
            }
            if (f(this.f1044e, i4)) {
                return pkg_c.a.a(context, pkg_a.c.f29c);
            }
            if (f(this.f1045f, i4)) {
                return pkg_c.a.a(context, pkg_a.c.f28b);
            }
            if (i4 == pkg_a.e.A) {
                return pkg_c.a.a(context, pkg_a.c.f31e);
            }
            return null;
        }

        @Override // androidx.appcompat.widget.m0.c
        public boolean d(Context context, int i4, Drawable drawable) {
            Drawable drawableFindDrawableByLayerId;
            int iB;
            if (i4 == pkg_a.e.C) {
                LayerDrawable layerDrawable = (LayerDrawable) drawable;
                Drawable drawableFindDrawableByLayerId2 = layerDrawable.findDrawableByLayerId(android.R.id.background);
                int i5 = pkg_a.a.f22w;
                l(drawableFindDrawableByLayerId2, r0.b(context, i5), j.f1037b);
                l(layerDrawable.findDrawableByLayerId(android.R.id.secondaryProgress), r0.b(context, i5), j.f1037b);
                drawableFindDrawableByLayerId = layerDrawable.findDrawableByLayerId(android.R.id.progress);
                iB = r0.b(context, pkg_a.a.f20u);
            } else {
                if (i4 != pkg_a.e.f70y && i4 != pkg_a.e.f69x && i4 != pkg_a.e.f71z) {
                    return false;
                }
                LayerDrawable layerDrawable2 = (LayerDrawable) drawable;
                l(layerDrawable2.findDrawableByLayerId(android.R.id.background), r0.a(context, pkg_a.a.f22w), j.f1037b);
                Drawable drawableFindDrawableByLayerId3 = layerDrawable2.findDrawableByLayerId(android.R.id.secondaryProgress);
                int i6 = pkg_a.a.f20u;
                l(drawableFindDrawableByLayerId3, r0.b(context, i6), j.f1037b);
                drawableFindDrawableByLayerId = layerDrawable2.findDrawableByLayerId(android.R.id.progress);
                iB = r0.b(context, i6);
            }
            l(drawableFindDrawableByLayerId, iB, j.f1037b);
            return true;
        }

        @Override // androidx.appcompat.widget.m0.c
        public PorterDuff.Mode e(int i4) {
            if (i4 == pkg_a.e.F) {
                return PorterDuff.Mode.MULTIPLY;
            }
            return null;
        }
    }

    public static synchronized j b() {
        if (f1038c == null) {
            h();
        }
        return f1038c;
    }

    public static synchronized PorterDuffColorFilter e(int i4, PorterDuff.Mode mode) {
        return m0.k(i4, mode);
    }

    public static synchronized void h() {
        if (f1038c == null) {
            j jVar = new j();
            f1038c = jVar;
            jVar.f1039a = m0.g();
            f1038c.f1039a.t(new a());
        }
    }

    static void i(Drawable drawable, u0 u0Var, int[] iArr) {
        m0.v(drawable, u0Var, iArr);
    }

    public synchronized Drawable c(Context context, int i4) {
        return this.f1039a.i(context, i4);
    }

    synchronized Drawable d(Context context, int i4, boolean z4) {
        return this.f1039a.j(context, i4, z4);
    }

    synchronized ColorStateList f(Context context, int i4) {
        return this.f1039a.l(context, i4);
    }

    public synchronized void g(Context context) {
        this.f1039a.r(context);
    }
}
