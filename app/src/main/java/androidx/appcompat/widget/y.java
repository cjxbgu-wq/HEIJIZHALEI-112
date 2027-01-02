package androidx.appcompat.widget;

import android.annotation.SuppressLint;
import android.content.Context;
import android.content.res.ColorStateList;
import android.content.res.Resources;
import android.graphics.PorterDuff;
import android.graphics.Typeface;
import android.graphics.drawable.Drawable;
import android.os.Build;
import android.os.LocaleList;
import android.text.method.PasswordTransformationMethod;
import android.util.AttributeSet;
import android.widget.TextView;
import java.lang.ref.WeakReference;

class y {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    private final TextView f1240a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    private u0 f1241b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    private u0 f1242c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    private u0 f1243d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    private u0 f1244e;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    private u0 f1245f;

    /* JADX INFO: renamed from: g, reason: collision with root package name */
    private u0 f1246g;

    /* JADX INFO: renamed from: h, reason: collision with root package name */
    private u0 f1247h;

    /* JADX INFO: renamed from: i, reason: collision with root package name */
    private final a0 f1248i;

    /* JADX INFO: renamed from: j, reason: collision with root package name */
    private int f1249j = 0;

    /* JADX INFO: renamed from: k, reason: collision with root package name */
    private int f1250k = -1;

    /* JADX INFO: renamed from: l, reason: collision with root package name */
    private Typeface f1251l;

    /* JADX INFO: renamed from: m, reason: collision with root package name */
    private boolean f1252m;

    private static class a extends pkg_p.b.a {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        private final WeakReference<y> f1253a;

        /* JADX INFO: renamed from: b, reason: collision with root package name */
        private final int f1254b;

        /* JADX INFO: renamed from: c, reason: collision with root package name */
        private final int f1255c;

        /* JADX INFO: renamed from: androidx.appcompat.widget.y$a$a, reason: collision with other inner class name */
        private class RunnableC0009a implements Runnable {

            /* JADX INFO: renamed from: b, reason: collision with root package name */
            private final WeakReference<y> f1256b;

            /* JADX INFO: renamed from: c, reason: collision with root package name */
            private final Typeface f1257c;

            RunnableC0009a(WeakReference<y> weakReference, Typeface typeface) {
                this.f1256b = weakReference;
                this.f1257c = typeface;
            }

            @Override // java.lang.Runnable
            public void run() {
                y yVar = this.f1256b.get();
                if (yVar == null) {
                    return;
                }
                yVar.B(this.f1257c);
            }
        }

        a(y yVar, int i4, int i5) {
            this.f1253a = new WeakReference<>(yVar);
            this.f1254b = i4;
            this.f1255c = i5;
        }

        @Override // p.b.a
        public void c(int i4) {
        }

        @Override // p.b.a
        public void d(Typeface typeface) {
            int i4;
            y yVar = this.f1253a.get();
            if (yVar == null) {
                return;
            }
            if (Build.VERSION.SDK_INT >= 28 && (i4 = this.f1254b) != -1) {
                typeface = Typeface.create(typeface, i4, (this.f1255c & 2) != 0);
            }
            yVar.q(new RunnableC0009a(this.f1253a, typeface));
        }
    }

    y(TextView textView) {
        this.f1240a = textView;
        this.f1248i = new a0(textView);
    }

    private void A(int i4, float f4) {
        this.f1248i.u(i4, f4);
    }

    private void C(Context context, w0 w0Var) {
        String strO;
        Typeface typefaceCreate;
        Typeface typeface;
        this.f1249j = w0Var.k(pkg_a.j.M2, this.f1249j);
        int i4 = Build.VERSION.SDK_INT;
        if (i4 >= 28) {
            int iK = w0Var.k(pkg_a.j.O2, -1);
            this.f1250k = iK;
            if (iK != -1) {
                this.f1249j = (this.f1249j & 2) | 0;
            }
        }
        int i5 = pkg_a.j.N2;
        if (!w0Var.r(i5) && !w0Var.r(pkg_a.j.P2)) {
            int i6 = pkg_a.j.L2;
            if (w0Var.r(i6)) {
                this.f1252m = false;
                int iK2 = w0Var.k(i6, 1);
                if (iK2 == 1) {
                    typeface = Typeface.SANS_SERIF;
                } else if (iK2 == 2) {
                    typeface = Typeface.SERIF;
                } else if (iK2 != 3) {
                    return;
                } else {
                    typeface = Typeface.MONOSPACE;
                }
                this.f1251l = typeface;
                return;
            }
            return;
        }
        this.f1251l = null;
        int i7 = pkg_a.j.P2;
        if (w0Var.r(i7)) {
            i5 = i7;
        }
        int i8 = this.f1250k;
        int i9 = this.f1249j;
        if (!context.isRestricted()) {
            try {
                Typeface typefaceJ = w0Var.j(i5, this.f1249j, new a(this, i8, i9));
                if (typefaceJ != null) {
                    if (i4 >= 28 && this.f1250k != -1) {
                        typefaceJ = Typeface.create(Typeface.create(typefaceJ, 0), this.f1250k, (this.f1249j & 2) != 0);
                    }
                    this.f1251l = typefaceJ;
                }
                this.f1252m = this.f1251l == null;
            } catch (Resources.NotFoundException | UnsupportedOperationException unused) {
            }
        }
        if (this.f1251l != null || (strO = w0Var.o(i5)) == null) {
            return;
        }
        if (Build.VERSION.SDK_INT < 28 || this.f1250k == -1) {
            typefaceCreate = Typeface.create(strO, this.f1249j);
        } else {
            typefaceCreate = Typeface.create(Typeface.create(strO, 0), this.f1250k, (this.f1249j & 2) != 0);
        }
        this.f1251l = typefaceCreate;
    }

    private void a(Drawable drawable, u0 u0Var) {
        if (drawable == null || u0Var == null) {
            return;
        }
        j.i(drawable, u0Var, this.f1240a.getDrawableState());
    }

    private static u0 d(Context context, j jVar, int i4) {
        ColorStateList colorStateListF = jVar.f(context, i4);
        if (colorStateListF == null) {
            return null;
        }
        u0 u0Var = new u0();
        u0Var.f1181d = true;
        u0Var.f1178a = colorStateListF;
        return u0Var;
    }

    private void x(Drawable drawable, Drawable drawable2, Drawable drawable3, Drawable drawable4, Drawable drawable5, Drawable drawable6) {
        if (drawable5 != null || drawable6 != null) {
            Drawable[] compoundDrawablesRelative = this.f1240a.getCompoundDrawablesRelative();
            TextView textView = this.f1240a;
            if (drawable5 == null) {
                drawable5 = compoundDrawablesRelative[0];
            }
            if (drawable2 == null) {
                drawable2 = compoundDrawablesRelative[1];
            }
            if (drawable6 == null) {
                drawable6 = compoundDrawablesRelative[2];
            }
            if (drawable4 == null) {
                drawable4 = compoundDrawablesRelative[3];
            }
            textView.setCompoundDrawablesRelativeWithIntrinsicBounds(drawable5, drawable2, drawable6, drawable4);
            return;
        }
        if (drawable == null && drawable2 == null && drawable3 == null && drawable4 == null) {
            return;
        }
        Drawable[] compoundDrawablesRelative2 = this.f1240a.getCompoundDrawablesRelative();
        if (compoundDrawablesRelative2[0] != null || compoundDrawablesRelative2[2] != null) {
            TextView textView2 = this.f1240a;
            Drawable drawable7 = compoundDrawablesRelative2[0];
            if (drawable2 == null) {
                drawable2 = compoundDrawablesRelative2[1];
            }
            Drawable drawable8 = compoundDrawablesRelative2[2];
            if (drawable4 == null) {
                drawable4 = compoundDrawablesRelative2[3];
            }
            textView2.setCompoundDrawablesRelativeWithIntrinsicBounds(drawable7, drawable2, drawable8, drawable4);
            return;
        }
        Drawable[] compoundDrawables = this.f1240a.getCompoundDrawables();
        TextView textView3 = this.f1240a;
        if (drawable == null) {
            drawable = compoundDrawables[0];
        }
        if (drawable2 == null) {
            drawable2 = compoundDrawables[1];
        }
        if (drawable3 == null) {
            drawable3 = compoundDrawables[2];
        }
        if (drawable4 == null) {
            drawable4 = compoundDrawables[3];
        }
        textView3.setCompoundDrawablesWithIntrinsicBounds(drawable, drawable2, drawable3, drawable4);
    }

    private void y() {
        u0 u0Var = this.f1247h;
        this.f1241b = u0Var;
        this.f1242c = u0Var;
        this.f1243d = u0Var;
        this.f1244e = u0Var;
        this.f1245f = u0Var;
        this.f1246g = u0Var;
    }

    public void B(Typeface typeface) {
        if (this.f1252m) {
            this.f1240a.setTypeface(typeface);
            this.f1251l = typeface;
        }
    }

    void b() {
        if (this.f1241b != null || this.f1242c != null || this.f1243d != null || this.f1244e != null) {
            Drawable[] compoundDrawables = this.f1240a.getCompoundDrawables();
            a(compoundDrawables[0], this.f1241b);
            a(compoundDrawables[1], this.f1242c);
            a(compoundDrawables[2], this.f1243d);
            a(compoundDrawables[3], this.f1244e);
        }
        if (this.f1245f == null && this.f1246g == null) {
            return;
        }
        Drawable[] compoundDrawablesRelative = this.f1240a.getCompoundDrawablesRelative();
        a(compoundDrawablesRelative[0], this.f1245f);
        a(compoundDrawablesRelative[2], this.f1246g);
    }

    void c() {
        this.f1248i.a();
    }

    int e() {
        return this.f1248i.g();
    }

    int f() {
        return this.f1248i.h();
    }

    int g() {
        return this.f1248i.i();
    }

    int[] h() {
        return this.f1248i.j();
    }

    int i() {
        return this.f1248i.k();
    }

    ColorStateList j() {
        u0 u0Var = this.f1247h;
        if (u0Var != null) {
            return u0Var.f1178a;
        }
        return null;
    }

    PorterDuff.Mode k() {
        u0 u0Var = this.f1247h;
        if (u0Var != null) {
            return u0Var.f1179b;
        }
        return null;
    }

    boolean l() {
        return this.f1248i.o();
    }

    /* JADX WARN: Code duplicated, block: B:27:0x00b3  */
    /* JADX WARN: Code duplicated, block: B:36:0x00d9  */
    @SuppressLint({"NewApi"})
    void m(AttributeSet attributeSet, int i4) {
        boolean zA;
        boolean z4;
        String strO;
        String strO2;
        Context context = this.f1240a.getContext();
        j jVarB = j.b();
        w0 w0VarU = w0.u(context, attributeSet, pkg_a.j.f134a0, i4, 0);
        int iN = w0VarU.n(pkg_a.j.f139b0, -1);
        int i5 = pkg_a.j.f154e0;
        if (w0VarU.r(i5)) {
            this.f1241b = d(context, jVarB, w0VarU.n(i5, 0));
        }
        int i6 = pkg_a.j.f144c0;
        if (w0VarU.r(i6)) {
            this.f1242c = d(context, jVarB, w0VarU.n(i6, 0));
        }
        int i7 = pkg_a.j.f159f0;
        if (w0VarU.r(i7)) {
            this.f1243d = d(context, jVarB, w0VarU.n(i7, 0));
        }
        int i8 = pkg_a.j.f149d0;
        if (w0VarU.r(i8)) {
            this.f1244e = d(context, jVarB, w0VarU.n(i8, 0));
        }
        int i9 = Build.VERSION.SDK_INT;
        int i10 = pkg_a.j.f164g0;
        if (w0VarU.r(i10)) {
            this.f1245f = d(context, jVarB, w0VarU.n(i10, 0));
        }
        int i11 = pkg_a.j.f169h0;
        if (w0VarU.r(i11)) {
            this.f1246g = d(context, jVarB, w0VarU.n(i11, 0));
        }
        w0VarU.v();
        boolean z5 = this.f1240a.getTransformationMethod() instanceof PasswordTransformationMethod;
        if (iN != -1) {
            w0 w0VarS = w0.s(context, iN, pkg_a.j.J2);
            if (z5) {
                zA = false;
                z4 = false;
            } else {
                int i12 = pkg_a.j.R2;
                if (w0VarS.r(i12)) {
                    zA = w0VarS.a(i12, false);
                    z4 = true;
                } else {
                    zA = false;
                    z4 = false;
                }
            }
            C(context, w0VarS);
            int i13 = pkg_a.j.S2;
            strO2 = w0VarS.r(i13) ? w0VarS.o(i13) : null;
            if (i9 >= 26) {
                int i14 = pkg_a.j.Q2;
                if (w0VarS.r(i14)) {
                    strO = w0VarS.o(i14);
                } else {
                    strO = null;
                }
            } else {
                strO = null;
            }
            w0VarS.v();
        } else {
            zA = false;
            z4 = false;
            strO = null;
            strO2 = null;
        }
        w0 w0VarU2 = w0.u(context, attributeSet, pkg_a.j.J2, i4, 0);
        if (!z5) {
            int i15 = pkg_a.j.R2;
            if (w0VarU2.r(i15)) {
                zA = w0VarU2.a(i15, false);
                z4 = true;
            }
        }
        int i16 = pkg_a.j.S2;
        if (w0VarU2.r(i16)) {
            strO2 = w0VarU2.o(i16);
        }
        if (i9 >= 26) {
            int i17 = pkg_a.j.Q2;
            if (w0VarU2.r(i17)) {
                strO = w0VarU2.o(i17);
            }
        }
        if (i9 >= 28) {
            int i18 = pkg_a.j.K2;
            if (w0VarU2.r(i18) && w0VarU2.f(i18, -1) == 0) {
                this.f1240a.setTextSize(0, 0.0f);
            }
        }
        C(context, w0VarU2);
        w0VarU2.v();
        if (!z5 && z4) {
            r(zA);
        }
        Typeface typeface = this.f1251l;
        if (typeface != null) {
            if (this.f1250k == -1) {
                this.f1240a.setTypeface(typeface, this.f1249j);
            } else {
                this.f1240a.setTypeface(typeface);
            }
        }
        if (strO != null) {
            this.f1240a.setFontVariationSettings(strO);
        }
        if (strO2 != null) {
            this.f1240a.setTextLocales(LocaleList.forLanguageTags(strO2));
        }
        this.f1248i.p(attributeSet, i4);
        if (androidx.core.widget.Compat.f1401a && this.f1248i.k() != 0) {
            int[] iArrJ = this.f1248i.j();
            if (iArrJ.length > 0) {
                if (this.f1240a.getAutoSizeStepGranularity() != -1.0f) {
                    this.f1240a.setAutoSizeTextTypeUniformWithConfiguration(this.f1248i.h(), this.f1248i.g(), this.f1248i.i(), 0);
                } else {
                    this.f1240a.setAutoSizeTextTypeUniformWithPresetSizes(iArrJ, 0);
                }
            }
        }
        w0 w0VarT = w0.t(context, attributeSet, pkg_a.j.f174i0);
        int iN2 = w0VarT.n(pkg_a.j.f214q0, -1);
        Drawable drawableC = iN2 != -1 ? jVarB.c(context, iN2) : null;
        int iN3 = w0VarT.n(pkg_a.j.f239v0, -1);
        Drawable drawableC2 = iN3 != -1 ? jVarB.c(context, iN3) : null;
        int iN4 = w0VarT.n(pkg_a.j.f219r0, -1);
        Drawable drawableC3 = iN4 != -1 ? jVarB.c(context, iN4) : null;
        int iN5 = w0VarT.n(pkg_a.j.f204o0, -1);
        Drawable drawableC4 = iN5 != -1 ? jVarB.c(context, iN5) : null;
        int iN6 = w0VarT.n(pkg_a.j.f224s0, -1);
        Drawable drawableC5 = iN6 != -1 ? jVarB.c(context, iN6) : null;
        int iN7 = w0VarT.n(pkg_a.j.f209p0, -1);
        x(drawableC, drawableC2, drawableC3, drawableC4, drawableC5, iN7 != -1 ? jVarB.c(context, iN7) : null);
        int i19 = pkg_a.j.f229t0;
        if (w0VarT.r(i19)) {
            androidx.core.widget.i.g(this.f1240a, w0VarT.c(i19));
        }
        int i20 = pkg_a.j.f234u0;
        if (w0VarT.r(i20)) {
            androidx.core.widget.i.h(this.f1240a, e0.c(w0VarT.k(i20, -1), null));
        }
        int iF = w0VarT.f(pkg_a.j.f244w0, -1);
        int iF2 = w0VarT.f(pkg_a.j.f249x0, -1);
        int iF3 = w0VarT.f(pkg_a.j.f254y0, -1);
        w0VarT.v();
        if (iF != -1) {
            androidx.core.widget.i.j(this.f1240a, iF);
        }
        if (iF2 != -1) {
            androidx.core.widget.i.k(this.f1240a, iF2);
        }
        if (iF3 != -1) {
            androidx.core.widget.i.l(this.f1240a, iF3);
        }
    }

    void n(boolean z4, int i4, int i5, int i6, int i7) {
        if (androidx.core.widget.Compat.f1401a) {
            return;
        }
        c();
    }

    void o() {
        b();
    }

    void p(Context context, int i4) {
        String strO;
        w0 w0VarS = w0.s(context, i4, pkg_a.j.J2);
        int i5 = pkg_a.j.R2;
        if (w0VarS.r(i5)) {
            r(w0VarS.a(i5, false));
        }
        int i6 = Build.VERSION.SDK_INT;
        int i7 = pkg_a.j.K2;
        if (w0VarS.r(i7) && w0VarS.f(i7, -1) == 0) {
            this.f1240a.setTextSize(0, 0.0f);
        }
        C(context, w0VarS);
        if (i6 >= 26) {
            int i8 = pkg_a.j.Q2;
            if (w0VarS.r(i8) && (strO = w0VarS.o(i8)) != null) {
                this.f1240a.setFontVariationSettings(strO);
            }
        }
        w0VarS.v();
        Typeface typeface = this.f1251l;
        if (typeface != null) {
            this.f1240a.setTypeface(typeface, this.f1249j);
        }
    }

    public void q(Runnable runnable) {
        this.f1240a.post(runnable);
    }

    void r(boolean z4) {
        this.f1240a.setAllCaps(z4);
    }

    void s(int i4, int i5, int i6, int i7) {
        this.f1248i.q(i4, i5, i6, i7);
    }

    void t(int[] iArr, int i4) {
        this.f1248i.r(iArr, i4);
    }

    void u(int i4) {
        this.f1248i.s(i4);
    }

    void v(ColorStateList colorStateList) {
        if (this.f1247h == null) {
            this.f1247h = new u0();
        }
        u0 u0Var = this.f1247h;
        u0Var.f1178a = colorStateList;
        u0Var.f1181d = colorStateList != null;
        y();
    }

    void w(PorterDuff.Mode mode) {
        if (this.f1247h == null) {
            this.f1247h = new u0();
        }
        u0 u0Var = this.f1247h;
        u0Var.f1179b = mode;
        u0Var.f1180c = mode != null;
        y();
    }

    void z(int i4, float f4) {
        if (androidx.core.widget.Compat.f1401a || l()) {
            return;
        }
        A(i4, f4);
    }
}
